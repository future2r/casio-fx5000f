package name.ulbricht.casio.fx5000f.engine;

import java.util.List;

/// What the calculator works on: the input line, the value entered for a variable, the formula being
/// carried out and the result, and everything the keys do with them.
///
/// The [Keyboard] calls it, the [Display] shows it. A [Program] is carried out by the [Processor]; user
/// formulas are kept in the [FormulaMemories].
final class Worksheet {

    /// The operation modes.
    enum Operation {
        /// Calculations and execution of formulas (`MODE 1`).
        RUN,
        /// Writing user formulas (`MODE 2`).
        WRT,
        /// Deleting user formulas (`MODE 3`).
        PCL
    }

    /// Where an error occurred.
    enum Place {
        /// In the input line, or in a built-in formula.
        LINE,
        /// In the value entered for a variable.
        ENTRY,
        /// In a user formula.
        FORMULA
    }

    /// What the calculator is doing.
    enum State {
        /// Editing the input line, or a user formula in the WRT mode.
        INPUT,
        /// Selecting a user formula memory in the WRT or PCL mode.
        LIST,
        /// Asking for the value of a variable.
        PROMPT,
        /// Showing a result.
        RESULT,
        /// Showing an intermediate result, waiting for `EXE`.
        PAUSED,
        /// Showing an error message.
        ERROR
    }

    private final Modifiers modifiers;
    private final Processor processor;
    private final FormulaMemories memories = new FormulaMemories();

    private final InputLine input = new InputLine();
    private final InputLine entry = new InputLine();
    private State state = State.INPUT;
    private Operation operation = Operation.RUN;
    /// Whether the input line is the formula of the selected memory, being written in the WRT mode.
    private boolean writing;

    private NumberDisplay lower = NumberDisplay.ZERO;
    private String label = "";
    private Integer engineeringExponent;
    private CalculationException error;
    private Place place = Place.LINE;

    /// The program being carried out or carried out last; `null` if there is none.
    private Execution execution;
    /// Whether the formula is shown instead of the value being entered.
    private boolean look;
    private int formulaNumber;

    Worksheet(final Modifiers modifiers, final Processor processor) {
        this.modifiers = modifiers;
        this.processor = processor;
    }

    Processor processor() {
        return this.processor;
    }

    FormulaMemories memories() {
        return this.memories;
    }

    State state() {
        return this.state;
    }

    Operation operation() {
        return this.operation;
    }

    /// Tells whether the input line is the formula of the selected memory, being written in the WRT mode.
    boolean writing() {
        return this.writing;
    }

    /// Returns the execution of the current program, or `null` if there is none.
    Execution execution() {
        return this.execution;
    }

    /// Returns the number of the result or of the variable asked for; `null` after an error.
    NumberDisplay lower() {
        return this.lower;
    }

    /// Returns the name of the variable with `?` or `=`, or the empty string.
    String label() {
        return this.label;
    }

    /// Returns the error shown last.
    CalculationException error() {
        return this.error;
    }

    /// Returns where the error occurred.
    Place place() {
        return this.place;
    }

    /// The line the cursor works on: the value entered for a variable, or the input line.
    InputLine line() {
        return this.state == State.PROMPT ? this.entry : this.input;
    }

    /// Tells whether the upper display shows the value being entered rather than the formula.
    boolean showsEntry() {
        return !this.entry.isEmpty() && !this.look;
    }

    /// The number of steps still free in the user formula memory.
    int freeSteps() {
        return this.writing ? this.memories.freeSteps(this.input.size()) : this.memories.freeSteps();
    }

    /// Handles `AC`: in the PCL mode it deletes the selected user formula; in the RUN mode it clears
    /// the display.
    void allClear() {
        if (this.operation == Operation.RUN) {
            clear();
        } else if (this.operation == Operation.PCL && this.state == State.LIST) {
            this.memories.delete();
        }
    }

    /// Changes the operation mode; a user formula being written is stored.
    void operation(final Operation next) {
        if (this.writing) {
            this.memories.store(this.input.steps());
            this.writing = false;
        }
        clear();
        this.operation = next;
        if (next != Operation.RUN) {
            this.memories.newMode(this.processor.mode());
            this.state = State.LIST;
        }
    }

