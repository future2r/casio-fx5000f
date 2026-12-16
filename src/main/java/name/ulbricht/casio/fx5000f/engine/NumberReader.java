package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.List;

import name.ulbricht.casio.fx5000f.math.DecimalMath;
import name.ulbricht.casio.fx5000f.math.Precision;

/// Reads a number from the input line: digits with at most one decimal point, of which the first 10
/// significant ones count, optionally followed by
/// `E` and an exponent of one or two digits with an optional sign, or a sexagesimal value of up to
/// three parts, each ended by `°` (degrees, minutes, seconds).
final class NumberReader {

    /// Only 10 digits of a mantissa can be entered; further digits have no effect.
    private static final MathContext ENTRY = new MathContext(Precision.DISPLAY_DIGITS, RoundingMode.DOWN);

    private static final int EXPONENT_DIGITS = 2;
    private static final int SEXAGESIMAL_PARTS = 3;
    private static final BigDecimal SIXTY = BigDecimal.valueOf(60);

    private final List<Step> steps;
    private final int to;
    private int position;

    /// Prepares reading.
    ///
    /// @param steps the input line
    /// @param from  index of the first step of the number
    /// @param to    index after the last step that may belong to the number
    NumberReader(final List<Step> steps, final int from, final int to) {
        this.steps = steps;
        this.position = from;
        this.to = to;
    }

    /// Returns the index after the number, valid after [#read()].
    int end() {
        return this.position;
    }

    /// Reads the number.
    ///
    /// @return its value, rounded to the internal precision
    /// @throws CalculationException with a syntax error if the number is malformed, or a math error
    ///                              if it is out of range
    BigDecimal read() throws CalculationException {
        final var start = this.position;
        var value = mantissa();
        if (peek() == Token.EXP) {
            this.position++;
            value = value.scaleByPowerOfTen(exponent());
        } else if (peek() == Token.DMS) {
            value = sexagesimal(value);
        }
        try {
            return Precision.internal(value);
        } catch (ArithmeticException _) {
            throw new CalculationException(ErrorType.MATH, start);
        }
    }

    /// Reads digits and a decimal point; a number starting with `E` has the mantissa 1.
    private BigDecimal mantissa() throws CalculationException {
        final var digits = new StringBuilder();
        var point = false;
        while (peek() instanceof final Token token
                && (token.kind() == Token.Kind.DIGIT || token == Token.POINT)) {
            if (token == Token.POINT) {
                if (point) {
                    throw new CalculationException(ErrorType.SYNTAX, this.position);
                }
                point = true;
                digits.append('.');
            } else {
                digits.append(token.digit());
            }
            this.position++;
        }
        if (digits.isEmpty()) {
            if (peek() == Token.EXP) {
                return BigDecimal.ONE;
            }
            throw new CalculationException(ErrorType.SYNTAX, this.position);
        }
        if (digits.toString().equals(".")) {
            throw new CalculationException(ErrorType.SYNTAX, this.position - 1);
        }
        return new BigDecimal(digits.toString()).round(ENTRY);
    }

    private int exponent() throws CalculationException {
        var negative = false;
        if (peek() == Token.NEGATE || peek() == Token.MINUS) {
            negative = true;
            this.position++;
        }
        var exponent = 0;
        var count = 0;
        while (peek() instanceof final Token token && token.kind() == Token.Kind.DIGIT) {
            if (count == EXPONENT_DIGITS) {
                throw new CalculationException(ErrorType.SYNTAX, this.position);
            }
            exponent = exponent * 10 + token.digit();
            count++;
            this.position++;
        }
        if (count == 0) {
            throw new CalculationException(ErrorType.SYNTAX, this.position);
        }
        return negative ? -exponent : exponent;
    }

    /// Reads the further parts of a sexagesimal value after its first part.
    private BigDecimal sexagesimal(final BigDecimal degrees) throws CalculationException {
        var value = degrees;
        var unit = BigDecimal.ONE;
        for (var part = 1; part <= SEXAGESIMAL_PARTS; part++) {
            if (part > 1) {
                if (!(peek() instanceof final Token token
                        && (token.kind() == Token.Kind.DIGIT || token == Token.POINT))) {
                    break;
                }
                unit = unit.multiply(SIXTY);
                value = value.add(mantissa().divide(unit, DecimalMath.WORK));
            }
            if (peek() != Token.DMS) {
                break;
            }
            this.position++;
        }
        return value;
    }

    private Step peek() {
        return this.position < this.to ? this.steps.get(this.position) : null;
    }
}
