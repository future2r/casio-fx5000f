package name.ulbricht.casio.fx5000f.engine;

/// The status indicators of the display.
public enum Indicator {

    /// `SHIFT` was pressed.
    SHIFT("S"),
    /// `MODE` was pressed.
    MODE("M"),
    /// `ALPHA` was pressed.
    ALPHA("A"),
    /// `xⁿ` was pressed.
    POWER("xⁿ"),
    /// `hyp` was pressed.
    HYP("hyp"),
    /// The WRT mode for writing user formulas.
    WRT("WRT"),
    /// The PCL mode for deleting user formulas.
    PCL("PCL"),
    /// The SD mode for standard deviation.
    SD("SD"),
    /// The LR mode for regression.
    LR("LR"),
    /// Base-n mode, binary.
    BINARY("b"),
    /// Base-n mode, octal.
    OCTAL("o"),
    /// Base-n mode, decimal.
    DECIMAL("d"),
    /// Base-n mode, hexadecimal.
    HEXADECIMAL("h"),
    /// The calculation stopped to show an intermediate result.
    DISP("Disp"),
    /// A number of decimal places is specified.
    FIX("Fix"),
    /// A number of significant digits is specified.
    SCI("Sci"),
    /// Angles are in degrees.
    DEGREES("D"),
    /// Angles are in radians.
    RADIANS("R"),
    /// Angles are in grads.
    GRADS("G");

    private final String label;

    Indicator(final String label) {
        this.label = label;
    }

    /// Returns the text of the indicator on the display.
    ///
    /// @return the label, such as `Fix`
    public String label() {
        return this.label;
    }
}