    /// Selects a calculation mode: while a memory is selected in the WRT mode, the one of its formula.
    void calculation(final CalculationMode next) {
        if (this.operation == Operation.RUN) {
            this.processor.mode(next);
            clear();
        } else if (this.operation == Operation.WRT && !this.writing) {
            this.memories.mode(next);
        }
    }

    /// The calculation mode: in the WRT mode the one of the selected user formula memory.
    CalculationMode calculation() {
        return this.operation == Operation.WRT ? this.memories.mode() : this.processor.mode();
    }

    /// Selects a user formula memory before or after the selected one.
    void selectMemory(final int step) {
        this.memories.select(this.memories.selection() + step);
    }

    /// Deletes all user formulas in the PCL mode.
    void deleteAllMemories() {
        if (this.operation == Operation.PCL) {
            this.memories.deleteAll();
        }
    }

    /// Shows the formula of the selected memory for writing in the WRT mode.
    void writeSelected() {
        if (this.operation == Operation.WRT) {
            write(0);
        }
    }

    /// Shows the formula of the selected memory for writing.
    private void write(final int position) {
        this.writing = true;
        this.input.replace(this.memories.selected().steps(), position);
        this.state = State.INPUT;
    }

    private void clear() {
        this.modifiers.clear();
        this.input.clear();
        this.entry.clear();
        this.state = State.INPUT;
        this.error = null;
        this.engineeringExponent = null;
        this.processor.clearDisplayed();
        this.lower = NumberDisplay.ZERO;
        this.label = "";
        this.execution = null;
        this.look = false;
    }

    /// Enters the datum of the input line into the statistics with `DT`, or deletes it with `Cl`.
    /// Variables are read with their current values. Without input, `DT` enters the last datum again and
    /// `Cl` deletes it. In the WRT mode they become steps of the formula.
    void datum(final boolean delete) {
        if (this.writing) {
            enter(delete ? Token.DATA_DELETE : Token.DATA_INPUT);
            return;
        }
        if (this.state != State.INPUT && this.state != State.RESULT) {
            return;
        }
        final var repeated = this.state == State.RESULT || this.input.isEmpty();
        if (repeated && !this.processor.hasDatum()) {
            return;
        }
        this.execution = null;
        try {
            this.lower = repeated ? this.processor.repeatDatum(delete)
                    : this.processor.datum(this.input.steps(), 0, this.input.size(), delete);
        } catch (final CalculationException e) {
            fail(e, Place.LINE);
            return;
        }
        this.engineeringExponent = null;
        this.input.clear();
        this.label = "";
        this.state = State.RESULT;
    }

    /// Puts a step into the line at the cursor. After a result, an operator continues with the
    /// displayed value; any other step starts a new input.
    void enter(final Step step) {
        if (this.state == State.RESULT) {
            final var start = continues(step) ? List.<Step>of(this.processor.literal()) : List.<Step>of();
            this.input.replace(start, start.size());
            this.state = State.INPUT;
            this.execution = null;
        }
        this.engineeringExponent = null;
        this.look = false;
        line().enter(step, this.writing ? freeSteps() > 0 : line().size() < Calculator.MAX_STEPS);
    }

    private static boolean continues(final Step step) {
        return step instanceof final Token token && switch (token.kind()) {
            case BINARY, POSTFIX, SUPERSCRIPT, STORE -> true;
            case BASE_N -> token == Token.AND || token == Token.OR || token == Token.XOR;
            default -> false;
        };
    }

    /// Moves the cursor, shifts the formula being carried out, or after a result shows the last input
    /// line again with the cursor at its end.
    void cursorLeft() {
        if (cursorIsShown()) {
            line().left();
        } else if (this.state == State.PROMPT || builtIn()) {
            shiftFormula(-1);
        } else {
            edit(this.input.size());
        }
    }

    /// Moves the cursor, shifts the formula being carried out, or after a result shows the last input
    /// line again with the cursor at its beginning.
    void cursorRight() {
        if (cursorIsShown()) {
            line().right();
        } else if (this.state == State.PROMPT || builtIn()) {
            shiftFormula(1);
        } else {
            edit(0);
        }
    }

    private boolean cursorIsShown() {
        return this.state == State.INPUT || this.state == State.PROMPT && showsEntry();
    }

    /// Shows the formula instead of the value being entered, or the value again.
    void toggleLook() {
        this.look = this.state == State.PROMPT && !this.look;
    }

    /// Switches between inserting and replacing steps.
    void toggleInsert() {
        if (this.state != State.RESULT) {
            line().toggleInsert();
        }
    }

