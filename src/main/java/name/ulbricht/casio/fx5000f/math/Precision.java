package name.ulbricht.casio.fx5000f.math;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

/// The calculator's number range and precision: internal values have a 12-digit mantissa, displayed
/// values 10 digits, and every value lies between ±1×10⁻⁹⁹ and ±9.999999999×10⁹⁹ or is 0.
public final class Precision {

    /// Significant digits of internal values.
    public static final int INTERNAL_DIGITS = 12;

    /// Significant digits of displayed values.
    public static final int DISPLAY_DIGITS = 10;

    /// Rounding to the internal precision.
    public static final MathContext INTERNAL = new MathContext(INTERNAL_DIGITS, RoundingMode.HALF_UP);

    /// The smallest value that is out of range: 10¹⁰⁰.
    private static final BigDecimal OVERFLOW = BigDecimal.ONE.movePointRight(100);

    /// The smallest value that is not rounded to 0: 10⁻⁹⁹.
    private static final BigDecimal UNDERFLOW = BigDecimal.ONE.movePointLeft(99);

    private Precision() {
    }

    /// Rounds a computed value to the internal precision and checks its range.
    ///
    /// @param x the exact or highly precise value
    /// @return the value with at most 12 significant digits; 0 if its magnitude is below 10⁻⁹⁹
    /// @throws ArithmeticException if the rounded magnitude is 10¹⁰⁰ or more
    public static BigDecimal internal(final BigDecimal x) {
        final var rounded = x.round(INTERNAL);
        final var magnitude = rounded.abs();
        if (magnitude.compareTo(OVERFLOW) >= 0) {
            throw new ArithmeticException("overflow: " + x);
        }
        if (magnitude.compareTo(UNDERFLOW) < 0) {
            return BigDecimal.ZERO;
        }
        return rounded.stripTrailingZeros();
    }

    /// Rounds an internal value to fewer significant digits for the display. A value that rounding would
    /// lift to 10¹⁰⁰, which the two-digit exponent cannot show, is cut off instead.
    ///
    /// @param x      an internal value
    /// @param digits the number of significant digits
    /// @return the rounded value
    public static BigDecimal round(final BigDecimal x, final int digits) {
        final var rounded = x.round(new MathContext(digits, RoundingMode.HALF_UP));
        return rounded.abs().compareTo(OVERFLOW) < 0 ? rounded : x.round(new MathContext(digits, RoundingMode.DOWN));
    }

    /// Returns the exponent of a number in scientific notation: `x = m × 10^e` with `1 <= |m| < 10`.
    ///
    /// @param x a number other than 0
    /// @return the exponent `e`
    public static int exponent(final BigDecimal x) {
        return x.precision() - x.scale() - 1;
    }
}
