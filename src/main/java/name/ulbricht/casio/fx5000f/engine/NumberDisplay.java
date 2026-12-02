package name.ulbricht.casio.fx5000f.engine;

/// The number on the lower display: the mantissa of up to 10 digits with its sign and decimal point,
/// and the two-digit exponent, shown smaller at the right.
///
/// The mantissa may also hold a sexagesimal value such as `36°32°18.4`.
///
/// @param mantissa the mantissa, such as `-1.035` or `400.`
/// @param exponent the exponent, such as `-03` or `12`, or the empty string if there is none
public record NumberDisplay(String mantissa, String exponent) {

    /// The display after clearing: `0.`.
    public static final NumberDisplay ZERO = new NumberDisplay("0.", "");

    /// Returns the display as text, with the exponent after a `^`, such as `1.035^-03`.
    @Override
    public String toString() {
        return this.exponent.isEmpty() ? this.mantissa : this.mantissa + "^" + this.exponent;
    }
}
