package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.function.Supplier;

import name.ulbricht.casio.fx5000f.engine.Lexer.Lexeme;

/// Evaluates one calculation of the input line the way the calculator does: values and pending
/// operations are kept on a numeric stack of 8 and an operation stack of 20 levels, and an operation
/// is carried out as soon as an operation of the same or lower priority follows (true algebraic
/// logic). An error is reported at the step that caused the failing operation to be carried out.
///
/// Priorities, from the owner's manual (Appendix C), highest first: functions after their argument
/// (`x²`, `x⁻¹`, `x!`, angle units, `xⁿ`); powers and roots; omitted multiplication in front of π,
/// a memory or a parenthesis; functions before their argument; omitted multiplication in front of
/// such a function; multiplication and division; addition and subtraction.
final class Evaluator {

    /// The values a calculation refers to.
    interface Context {

        /// Returns the contents of the answer memory.
        BigDecimal answer();

        /// Returns the contents of a constant memory.
        BigDecimal constant(int index);

        /// Returns the current unit of angular measurement.
        AngleUnit angleUnit();

        /// Returns a new pseudorandom number from 0.000 to 0.999.
        BigDecimal random();

        /// Returns the value of a variable.
        BigDecimal variable(String name);

        /// Returns a statistical value such as the mean `x̄`.
        BigDecimal statistic(Token token);

        /// Returns the estimated value `x̂` or `ŷ` for a given value.
        BigDecimal estimate(Token token, BigDecimal value);
    }

    /// The result of a calculation.
    ///
    /// @param value    the value
    /// @param memory   the constant memory the value is stored in, or -1
    /// @param variable the variable the value is assigned to, or `null`
    record Result(BigDecimal value, int memory, String variable) {

        /// Creates a result that is neither stored nor assigned.
        Result(final BigDecimal value) {
            this(value, -1, null);
        }

        /// Creates a result that is stored in a constant memory.
        Result(final BigDecimal value, final int memory) {
            this(value, memory, null);
        }

        /// Tells whether the value is stored in a constant memory.
        boolean isStored() {
            return this.memory >= 0;
        }

        /// Returns the same result, assigned to a variable.
        Result assignedTo(final String name) {
            return new Result(this.value, this.memory, name);
        }
    }

    /// The number of values that can wait for an operation.
    static final int NUMERIC_STACK = 8;

    /// The number of operations that can wait to be carried out.
    static final int OPERATION_STACK = 20;

    private static final int PARENTHESIS = 0;
    private static final int ADDITION = 3;
    private static final int MULTIPLICATION = 4;
    private static final int IMPLICIT_BEFORE_FUNCTION = 5;
    private static final int FUNCTION = 6;
    private static final int IMPLICIT_BEFORE_OPERAND = 7;
    private static final int POWER = 8;

    /// A pending operation; `token` is `null` for an opening parenthesis.
    private record Operation(Token token, int priority) {
    }

    private final Context context;
    private final Deque<BigDecimal> values = new ArrayDeque<>();
    private final Deque<Operation> operations = new ArrayDeque<>();

    /// Whether a value has to follow: at the beginning, and after an operator, a function written before its
    /// argument or an opening parenthesis.
    private boolean expectsValue = true;

    private Evaluator(final Context context) {
        this.context = context;
    }

    /// Evaluates a calculation.
    ///
    /// @param steps   the input line
    /// @param from    index of the first step of the calculation
    /// @param to      index after the last step of the calculation
    /// @param context the memories and settings
    /// @return the result
    /// @throws CalculationException if the calculation fails
    static Result evaluate(final List<Step> steps, final int from, final int to, final Context context)
            throws CalculationException {
        return Variables.assign(steps, from, to,
                (start, end) -> new Evaluator(context).run(Lexer.read(steps, start, end, context)));
    }

    private Result run(final List<Lexeme> lexemes) throws CalculationException {
        for (final var lexeme : lexemes.subList(0, lexemes.size() - 1)) {
            switch (lexeme.kind()) {
                case NUMBER -> number(lexeme);
                case OPERAND -> operand(lexeme);
                case OPEN -> open(lexeme.position());
                case CLOSE -> close(lexeme.position());
                case PREFIX -> prefixFunction(lexeme);
                case POSTFIX, POWER -> postfixFunction(lexeme);
                case BINARY -> binaryOperator(lexeme);
                default -> throw new IllegalStateException(lexeme.kind().name());
            }
        }
        return end(lexemes.getLast());
    }

    private void number(final Lexeme number) throws CalculationException {
        if (!this.expectsValue) {
            throw new CalculationException(ErrorType.SYNTAX, number.position());
        }
        pushValue(number.value(), number.position());
    }

    private void operand(final Lexeme operand) throws CalculationException {
        if (!this.expectsValue) {
            multiplyImplicitly(IMPLICIT_BEFORE_OPERAND, operand.position());
        }
        pushValue(operand.value(), operand.position());
    }

