package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

/// Evaluates a calculation of the Base-n mode: whole numbers of the four number systems with
/// `+ − × ÷`, `and`, `or`, `xor`, `Not` and `Neg`. Decimal places of quotients are cut off; every
/// intermediate result must fit 32 bits. Priorities, highest first: `Neg` and `Not`; `×` and `÷`;
/// `+` and `−`; `and`; `or` and `xor`.
final class BaseNEvaluator {

    /// The values a calculation refers to.
    interface Context {

        /// Returns the contents of the answer memory.
        BigDecimal answer();

        /// Returns the contents of a constant memory.
        BigDecimal constant(int index);
    }

    private final List<Step> steps;
    private final int to;
    private final Radix radix;
    private final Context context;
    private int position;

    private BaseNEvaluator(final List<Step> steps, final int from, final int to, final Radix radix,
            final Context context) {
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
    /// @return the value
    /// @throws CalculationException if the calculation fails
    static long evaluate(final List<Step> steps, final int from, final int to, final Radix radix,
            final Context context) throws CalculationException {
        final var evaluator = new BaseNEvaluator(steps, from, to, radix, context);
        final var value = evaluator.or();
        // closing parentheses at the end may be omitted
        if (evaluator.position < to) {
            throw new CalculationException(ErrorType.SYNTAX, evaluator.position);
        }
        return value;
    }

    private long or() throws CalculationException {
        var value = and();
        while (peek() == Token.OR || peek() == Token.XOR) {
            final var operator = next();
            final var right = and();
            value = operator == Token.OR ? value | right : value ^ right;
        }
        return value;
    }

    private long and() throws CalculationException {
        var value = sum();
        while (peek() == Token.AND) {
            next();
            value &= sum();
        }
        return value;
    }

    private long sum() throws CalculationException {
        var value = product();
        while (peek() == Token.PLUS || peek() == Token.MINUS) {
            final var operator = next();
            final var at = this.position;
            final var right = product();
            value = check(operator == Token.PLUS ? value + right : value - right, at);
        }
        return value;
    }

    private long product() throws CalculationException {
        var value = unary();
        while (peek() == Token.TIMES || peek() == Token.DIVIDE) {
            final var operator = next();
            final var at = this.position;
            final var right = unary();
            if (operator == Token.DIVIDE) {
                if (right == 0) {
                    throw new CalculationException(ErrorType.MATH, at);
                }
                value /= right;
            } else {
                value = check(value * right, at);
            }
        }
        return value;
    }

    private long unary() throws CalculationException {
        final var token = peek();
        if (token == Token.NEG || token == Token.NEGATE) {
            next();
            return -unary();
        }
        if (token == Token.NOT) {
            next();
            return ~unary();
        }
        return primary();
    }

    private long primary() throws CalculationException {
        final var start = this.position;
        if (start < this.to && this.steps.get(start) instanceof final Literal literal) {
            this.position++;
            return whole(literal.value(), start);
        }
        final var token = peek();
        if (token == Token.OPEN) {
            next();
            final var value = or();
            if (peek() == Token.CLOSE) {
                next();
            } else if (this.position < this.to) {
                throw new CalculationException(ErrorType.SYNTAX, this.position);
            }
            return value;
        }
        if (token == Token.ANS) {
            next();
            return whole(this.context.answer(), start);
        }
        if (token == Token.CONSTANT_MEMORY) {
            next();
            if (!(peek() instanceof final Token digit && digit.kind() == Token.Kind.DIGIT)) {
                throw new CalculationException(ErrorType.SYNTAX, this.position);
            }
            next();
            return whole(this.context.constant(digit.digit()), start);
        }
        var system = this.radix;
        if (token != null && token.kind() == Token.Kind.RADIX) {
            next();
            system = switch (token) {
                case BINARY_VALUE -> Radix.BINARY;
                case OCTAL_VALUE -> Radix.OCTAL;
                case DECIMAL_VALUE -> Radix.DECIMAL;
                default -> Radix.HEXADECIMAL;
            };
        }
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

    private Token peek() {
        return this.position < this.to && this.steps.get(this.position) instanceof final Token token ? token : null;
    }

    private Token next() {
        final var token = peek();
        this.position++;
        return token;
    }
}
