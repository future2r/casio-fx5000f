package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/// Evaluates a calculation of the Base-n mode: whole numbers of the four number systems with
/// `+ − × ÷`, `and`, `or`, `xor`, `Not` and `Neg`. Decimal places of quotients and memories are cut
/// off; every intermediate result must fit 32 bits. Priorities, highest first: omitted multiplication in
/// front of a memory, a variable or a parenthesis; `Neg` and `Not`; omitted multiplication in front of
/// `Neg`, `Not` and the number systems; `×` and `÷`; `+` and `−`; `and`; `or` and `xor`. Values and
/// operations wait on stacks of the same size as in the [Evaluator]; an error of an operation is reported,
/// as there, at the step after its last value.
final class BaseNEvaluator {

    private final List<Step> steps;
    private final int to;
    private final Radix radix;
    private final Evaluator.Context context;
    private int position;

    /// The number of values waiting for an operation to be carried out, including the latest one.
    private int values;

    /// The number of operations and parentheses waiting to be carried out.
    private int operations;

    private BaseNEvaluator(final List<Step> steps, final int from, final int to, final Radix radix,
            final Evaluator.Context context) {
        this.steps = steps;
        this.position = from;
        this.to = to;
        this.radix = radix;
        this.context = context;
    }

    /// Evaluates a calculation.
    ///
    /// @param steps   the input line
    /// @param from    index of the first step of the calculation
    /// @param to      index after the last step of the calculation
    /// @param radix   the standard number system for values without a number system
    /// @param context the memories
    /// @return the result
    /// @throws CalculationException if the calculation fails
    static Evaluator.Result evaluate(final List<Step> steps, final int from, final int to, final Radix radix,
            final Evaluator.Context context) throws CalculationException {
        return Variables.assign(steps, from, to,
                (start, end) -> new BaseNEvaluator(steps, start, end, radix, context).run());
    }

    private Evaluator.Result run() throws CalculationException {
        final var value = BigDecimal.valueOf(or());
        if (peek() == Token.STORE) {
            return new Evaluator.Result(value, Lexer.storeIndex(this.steps, this.position, this.to));
        }
        if (this.position < this.to) {
            throw new CalculationException(ErrorType.SYNTAX, this.position);
        }
        return new Evaluator.Result(value);
    }

    private long or() throws CalculationException {
        var value = and();
        while (peek() == Token.OR || peek() == Token.XOR) {
            final var operator = operation();
            final var right = and();
            value = operator == Token.OR ? value | right : value ^ right;
            carriedOut();
        }
        return value;
    }

    private long and() throws CalculationException {
        var value = sum();
        while (peek() == Token.AND) {
            operation();
            value &= sum();
            carriedOut();
        }
        return value;
    }

    private long sum() throws CalculationException {
        var value = product();
        while (peek() == Token.PLUS || peek() == Token.MINUS) {
            final var operator = operation();
            final var right = product();
            value = check(operator == Token.PLUS ? value + right : value - right, this.position);
            carriedOut();
        }
        return value;
    }

    private long product() throws CalculationException {
        var value = factor();
        while (peek() == Token.TIMES || peek() == Token.DIVIDE) {
            final var operator = operation();
            final var right = factor();
            if (operator == Token.DIVIDE && right == 0) {
                throw new CalculationException(ErrorType.MATH, this.position);
            }
            value = check(operator == Token.DIVIDE ? value / right : value * right, this.position);
            carriedOut();
        }
        return value;
    }

    /// Values multiplied without `×` in front of `Neg`, `Not` or a number system.
    private long factor() throws CalculationException {
        var value = unary();
        while (peek() == Token.NEG || peek() == Token.NOT
                || peek() instanceof final Token token && token.kind() == Token.Kind.RADIX) {
            pushOperation();
            final var right = unary();
            value = check(value * right, this.position);
            carriedOut();
        }
        return value;
    }

    private long unary() throws CalculationException {
        final var token = peek();
        if (token != Token.NEG && token != Token.NEGATE && token != Token.NOT) {
            return operand();
        }
        operation();
        final var value = unary();
        this.operations--;
        return token == Token.NOT ? ~value : check(-value, this.position);
    }

