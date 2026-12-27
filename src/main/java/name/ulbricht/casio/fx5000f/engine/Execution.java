package name.ulbricht.casio.fx5000f.engine;

import java.util.List;

/// A [Program] that is being carried out or was carried out last, and the formula the upper display
/// shows with its prompts and results.
final class Execution {

    private final Program program;
    private final int memory;
    private List<Step> shown = List.of();
    private int offset;

    /// Creates the execution of an input line or built-in formula from its beginning.
    Execution(final Program program) {
        this(program, -1);
    }

    /// Creates the execution of a user formula from its beginning.
    ///
    /// @param memory the memory of the user formula, or -1 if the program is none
    Execution(final Program program, final int memory) {
        this.program = program;
        this.memory = memory;
    }

    /// Returns the execution of the same program from its beginning.
    Execution restarted() {
        return new Execution(this.program.restarted(), this.memory);
    }

    Program program() {
        return this.program;
    }

    /// Returns the memory of the user formula, or -1 if the program is none. The text of a user formula
    /// is shown with its results, and an error shows its name.
    int memory() {
        return this.memory;
    }

    /// Tells whether the program is a user formula.
    boolean userFormula() {
        return this.memory >= 0;
    }

    /// Carries out the program up to the next prompt, pause or its end.
    Program.Stop run(final Processor processor) throws CalculationException {
        try {
            return this.program.run(processor);
        } finally {
            if (this.shown != this.program.display()) {
                this.shown = this.program.display();
                this.offset = 0;
            }
        }
    }

    /// Returns the text of the formula.
    String text() {
        return InputLine.text(this.shown);
    }

    /// Returns the index of the first visible character of the formula.
    int offset() {
        return this.offset;
    }

    /// Shifts the formula by one character; the last character may move up to the second last position.
    void shift(final int direction) {
        this.offset = Math.max(0, Math.min(this.offset + direction, text().length() - (Display.WIDTH - 1)));
    }
}
