package name.ulbricht.casio.fx5000f.engine;

import java.util.Locale;

/// The number systems of the Base-n mode. Values are whole numbers; binary, octal and hexadecimal
/// show negative values as two's complement with 10, 30 and 32 bits (10, 10 and 8 digits), decimal
/// values range over 32 bits with a sign.
public enum Radix {

    /// Binary, 10 digits.
    BINARY(2, 10),
    /// Octal, 10 digits.
    OCTAL(8, 30),
    /// Decimal, 10 digits with sign.
    DECIMAL(10, 32),
    /// Hexadecimal, 8 digits.
    HEXADECIMAL(16, 32);

    private final int base;
    private final int bits;

    Radix(final int base, final int bits) {
        this.base = base;
        this.bits = bits;
    }

    private long min() {
        return -(1L << (this.bits - 1));
    }

    private long max() {
        return (1L << (this.bits - 1)) - 1;
    }

    /// Tells whether a value can be shown in this number system.
    private boolean fits(final long value) {
        return value >= min() && value <= max();
    }

    /// Writes a value as the display shows it: digits of this number system (hexadecimal B and D in
    /// lower case, as on the seven-segment display) and a decimal point.
    ///
    /// @param value the value
    /// @return the text, such as `7b.`, or `null` if the value does not fit
    public String format(final long value) {
        if (!fits(value)) {
            return null;
        }
        final String digits;
        if (this == DECIMAL) {
            digits = Long.toString(value);
        } else {
            digits = Long.toString(value & ((1L << this.bits) - 1), this.base).toUpperCase(Locale.ROOT)
                    .replace('B', 'b').replace('D', 'd');
        }
        return digits + ".";
    }

    /// Reads the digits of a value; for binary, octal and hexadecimal they are a two's complement.
    ///
    /// @param digits the digits, `0`–`9` and `A`–`F`
    /// @return the value
    /// @throws NumberFormatException if a digit is not valid in this number system or there are too
    ///                               many digits
    /// @throws ArithmeticException   if a decimal value is too large
    public long parse(final String digits) {
        final var maxDigits = this == HEXADECIMAL ? 8 : 10;
        if (digits.isEmpty() || digits.length() > maxDigits) {
            throw new NumberFormatException(digits);
        }
        final var pattern = Long.parseLong(digits, this.base);
        if (this == DECIMAL) {
            if (pattern > max()) {
                throw new ArithmeticException(digits);
            }
            return pattern;
        }
        return pattern > max() ? pattern - (1L << this.bits) : pattern;
    }
}