    /// Values multiplied without `×` in front of a memory, a variable or a parenthesis.
    private long operand() throws CalculationException {
        var value = primary();
        while (peek() == Token.OPEN || peek() == Token.ANS || peek() == Token.CONSTANT_MEMORY || atVariable()) {
            pushOperation();
            final var right = primary();
            value = check(value * right, this.position);
            carriedOut();
        }
        return value;
    }

    private long primary() throws CalculationException {
        final var start = this.position;
        if (peek() == Token.OPEN) {
            operation();
            final var value = or();
            if (peek() == Token.CLOSE) {
                next();
            } else if (this.position < this.to && peek() != Token.STORE) {
                // only closing parentheses at the end may be omitted
                throw new CalculationException(ErrorType.SYNTAX, this.position);
            }
            this.operations--;
            return value;
        }
        final var value = value();
        if (++this.values > Evaluator.NUMERIC_STACK) {
            throw new CalculationException(ErrorType.STACK, start);
        }
        return value;
    }

    /// Reads a memory, a variable or a number.
    private long value() throws CalculationException {
        final var start = this.position;
        if (start < this.to && this.steps.get(start) instanceof final Literal literal) {
            this.position++;
            return whole(literal.value(), start);
        }
        if (atVariable()) {
            this.position = Variables.nameEnd(this.steps, start, this.to);
            return whole(this.context.variable(Variables.name(this.steps, start)), start);
        }
        final var token = peek();
        if (token == Token.ANS) {
            next();
            return whole(this.context.answer(), start);
        }
        if (token == Token.CONSTANT_MEMORY) {
            this.position += 2;
            return whole(this.context.constant(Lexer.memoryIndex(this.steps, start + 1, this.to)), start);
        }
        if (token == null || token.kind() != Token.Kind.RADIX) {
            return number(this.radix, start);
        }
        next();
        final var system = switch (token) {
            case BINARY_VALUE -> Radix.BINARY;
            case OCTAL_VALUE -> Radix.OCTAL;
            case DECIMAL_VALUE -> Radix.DECIMAL;
            default -> Radix.HEXADECIMAL;
        };
        return number(system, start);
    }

    private long number(final Radix system, final int start) throws CalculationException {
        final var digits = new StringBuilder();
        while (peek() instanceof final Token digit
                && (digit.kind() == Token.Kind.DIGIT || digit.kind() == Token.Kind.HEX_DIGIT)) {
            digits.append(digit.text());
            next();
        }
        if (digits.isEmpty()) {
            throw new CalculationException(ErrorType.SYNTAX, this.position);
        }
        try {
            return system.parse(digits.toString());
        } catch (final NumberFormatException e) {
            throw new CalculationException(ErrorType.SYNTAX, start);
        } catch (final ArithmeticException e) {
            throw new CalculationException(ErrorType.MATH, start);
        }
    }

    /// The whole part of a value of a memory.
    private static long whole(final BigDecimal value, final int position) throws CalculationException {
        try {
            return check(value.setScale(0, RoundingMode.DOWN).longValueExact(), position);
        } catch (final ArithmeticException e) {
            throw new CalculationException(ErrorType.MATH, position);
        }
    }

    /// Checks that an intermediate result fits 32 bits with sign.
    private static long check(final long value, final int position) throws CalculationException {
        if (value < Integer.MIN_VALUE || value > Integer.MAX_VALUE) {
            throw new CalculationException(ErrorType.MATH, position);
        }
        return value;
    }

    /// Takes an operator or opening parenthesis, which has to wait for the value after it.
    private Token operation() throws CalculationException {
        pushOperation();
        return next();
    }

    private void pushOperation() throws CalculationException {
        if (++this.operations > Evaluator.OPERATION_STACK) {
            throw new CalculationException(ErrorType.STACK, this.position);
        }
    }

    /// Notes that an operation has replaced its two values by the result.
    private void carriedOut() {
        this.operations--;
        this.values--;
    }

    private boolean atVariable() {
        return this.position < this.to && this.steps.get(this.position) instanceof Letter;
    }

    private Token peek() {
        return this.position < this.to && this.steps.get(this.position) instanceof final Token token ? token : null;
    }

    private Token next() {
        final var token = peek();
        this.position++;
        return token;
    }
}
