package name.ulbricht.casio.fx5000f.engine;

/// The errors the calculator reports, with their messages.
public enum ErrorType {

    /// Mistake in the format of the calculation.
    SYNTAX("Syn ERROR"),
    /// Result or argument out of range, or an illegal operation such as division by zero.
    MATH("Ma ERROR"),
    /// More than 8 pending values or 20 pending operations.
    STACK("Stk ERROR"),
    /// More than 16 different variables in one formula.
    MEMORY("Mem ERROR");

    private final String message;

    ErrorType(final String message) {
        this.message = message;
    }

    /// Returns the message shown on the display.
    ///
    /// @return the message, such as `Ma ERROR`
    public String message() {
        return this.message;
    }
}
