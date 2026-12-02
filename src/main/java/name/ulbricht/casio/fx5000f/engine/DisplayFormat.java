package name.ulbricht.casio.fx5000f.engine;

/// How results are displayed: normally, with a fixed number of decimal places, or with a fixed
/// number of significant digits in exponential form.
///
/// @param mode   the kind of format
/// @param digits decimal places (0 to 9) for [Mode#FIX], significant digits (1 to 10) for
///               [Mode#SCI], ignored for [Mode#NORM]
public record DisplayFormat(Mode mode, int digits) {

    /// The kinds of format.
    public enum Mode {
        /// Up to 10 digits; exponential form from 10¹⁰ on and below 0.01.
        NORM,
        /// Fixed number of decimal places (`MODE 7`).
        FIX,
        /// Fixed number of significant digits (`MODE 8`).
        SCI
    }

    /// The normal format.
    public static final DisplayFormat NORM = new DisplayFormat(Mode.NORM, 0);
}
