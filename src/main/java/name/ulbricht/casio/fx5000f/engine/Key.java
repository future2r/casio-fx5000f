package name.ulbricht.casio.fx5000f.engine;

/// The keys of the fx-5000F, named after their main label, row by row from the top.
public enum Key {

    /// `SHIFT`: the next key gives its function printed above it.
    SHIFT,
    /// `ALPHA`: the next key gives its letter.
    ALPHA,
    /// `Prog`; shifted: constant memory `K`.
    PROG,
    /// Cursor left; shifted: `LOOK`.
    LEFT,
    /// Cursor right; shifted: `INS`.
    RIGHT,
    /// `MODE`; shifted: unit of the following angle.
    MODE,

    /// `:`; shifted: `◢`.
    COLON,
    /// `ENG`; shifted: `←ENG`.
    ENG,
    /// `√`.
    SQRT,
    /// `x²`; shifted: `Abs`.
    SQUARE,
    /// `log`; shifted: `10ˣ`.
    LOG,
    /// `ln`; shifted: `eˣ`.
    LN,

    /// `x⁻¹`; shifted: `x!`.
    RECIPROCAL,
    /// `°'"`; shifted: `←°'"`.
    DMS,
    /// `hyp`.
    HYP,
    /// `sin`; shifted: `sin⁻¹`.
    SIN,
    /// `cos`; shifted: `cos⁻¹`.
    COS,
    /// `tan`; shifted: `tan⁻¹`.
    TAN,

    /// `(−)`; shifted: `=`.
    NEGATE,
    /// `→`; shifted: `⌟`.
    STORE,
    /// `(`; shifted: `,`.
    OPEN,
    /// `)`; shifted: `;`.
    CLOSE,
    /// `xⁿ`; shifted: `xʸ`.
    POWER,
    /// `ˣ√`; shifted: `∛`.
    ROOT,

    /// `7`.
    DIGIT_7,
    /// `8`.
    DIGIT_8,
    /// `9`.
    DIGIT_9,
    /// `DEL`; shifted: `Mcl`.
    DEL,
    /// `AC`; shifted: `Scl`.
    AC,
    /// `4`.
    DIGIT_4,
    /// `5`.
    DIGIT_5,
    /// `6`.
    DIGIT_6,
    /// `×`.
    TIMES,
    /// `÷`.
    DIVIDE,
    /// `1`.
    DIGIT_1,
    /// `2`.
    DIGIT_2,
    /// `3`.
    DIGIT_3,
    /// `+`.
    PLUS,
    /// `−`.
    MINUS,
    /// `0`; shifted: `Rnd`.
    DIGIT_0,
    /// `.`; shifted: `Ran#`.
    POINT,
    /// `EXP`; shifted: `π`.
    EXP,
    /// `FMLA`.
    FMLA,
    /// `EXE`; shifted: `Ans`.
    EXE;

    /// Returns the key of a digit.
    ///
    /// @param digit 0 to 9
    /// @return the key
    public static Key digit(final int digit) {
        return valueOf("DIGIT_" + digit);
    }

    /// Returns the digit of a digit key.
    ///
    /// @return 0 to 9, or -1 if this is no digit key
    public int digit() {
        return name().startsWith("DIGIT_") ? name().charAt(name().length() - 1) - '0' : -1;
    }
}
