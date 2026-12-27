package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;
import java.math.RoundingMode;

import name.ulbricht.casio.fx5000f.math.Precision;

/// Formats internal values for the lower display.
///
/// The display has 10 digit positions. In the normal format a value is rounded to 10 significant
/// digits; if a leading `0.` takes positions, the digits that no longer fit are cut off (1÷3 shows
/// `0.333333333`). Values of 10¹⁰ or more and below 0.01 are shown in exponential form.
final class Formatter {

    private static final int POSITIONS = Precision.DISPLAY_DIGITS;
    private static final BigDecimal EXPONENTIAL_FROM = BigDecimal.ONE.movePointRight(POSITIONS);
    private static final BigDecimal EXPONENTIAL_BELOW = new BigDecimal("0.01");
    private static final BigDecimal SMALLEST_ENG_MANTISSA = new BigDecimal("0.001");
    private static final BigDecimal MAX_SEXAGESIMAL = new BigDecimal("2777777.777");
    private static final int SEXAGESIMAL_DIGITS = 8;
    private static final BigDecimal SIXTY = BigDecimal.valueOf(60);
    private static final int MAX_EXPONENT = 99;

    private Formatter() {
    }

    /// Formats a value in the given format.
    static NumberDisplay format(final BigDecimal value, final DisplayFormat format) {
        return switch (format.mode()) {
            case NORM -> norm(value);
            case FIX -> fix(value, format.digits());
            case SCI -> sci(value, format.digits());
        };
    }

    /// Formats a value in the normal format.
    static NumberDisplay norm(final BigDecimal value) {
        if (value.signum() == 0) {
            return NumberDisplay.ZERO;
        }
        final var rounded = Precision.round(value, POSITIONS);
        final var magnitude = rounded.abs();
        if (magnitude.compareTo(EXPONENTIAL_FROM) >= 0 || magnitude.compareTo(EXPONENTIAL_BELOW) < 0) {
            final var exponent = Precision.exponent(rounded);
            return exponential(rounded.movePointLeft(exponent).stripTrailingZeros(), exponent);
        }
        return new NumberDisplay(fitted(rounded), "");
    }

    /// Returns the value of a normal display, which a following calculation continues with.
    static Literal literal(final BigDecimal value) {
        final var display = norm(value);
        final var mantissa = new BigDecimal(display.mantissa());
        final var exponent = display.exponent().isEmpty() ? 0 : Integer.parseInt(display.exponent());
        final var text = display.exponent().isEmpty() ? display.mantissa()
                : display.mantissa() + Token.EXP.text() + display.exponent();
        return new Literal(Precision.internal(mantissa.scaleByPowerOfTen(exponent)), text);
    }

    /// Formats a value with a fixed number of decimal places; values that do not fit in 10 positions
    /// are shown in exponential form with as many decimal places.
    private static NumberDisplay fix(final BigDecimal value, final int places) {
        for (var integerDigits = integerDigits(value); integerDigits <= POSITIONS; integerDigits++) {
            final var fixed = value.setScale(Math.min(places, POSITIONS - integerDigits), RoundingMode.HALF_UP);
            // rounding up may need one more digit in front of the decimal point
            if (integerDigits(fixed) <= integerDigits) {
                return new NumberDisplay(text(fixed), "");
            }
        }
        return sci(value, Math.min(places + 1, POSITIONS));
    }

    /// Formats a value in exponential form with a fixed number of significant digits.
    private static NumberDisplay sci(final BigDecimal value, final int digits) {
        if (value.signum() == 0) {
            return new NumberDisplay(text(BigDecimal.ZERO.setScale(digits - 1)), "00");
        }
        final var rounded = Precision.round(value, digits);
        final var exponent = Precision.exponent(rounded);
        return exponential(rounded.movePointLeft(exponent).setScale(digits - 1, RoundingMode.HALF_UP), exponent);
    }

    private static NumberDisplay exponential(final BigDecimal mantissa, final int exponent) {
        return new NumberDisplay(text(mantissa), exponent(exponent));
    }

    /// Returns the exponent of the engineering form: a multiple of 3 with a mantissa from 1 to 999.
    static int engineeringExponent(final BigDecimal value) {
        if (value.signum() == 0) {
            return 0;
        }
        return Math.floorDiv(Precision.exponent(Precision.round(value, POSITIONS)), 3) * 3;
    }