    /// Shifts the formula on the upper display by one character.
    void shiftFormula(final int direction) {
        this.execution.shift(direction);
    }

    /// Shows the last input line again for editing.
    private void edit(final int position) {
        this.state = State.INPUT;
        this.error = null;
        if (this.lower == null) {
            this.lower = NumberDisplay.ZERO;
        }
        this.input.moveTo(position);
        this.engineeringExponent = null;
    }

    /// Goes to the position of an error, if it can be corrected.
    void correct() {
        final var position = this.error.position();
        if (this.place == Place.ENTRY) {
            prompt(position);
            this.error = null;
        } else if (this.place == Place.FORMULA) {
            final var memory = this.execution.memory();
            operation(Operation.WRT);
            this.memories.select(memory);
            write(position);
        } else if (!builtIn()) {
            edit(Math.min(position, this.input.size()));
        }
    }

    /// Deletes the step at the cursor.
    void delete() {
        if (this.state == State.INPUT || this.state == State.PROMPT) {
            this.look = false;
            line().delete();
        }
    }

    /// Handles `EXE`: takes the entered value, carries out the last program again, or carries out the
    /// input line.
    void execute() {
        switch (this.state) {
            case PROMPT -> accept();
            case RESULT -> {
                if (this.execution != null) {
                    start(this.execution.restarted());
                }
            }
            default -> {
                if (!this.writing && !this.input.isEmpty()) {
                    executeInput();
                }
            }
        }
    }

    private void executeInput() {
        this.input.endInsert();
        if (this.input.steps().getFirst() == Token.PROG) {
            executeMemory();
        } else {
            start(new Execution(Program.of(List.copyOf(this.input.steps()))));
        }
    }

    /// Carries out the user formula of the input line `Prog n` in its calculation mode, which stays
    /// selected.
    private void executeMemory() {
        final var index = this.input.size() == 2 ? FormulaMemories.index(this.input.steps().get(1).text()) : -1;
        if (index < 0) {
            fail(new CalculationException(ErrorType.SYNTAX, 1), Place.LINE);
            return;
        }
        final var formula = this.memories.get(index);
        if (!formula.isFree()) {
            if (formula.mode() != this.processor.mode()) {
                this.processor.mode(formula.mode());
            }
            start(new Execution(Program.of(formula.steps()), index));
        }
    }

    private void start(final Execution next) {
        this.execution = next;
        this.label = "";
        resume();
    }

    /// Carries out the program up to the next prompt, pause or its end.
    void resume() {
        final Program.Stop stop;
        try {
            stop = this.execution.run(this.processor);
        } catch (final CalculationException e) {
            fail(e, this.execution.userFormula() ? Place.FORMULA : Place.LINE);
            return;
        }
        this.engineeringExponent = null;
        if (stop == Program.Stop.PROMPT) {
            this.entry.clear();
            prompt(0);
            return;
        }
        final var outcome = this.execution.program().outcome();
        this.lower = outcome.number();
        this.label = outcome.variable() == null ? "" : field(outcome.variable()) + "=";
        this.state = stop == Program.Stop.PAUSE ? State.PAUSED : State.RESULT;
    }

    /// Asks for the value of a variable.
    ///
    /// @param position the position of the cursor in the entry
    private void prompt(final int position) {
        final var name = this.execution.program().variable();
        this.state = State.PROMPT;
        this.label = field(name) + "?";
        this.lower = this.processor.variable(name);
        this.entry.moveTo(position);
        this.look = false;
    }

    /// Takes the entered value for the prompted variable; without an entry the variable keeps its
    /// value.
    private void accept() {
        if (!this.entry.isEmpty()) {
            try {
                this.processor.variable(this.execution.program().variable(), this.entry.steps());
            } catch (final CalculationException e) {
                fail(e, Place.ENTRY);
                return;
            }
        }
        this.execution.program().answered();
        resume();
    }

    /// Tells whether the program is a built-in formula.
    private boolean builtIn() {
        return this.execution != null && this.execution.program().builtIn();
    }

