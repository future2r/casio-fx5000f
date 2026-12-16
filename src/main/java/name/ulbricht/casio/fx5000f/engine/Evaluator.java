package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.List;

import name.ulbricht.casio.fx5000f.math.DecimalMath;
import name.ulbricht.casio.fx5000f.math.Precision;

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
    /// @param value  the value
    /// @param memory   the constant memory the value is stored in, or -1
    /// @param variable the variable the value is assigned to, or `null`
    record Result(BigDecimal value, int memory, String variable) {
    }

    /// Calculates the part of a statement without the variable the result is assigned to.
    @FunctionalInterface
    interface Expression {

        /// Evaluates the steps of a range.
        Result evaluate(int from, int to) throws CalculationException;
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

    /// An element of the input after combining digits into numbers.
    private record Lexeme(Kind kind, Token token, BigDecimal value, int position) {
    }

    private enum Kind {
        NUMBER, OPERAND, OPEN, CLOSE, BINARY, PREFIX, POSTFIX, POWER, STORE, END
    }

    /// A pending operation; `token` is `null` for an opening parenthesis.
    private record Operation(Token token, int priority) {
    }

    private final Context context;
    private final Deque<BigDecimal> values = new ArrayDeque<>();
    private final Deque<Operation> operations = new ArrayDeque<>();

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
        return assign(steps, from, to, (start, end) -> new Evaluator(context).run(lex(steps, start, end, context)));
    }

    /// Evaluates a calculation that may assign its result to a variable: `name=…` or `…→name`.
    ///
    /// @param steps      the input line
    /// @param from       index of the first step of the calculation
    /// @param to         index after the last step of the calculation
    /// @param expression evaluates the calculation without the variable
    /// @return the result with the variable
    /// @throws CalculationException if the calculation fails or names two variables for its result
    static Result assign(final List<Step> steps, final int from, final int to, final Expression expression)
            throws CalculationException {
        final var start = assignment(steps, from, to);
        final var store = storeToVariable(steps, start, to);
        if (store >= 0 && start != from) {
            // a calculation has only one variable for its result
            throw new CalculationException(ErrorType.SYNTAX, store);
        }
        final var result = expression.evaluate(start, store < 0 ? to : store);
        if (store >= 0) {
            if (result.memory() >= 0) {
                // nor is it stored in a constant memory as well
                throw new CalculationException(ErrorType.SYNTAX, store);
            }
            return new Result(result.value(), -1, name(steps, store + 1));
        }
        return start == from ? result : new Result(result.value(), result.memory(), name(steps, from));
    }

    /// Returns the index of a `→` that stores the result in a variable at the end of a calculation,
    /// or -1.
    private static int storeToVariable(final List<Step> steps, final int from, final int to) {
        for (var i = from; i < to - 1; i++) {
            if (steps.get(i) == Token.STORE && steps.get(i + 1) instanceof Letter && nameEnd(steps, i + 1, to) == to) {
                return i;
            }
        }
        return -1;
    }

    /// Returns the index of the expression of a calculation: after `name=` if it starts with an
    /// assignment, else `from`.
    private static int assignment(final List<Step> steps, final int from, final int to) {
        if (from < to && steps.get(from) instanceof Letter) {
            final var end = nameEnd(steps, from, to);
            if (end < to && steps.get(end) == Token.EQUALS) {
                return end + 1;
            }
        }
        return from;
    }

    /// Returns the variables a calculation reads, in the order of their first appearance; the
    /// variable an assignment writes is not included unless the expression reads it.
    ///
    /// @param steps the input line
    /// @param from  index of the first step of the calculation
    /// @param to    index after the last step of the calculation
    /// @return the names of the variables
    static List<String> variables(final List<Step> steps, final int from, final int to) {
        final var names = new ArrayList<String>();
        var i = assignment(steps, from, to);
        final var store = storeToVariable(steps, i, to);
        final var end = store < 0 ? to : store;
        while (i < end) {
            if (steps.get(i) instanceof Letter) {
                final var name = name(steps, i);
                if (!names.contains(name)) {
                    names.add(name);
                }
                i = nameEnd(steps, i, to);
            } else {
                i++;
            }
        }
        return names;
    }

    /// Returns the index of the first variable that exceeds a number of different variables, whether read
    /// or assigned, or -1. Letters within quotation marks are no variables.
    static int excessVariable(final List<Step> steps, final int from, final int to, final int limit) {
        final var names = new HashSet<String>();
        var quoted = false;
        var i = from;
        while (i < to) {
            if (!quoted && steps.get(i) instanceof Letter) {
                names.add(name(steps, i));
                if (names.size() > limit) {
                    return i;
                }
                i = nameEnd(steps, i, to);
            } else {
                quoted ^= steps.get(i) == Token.QUOTE;
                i++;
            }
        }
        return -1;
    }

    /// Returns the name of the variable starting at a letter: the letter and its indices.
    static String name(final List<Step> steps, final int i) {
        final var name = new StringBuilder();
        final var end = nameEnd(steps, i, steps.size());
        for (var j = i; j < end; j++) {
            name.append(steps.get(j).text());
        }
        return name.toString();
    }

    /// Returns the index after the name of the variable starting at a letter: index digits and index
    /// letters belong to the name.
    static int nameEnd(final List<Step> steps, final int i, final int to) {
        var j = i + 1;
        while (j < to && isIndex(steps.get(j))) {
            j++;
        }
        return j;
    }

    private static boolean isIndex(final Step step) {
        return step instanceof final Token token ? token.kind() == Token.Kind.INDEX
                : step instanceof final Letter letter && letter.symbol().length() == 1
                        && Characters.isIndex(letter.symbol().charAt(0));
    }

    private Result run(final List<Lexeme> lexemes) throws CalculationException {
        var expectOperand = true;
        for (var i = 0; i < lexemes.size(); i++) {
            final var lexeme = lexemes.get(i);
            final var position = lexeme.position();
            switch (lexeme.kind()) {
                case NUMBER -> {
                    if (!expectOperand) {
                        throw new CalculationException(ErrorType.SYNTAX, position);
                    }
                    push(lexeme.value(), position);
                    expectOperand = false;
                }
                case OPERAND, OPEN -> {
                    if (!expectOperand) {
                        operator(null, IMPLICIT_BEFORE_OPERAND, position);
                    }
                    if (lexeme.kind() == Kind.OPEN) {
                        pushOperation(new Operation(null, PARENTHESIS), position);
                        expectOperand = true;
                    } else {
                        push(lexeme.value(), position);
                        expectOperand = false;
                    }
                }
                case PREFIX -> {
                    if (!expectOperand) {
                        if (lexeme.token() == Token.NEGATE) {
                            throw new CalculationException(ErrorType.SYNTAX, position);
                        }
                        operator(null, IMPLICIT_BEFORE_FUNCTION, position);
                    }
                    pushOperation(new Operation(lexeme.token(), FUNCTION), position);
                    expectOperand = true;
                }
                case BINARY -> {
                    if (expectOperand) {
                        throw new CalculationException(ErrorType.SYNTAX, position);
                    }
                    final var token = lexeme.token();
                    operator(token, switch (token) {
                        case PLUS, MINUS -> ADDITION;
                        case TIMES, DIVIDE -> MULTIPLICATION;
                        default -> POWER;
                    }, position);
                    expectOperand = true;
                }
                case POSTFIX, POWER -> {
                    if (expectOperand) {
                        throw new CalculationException(ErrorType.SYNTAX, position);
                    }
                    if (lexeme.token() == Token.ESTIMATE_X || lexeme.token() == Token.ESTIMATE_Y) {
                        // estimates take the value of functions before them (ln 80 ŷ is ŷ of ln 80)
                        reduce(FUNCTION, position);
                    }
                    final var x = this.values.pop();
                    this.values.push(calculate(position, () -> lexeme.kind() == Kind.POWER
                            ? Functions.integerPower(x, lexeme.value())
                            : lexeme.token() == Token.ESTIMATE_X || lexeme.token() == Token.ESTIMATE_Y
                            ? this.context.estimate(lexeme.token(), x)
                            : Functions.unary(lexeme.token(), x, this.context.angleUnit())));
                }
                case CLOSE -> {
                    if (expectOperand) {
                        throw new CalculationException(ErrorType.SYNTAX, position);
                    }
                    reduce(PARENTHESIS + 1, position);
                    if (this.operations.isEmpty()) {
                        throw new CalculationException(ErrorType.SYNTAX, position);
                    }
                    this.operations.pop();
                }
                case STORE, END -> {
                    if (expectOperand) {
                        throw new CalculationException(ErrorType.SYNTAX, position);
                    }
                    while (!this.operations.isEmpty()) {
                        reduce(PARENTHESIS + 1, position);
                        if (!this.operations.isEmpty()) {
                            this.operations.pop();
                        }
                    }
                    final var memory = lexeme.kind() == Kind.STORE ? lexeme.value().intValueExact() : -1;
                    return new Result(this.values.pop(), memory, null);
                }
                default -> throw new IllegalStateException(lexeme.kind().name());
            }
        }
        throw new IllegalStateException("no end");
    }

    /// Carries out the pending operations of the same or higher priority, then adds a binary
    /// operation; `token` is `null` for an omitted multiplication.
    private void operator(final Token token, final int priority, final int position) throws CalculationException {
        reduce(priority, position);
        pushOperation(new Operation(token == null ? Token.TIMES : token, priority), position);
    }

    /// Carries out pending operations down to the first one below the given priority or an opening
    /// parenthesis.
    private void reduce(final int priority, final int position) throws CalculationException {
        while (!this.operations.isEmpty() && this.operations.peek().token() != null
                && this.operations.peek().priority() >= priority) {
            final var operation = this.operations.pop();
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
    }

    private void push(final BigDecimal value, final int position) throws CalculationException {
        if (this.values.size() >= NUMERIC_STACK) {
            throw new CalculationException(ErrorType.STACK, position);
        }
        this.values.push(value);
    }

    private void pushOperation(final Operation operation, final int position) throws CalculationException {
        if (this.operations.size() >= OPERATION_STACK) {
            throw new CalculationException(ErrorType.STACK, position);
        }
        this.operations.push(operation);
    }

    /// A calculation step that may fail with an [ArithmeticException].
    @FunctionalInterface
    private interface Calculation {
        BigDecimal get();
    }

    private static BigDecimal calculate(final int position, final Calculation calculation)
            throws CalculationException {
        try {
            return calculation.get();
        } catch (ArithmeticException _) {
            throw new CalculationException(ErrorType.MATH, position);
        }
    }

    /// Combines the steps of a calculation into numbers, operands and operators.
    private static List<Lexeme> lex(final List<Step> steps, final int from, final int to, final Context context)
            throws CalculationException {
        final var lexemes = new ArrayList<Lexeme>();
        var i = from;
        while (i < to) {
            final var step = steps.get(i);
            if (step instanceof Letter) {
                lexemes.add(new Lexeme(Kind.OPERAND, null, context.variable(name(steps, i)), i));
                i = nameEnd(steps, i, to);
                continue;
            }
            if (step instanceof final Literal literal) {
                lexemes.add(new Lexeme(Kind.NUMBER, null, literal.value(), i));
                i++;
                continue;
            }
            final var token = (Token) step;
            switch (token.kind()) {
                case DIGIT, NUMBER_PART -> {
                    final var number = new NumberReader(steps, i, to);
                    lexemes.add(new Lexeme(Kind.NUMBER, null, number.read(), i));
                    i = number.end();
                }
                case SUPERSCRIPT -> {
                    var n = BigDecimal.ZERO;
                    final var start = i;
                    while (i < to && steps.get(i) instanceof final Token t && t.kind() == Token.Kind.SUPERSCRIPT) {
                        n = n.movePointRight(1).add(BigDecimal.valueOf(t.digit()));
                        i++;
                    }
                    lexemes.add(new Lexeme(Kind.POWER, null, n, start));
                }
                case BINARY -> lexemes.add(new Lexeme(Kind.BINARY, token, null, i++));
                case POSTFIX -> lexemes.add(new Lexeme(Kind.POSTFIX, token, null, i++));
                case PREFIX -> lexemes.add(new Lexeme(Kind.PREFIX, token, null, i++));
                case OPEN -> lexemes.add(new Lexeme(Kind.OPEN, token, null, i++));
                case CLOSE -> lexemes.add(new Lexeme(Kind.CLOSE, token, null, i++));
                case OPERAND -> {
                    final var start = i;
                    final var value = switch (token) {
                        case PI -> Precision.internal(DecimalMath.PI);
                        case ANS -> context.answer();
                        case RANDOM -> context.random();
                        case CONSTANT_MEMORY -> context.constant(memoryIndex(steps, ++i, to));
                        default -> {
                            if (token.constant() != null) {
                                yield token.constant();
                            }
                            try {
                                yield context.statistic(token);
                            } catch (final ArithmeticException e) {
                                throw new CalculationException(ErrorType.MATH, i);
                            }
                        }
                    };
                    lexemes.add(new Lexeme(Kind.OPERAND, token, value, start));
                    i++;
                }
                case STORE -> {
                    lexemes.add(new Lexeme(Kind.STORE, token, BigDecimal.valueOf(storeIndex(steps, i, to)), i));
                    return lexemes;
                }
                default -> throw new CalculationException(ErrorType.SYNTAX, i);
            }
        }
        lexemes.add(new Lexeme(Kind.END, null, null, to));
        return lexemes;
    }

    /// Reads the number of the constant memory after a `→`, which must be the end of the calculation.
    static int storeIndex(final List<Step> steps, final int store, final int to) throws CalculationException {
        if (store + 1 >= to || steps.get(store + 1) != Token.CONSTANT_MEMORY) {
            throw new CalculationException(ErrorType.SYNTAX, Math.min(store + 1, to));
        }
        final var index = memoryIndex(steps, store + 2, to);
        if (store + 3 < to) {
            throw new CalculationException(ErrorType.SYNTAX, store + 3);
        }
        return index;
    }

    /// Reads the number of a memory, the digit after `K`.
    static int memoryIndex(final List<Step> steps, final int i, final int to) throws CalculationException {
        if (i < to && steps.get(i) instanceof final Token t && t.kind() == Token.Kind.DIGIT) {
            return t.digit();
        }
        throw new CalculationException(ErrorType.SYNTAX, Math.min(i, to));
    }
}