    /// Formats a value with a given exponent of ten, for the `ENG` keys.
    ///
    /// @return the display, or `null` if the mantissa does not fit
    static NumberDisplay engineering(final BigDecimal value, final int exponent) {
        if (Math.abs(exponent) > MAX_EXPONENT) {
            return null;
        }
        final var mantissa = Precision.round(value, POSITIONS).movePointLeft(exponent);
        if (mantissa.signum() != 0 && (mantissa.abs().compareTo(EXPONENTIAL_FROM) >= 0
                || mantissa.abs().compareTo(SMALLEST_ENG_MANTISSA) < 0)) {
            return null;
        }
        return new NumberDisplay(fitted(mantissa), exponent(exponent));
    }

    /// Formats a value in degrees as degrees, minutes and seconds with up to 8 digits; the seconds
    /// are rounded to the digits that remain. Seconds and minutes without room for their whole part are
    /// left out: the higher digits have priority.
    ///
    /// @return the display, or `null` if the value is out of range
    static NumberDisplay sexagesimal(final BigDecimal value) {
        if (value.abs().compareTo(MAX_SEXAGESIMAL) > 0) {
            return null;
        }
        final var magnitude = value.abs();
        final var degrees = magnitude.setScale(0, RoundingMode.DOWN);
        final var exactMinutes = magnitude.subtract(degrees).multiply(SIXTY);
        final var minutes = exactMinutes.setScale(0, RoundingMode.DOWN);
        final var exactSeconds = exactMinutes.subtract(minutes).multiply(SIXTY);
        final var sign = value.signum() < 0 ? "-" : "";
        final var separator = Token.DMS.text();
        final var withMinutes = integerDigits(degrees) + integerDigits(minutes);
        if (withMinutes > SEXAGESIMAL_DIGITS) {
            return new NumberDisplay(sign + degrees.toPlainString() + separator, "");
        }
        final var withSeconds = withMinutes + integerDigits(exactSeconds);
        if (withSeconds > SEXAGESIMAL_DIGITS) {
            return new NumberDisplay(sign + degrees.toPlainString() + separator + minutes.toPlainString() + separator,
                    "");
        }
        final var seconds = exactSeconds.setScale(SEXAGESIMAL_DIGITS - withSeconds, RoundingMode.HALF_UP);
        return sexagesimal(sign, degrees, minutes, seconds);
    }

    /// Writes degrees, minutes and seconds, carrying 60 seconds that come from rounding over to the
    /// minutes, and 60 minutes to the degrees.
    private static NumberDisplay sexagesimal(final String sign, final BigDecimal wholeDegrees,
            final BigDecimal wholeMinutes, final BigDecimal roundedSeconds) {
        var degrees = wholeDegrees;
        var minutes = wholeMinutes;
        var seconds = roundedSeconds;
        if (seconds.compareTo(SIXTY) >= 0) {
            seconds = seconds.subtract(SIXTY);
            minutes = minutes.add(BigDecimal.ONE);
        }
        if (minutes.compareTo(SIXTY) >= 0) {
            minutes = minutes.subtract(SIXTY);
            degrees = degrees.add(BigDecimal.ONE);
        }
        final var zero = degrees.signum() == 0 && minutes.signum() == 0 && seconds.signum() == 0;
        final var secondsText = seconds.signum() == 0 ? "0" : seconds.stripTrailingZeros().toPlainString();
        final var separator = Token.DMS.text();
        return new NumberDisplay((zero ? "" : sign) + degrees.toPlainString() + separator
                + minutes.toPlainString() + separator + secondsText, "");
    }

    /// Fits a value rounded to 10 significant digits into the 10 positions, cutting off the digits
    /// that a leading `0.` pushes out.
    private static String fitted(final BigDecimal rounded) {
        final var places = Math.max(0, POSITIONS - integerDigits(rounded));
        return text(rounded.setScale(places, RoundingMode.DOWN).stripTrailingZeros());
    }

    /// Writes a number without exponent, always with a decimal point.
    private static String text(final BigDecimal value) {
        final var plain = value.scale() < 0 ? value.setScale(0).toPlainString() : value.toPlainString();
        return plain.contains(".") ? plain : plain + ".";
    }

    private static String exponent(final int exponent) {
        final var digits = String.format("%02d", Math.abs(exponent));
        return exponent < 0 ? "-" + digits : digits;
    }

    /// The number of digits in front of the decimal point, at least 1.
    private static int integerDigits(final BigDecimal value) {
        return value.abs().compareTo(BigDecimal.ONE) < 0 ? 1 : Precision.exponent(value) + 1;
    }
}