    private void open(final int position) throws CalculationException {
        if (!this.expectsValue) {
            multiplyImplicitly(IMPLICIT_BEFORE_OPERAND, position);
        }
        pushOperation(null, PARENTHESIS, position);
    }

    private void close(final int position) throws CalculationException {
        requireValueBefore(position);
        carryOutDownTo(PARENTHESIS + 1, position);
        if (this.operations.isEmpty()) {
            throw new CalculationException(ErrorType.SYNTAX, position);
        }
        this.operations.pop();
    }

    private void prefixFunction(final Lexeme function) throws CalculationException {
        final var position = function.position();
        if (!this.expectsValue) {
            if (function.token() == Token.NEGATE) {
                throw new CalculationException(ErrorType.SYNTAX, position);
            }
            multiplyImplicitly(IMPLICIT_BEFORE_FUNCTION, position);
        }
        pushOperation(function.token(), FUNCTION, position);
    }

    private void postfixFunction(final Lexeme function) throws CalculationException {
        final var position = function.position();
        requireValueBefore(position);
        if (isEstimate(function.token())) {
            // estimates take the value of functions before them (ln 80 ŷ is ŷ of ln 80)
            carryOutDownTo(FUNCTION, position);
        }
        final var x = this.values.pop();
        this.values.push(calculate(position, () -> applyPostfix(function, x)));
    }

    private BigDecimal applyPostfix(final Lexeme function, final BigDecimal x) {
        if (function.kind() == Lexer.Kind.POWER) {
            return Functions.integerPower(x, function.value());
        }
        if (isEstimate(function.token())) {
            return this.context.estimate(function.token(), x);
        }
        return Functions.unary(function.token(), x, this.context.angleUnit());
    }

    private static boolean isEstimate(final Token token) {
        return token == Token.ESTIMATE_X || token == Token.ESTIMATE_Y;
    }

    private void binaryOperator(final Lexeme operator) throws CalculationException {
        requireValueBefore(operator.position());
        final var priority = switch (operator.token()) {
            case PLUS, MINUS -> ADDITION;
            case TIMES, DIVIDE -> MULTIPLICATION;
            default -> POWER;
        };
        addBinary(operator.token(), priority, operator.position());
    }

    /// Carries out everything still pending, also within parentheses that were not closed.
    private Result end(final Lexeme end) throws CalculationException {
        requireValueBefore(end.position());
        while (!this.operations.isEmpty()) {
            carryOutDownTo(PARENTHESIS + 1, end.position());
            if (!this.operations.isEmpty()) {
                this.operations.pop();
            }
        }
        final var value = this.values.pop();
        return end.kind() == Lexer.Kind.STORE ? new Result(value, end.value().intValueExact()) : new Result(value);
    }

    private void requireValueBefore(final int position) throws CalculationException {
        if (this.expectsValue) {
            throw new CalculationException(ErrorType.SYNTAX, position);
        }
    }

    /// Adds the multiplication between two values without `×`.
    private void multiplyImplicitly(final int priority, final int position) throws CalculationException {
        addBinary(Token.TIMES, priority, position);
    }

    /// Carries out the pending operations of the same or higher priority, then adds a binary operation.
    private void addBinary(final Token token, final int priority, final int position) throws CalculationException {
        carryOutDownTo(priority, position);
        pushOperation(token, priority, position);
    }

    /// Carries out pending operations down to the first one below the given priority or an opening
    /// parenthesis.
    private void carryOutDownTo(final int priority, final int position) throws CalculationException {
        while (!this.operations.isEmpty() && this.operations.peek().token() != null
                && this.operations.peek().priority() >= priority) {
            carryOut(this.operations.pop(), position);
        }
    }

    private void carryOut(final Operation operation, final int position) throws CalculationException {
        final var token = operation.token();
        if (operation.priority() == FUNCTION) {
            final var x = this.values.pop();
            this.values.push(calculate(position, () -> Functions.unary(token, x, this.context.angleUnit())));
        } else {
            final var y = this.values.pop();
            final var x = this.values.pop();
            this.values.push(calculate(position, () -> Functions.binary(token, x, y)));
        }
    }

    private void pushValue(final BigDecimal value, final int position) throws CalculationException {
        if (this.values.size() >= NUMERIC_STACK) {
            throw new CalculationException(ErrorType.STACK, position);
        }
        this.values.push(value);
        this.expectsValue = false;
    }

    private void pushOperation(final Token token, final int priority, final int position)
            throws CalculationException {
        if (this.operations.size() >= OPERATION_STACK) {
            throw new CalculationException(ErrorType.STACK, position);
        }
        this.operations.push(new Operation(token, priority));
        this.expectsValue = true;
    }

    /// Reports the [ArithmeticException] of a calculation as a math error.
    private static BigDecimal calculate(final int position, final Supplier<BigDecimal> calculation)
            throws CalculationException {
        try {
            return calculation.get();
        } catch (ArithmeticException _) {
            throw new CalculationException(ErrorType.MATH, position);
        }
    }
}
