package name.ulbricht.casio.fx5000f.engine;

/// The calculation modes, selected with `MODE` and an arithmetic key.
public enum CalculationMode {

    /// General calculations (`MODE +`).
    COMP,
    /// Binary, octal, decimal and hexadecimal calculations (`MODE −`).
    BASE_N,
    /// Standard deviation (`MODE ×`).
    SD,
    /// Regression (`MODE ÷`).
    LR
}
