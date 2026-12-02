package name.ulbricht.casio.fx5000f.engine;

import java.io.Serial;

/// An error during a calculation, with the position in the input line where it occurred.
public final class CalculationException extends Exception {

    @Serial
    private static final long serialVersionUID = 1L;

    /// The type of error.
    private final ErrorType type;

    /// The index of the step at which the error occurred.
    private final int position;

    /// Creates the exception.
    ///
    /// @param type     the type of error
    /// @param position the index of the step at which the error occurred; the length of the input if
    ///                 it occurred at its end
    public CalculationException(final ErrorType type, final int position) {
        super(type.message() + " at step " + position);
        this.type = type;
        this.position = position;
    }

    /// Returns the type of error.
    ///
    /// @return the type
    public ErrorType type() {
        return this.type;
    }

    /// Returns the index of the step at which the error occurred.
    ///
    /// @return the step index
    public int position() {
        return this.position;
    }
}
