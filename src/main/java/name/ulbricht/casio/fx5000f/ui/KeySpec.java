package name.ulbricht.casio.fx5000f.ui;

import name.ulbricht.casio.fx5000f.engine.Key;

/// A key of the case: where it is, how it looks and what is printed on and around it.
///
/// The labels around a key are written in a small markup: parts separated by `|`, each starting with
/// a colour letter and a colon (`b` brown for SHIFT functions, `r` red for ALPHA characters and
/// constants, `g` green for Base-n, `u` blue for statistics); text in square brackets is boxed. For
/// example `b:Abs|r:[a]`.
///
/// @param key        the key
/// @param x          centre of the key
/// @param y          centre of the key
/// @param width      width of the key including its black rim
/// @param height     height of the key including its black rim
/// @param face       colour of the key
/// @param label      text on the key
/// @param aboveLeft  labels above the key, left-aligned
/// @param aboveRight labels above the key, right-aligned
/// @param belowLeft  labels below the key, left-aligned
/// @param belowRight labels below the key, right-aligned
record KeySpec(Key key, double x, double y, double width, double height, Face face, String label,
        String aboveLeft, String aboveRight, String belowLeft, String belowRight) {

    /// The colours of the keys.
    enum Face {
        /// Light grey function key with dark text.
        LIGHT,
        /// Black number key with white text.
        DARK,
        /// Grey key with white text (DEL, AC, EXE).
        GREY,
        /// Orange key with white text (SHIFT, FMLA).
        ORANGE,
        /// Red key with white text (ALPHA).
        RED
    }

    /// Tells whether a point lies on the key.
    boolean contains(final double px, final double py) {
        return Math.abs(px - this.x) <= this.width / 2 && Math.abs(py - this.y) <= this.height / 2;
    }
}