    /// Handles `FMLA`: recalls the formula whose number was entered, also instead of the value of a
    /// variable. Without a number, it goes from a running formula to the next one, with `SHIFT` to the
    /// previous one; in the empty input line it recalls the last formula again.
    void formulaKey(final boolean shifted) {
        if (calculation() == CalculationMode.BASE_N) {
            // formulas cannot be used in the Base-n mode
            return;
        }
        if (this.writing) {
            if (!shifted) {
                enterLastFormula();
            }
        } else if (this.state == State.INPUT) {
            if (this.input.isEmpty()) {
                recall(this.formulaNumber == 0 ? 1 : this.formulaNumber);
            } else {
                recall(this.input.steps(), Place.LINE);
            }
        } else if (this.state == State.PROMPT && !this.entry.isEmpty() && !shifted) {
            recall(this.entry.steps(), Place.ENTRY);
        } else if (builtIn() && this.state != State.ERROR) {
            recallNeighbour(shifted ? -1 : 1);
        }
    }

    /// Enters the display of the formula recalled last, like keys typed at the cursor.
    private void enterLastFormula() {
        if (this.formulaNumber > 0) {
            FormulaLibrary.formula(this.formulaNumber).parts().getFirst().display().forEach(this::enter);
        }
    }

    /// Recalls the formula before or after the running one; the first and the last one are neighbours.
    private void recallNeighbour(final int step) {
        recall(Math.floorMod(this.formulaNumber - 1 + step, FormulaLibrary.SIZE) + 1);
    }

    /// Recalls the built-in formula with an entered number.
    private void recall(final List<Step> digits, final Place from) {
        final var number = formulaNumber(digits);
        if (number > 0) {
            recall(number);
        } else {
            fail(new CalculationException(ErrorType.SYNTAX, 0), from);
        }
    }

    /// Returns the number written by digits, or -1 if there are other steps or the number is too large.
    private static int formulaNumber(final List<Step> digits) {
        var number = 0;
        for (final var step : digits) {
            if (!(step instanceof final Token token && token.kind() == Token.Kind.DIGIT)) {
                return -1;
            }
            number = number * 10 + token.digit();
            if (number > FormulaLibrary.SIZE) {
                return -1;
            }
        }
        return number;
    }

    /// Recalls a built-in formula and starts it; the values entered for its variables before are cleared.
    private void recall(final int number) {
        final var formula = FormulaLibrary.formula(number);
        formula.parts().forEach(part -> this.processor.clearVariables(part.inputs()));
        this.formulaNumber = number;
        this.input.clear();
        start(new Execution(Program.of(formula)));
    }

    private void fail(final CalculationException e, final Place at) {
        this.error = e;
        this.place = at;
        this.state = State.ERROR;
        this.lower = null;
        this.label = "";
    }

    /// Shows the displayed result in engineering form; every further `ENG` shifts its decimal point by
    /// three places to the right.
    void engineering() {
        showWithExponent(this.engineeringExponent == null ? naturalExponent() : this.engineeringExponent - 3);
    }

    /// Shifts the decimal point of the displayed result by three places to the left with `←ENG`, starting
    /// from the engineering form.
    void engineeringLeft() {
        showWithExponent((this.engineeringExponent == null ? naturalExponent() : this.engineeringExponent) + 3);
    }

    private int naturalExponent() {
        return Formatter.engineeringExponent(this.processor.displayed());
    }

    /// Shows the displayed result with an exponent of ten, if it fits.
    private void showWithExponent(final int exponent) {
        if (this.state != State.RESULT) {
            return;
        }
        final var display = Formatter.engineering(this.processor.displayed(), exponent);
        if (display != null) {
            this.engineeringExponent = exponent;
            this.lower = display;
        }
    }

    /// Shows the displayed result in degrees, minutes and seconds.
    void sexagesimal() {
        if (this.state != State.RESULT) {
            return;
        }
        final var display = Formatter.sexagesimal(this.processor.displayed());
        if (display == null) {
            fail(new CalculationException(ErrorType.MATH, this.input.size()), Place.LINE);
        } else {
            this.lower = display;
        }
    }

    /// The name of a variable right-aligned in the two-character field of the lower display; further
    /// indices of a longer name do not fit.
    private static String field(final String name) {
        return name.length() < 2 ? " " + name : name.substring(0, 2);
    }

    /// Returns what the calculator keeps while switched off.
    Memory memory() {
        return this.processor.memory(this.writing ? this.memories.all(this.input.steps()) : this.memories.all());
    }

    /// Restores what the calculator kept while switched off.
    void restore(final Memory memory) {
        this.processor.restore(memory);
        this.memories.restore(memory.formulas());
    }
}
