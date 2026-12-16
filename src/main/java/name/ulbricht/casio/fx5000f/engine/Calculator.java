package name.ulbricht.casio.fx5000f.engine;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.random.RandomGenerator;

/// The calculator: takes key presses and keeps what the display shows. The [Program] of the input line
/// or of a formula is carried out by the [Processor]; user formulas are kept in the [FormulaMemories].
///
/// The input line on the upper display holds up to 79 steps. `EXE` carries out its calculations;
/// the result appears on the lower display. A calculation may consist of several parts separated by
/// `:`, `◢` or `⌟`. After a result, an operator key continues with the displayed value, the cursor
/// keys recall the calculation for correction, and `ENG`, `←ENG` and `←°'"` change the display of
/// the result.
///
/// A calculation with variables asks for their values first; the variable name and its current
/// value appear on the lower display. `FMLA` recalls the built-in formulas of the [FormulaLibrary],
/// which work the same way.
public final class Calculator {

    /// The maximum number of steps of the input line.
    public static final int MAX_STEPS = 79;

    /// From this number of steps on, the cursor is shown as a block.
    private static final int BLOCK_CURSOR_FROM = 72;

    /// Characters of the upper display.
    private static final int DISPLAY_WIDTH = 14;

    /// From this number of free formula steps on, the cursor is shown as a block in the WRT mode.
    private static final int FEW_STEPS = 6;

    /// The operation modes.
    private enum Operation {
        /// Calculations and execution of formulas (`MODE 1`).
        RUN,
        /// Writing user formulas (`MODE 2`).
        WRT,
        /// Deleting user formulas (`MODE 3`).
        PCL
    }

    /// A key that changes the meaning of the next key only; `SHIFT` may stand between the two.
    private enum Prefix {
        /// No such key.
        NONE,
        /// `xⁿ`: a digit is entered as exponent.
        SUPERSCRIPT,
        /// `hyp`: a trigonometric key enters a hyperbolic function.
        HYPERBOLIC,
        /// `SHIFT hyp`: a trigonometric key enters an inverse hyperbolic function.
        INVERSE_HYPERBOLIC
    }

    /// Where an error occurred.
    private enum Place {
        /// In the input line, or in a built-in formula.
        LINE,
        /// In the value entered for a variable.
        ENTRY,
        /// In a user formula.
        FORMULA
    }

    /// What the calculator is doing.
    private enum State {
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

    private final Processor processor;
    private final FormulaMemories memories = new FormulaMemories();

    private final List<Step> input = new ArrayList<>();
    private final List<Step> entry = new ArrayList<>();
    private int cursor;
    private boolean insert;
    private State state = State.INPUT;

    private boolean shift;
    private boolean alpha;
    private boolean alphaLock;
    private KeyTokens.AlphaMode alphaMode = KeyTokens.AlphaMode.CAPITAL;
    private Prefix prefix = Prefix.NONE;
    private boolean mode;
    private boolean unit;

    private Operation operation = Operation.RUN;
    /// Whether the input line is the formula of the selected memory, being written in the WRT mode.
    private boolean writing;
    private boolean switchedOn = true;
    private boolean powered = true;

    private NumberDisplay lower = NumberDisplay.ZERO;
    private String label = "";
    private Integer engineeringExponent;
    private CalculationException error;
    private Place place = Place.LINE;

    /// The program being carried out or carried out last; `null` if there is none.
    private Program program;
    /// The memory of the user formula the program is, or -1. The text of a user formula is shown with its
    /// results, and an error shows its name.
    private int programMemory = -1;
    private List<Step> shown = List.of();
    private boolean look;
    private int offset;
    private int formulaNumber;

    /// Creates a calculator with cleared memories, in degrees and the normal display format.
    ///
    /// @param random the source of the numbers of `Ran#`
    public Calculator(final RandomGenerator random) {
        this.processor = new Processor(random);
    }

    /// Sets the power switch on the left side of the case. Switching off keeps the memory (settings,
    /// constant and answer memory, variables, user formulas) but loses the input line and a running
    /// formula; switching on starts with a cleared display.
    ///
    /// @param on `true` for ON
    public void switchPower(final boolean on) {
        this.switchedOn = on;
        if (on) {
            powerOn();
        } else {
            powerOff();
        }
    }

    /// Switches off as the original does about six minutes after the last key press. The power switch
    /// stays ON; `AC` switches on again.
    public void autoPowerOff() {
        if (this.switchedOn) {
            powerOff();
        }
    }

    /// Tells whether the power switch is ON.
    ///
    /// @return `true` if the switch is ON
    public boolean switchedOn() {
        return this.switchedOn;
    }

    /// Tells whether the calculator is on: the switch is ON and it has not switched itself off.
    ///
    /// @return `true` if the display and the keys work
    public boolean powered() {
        return this.powered;
    }

    private void powerOff() {
        if (this.writing) {
            this.memories.store(this.input);
            this.writing = false;
        }
        this.operation = Operation.RUN;
        clear();
        this.alphaLock = false;
        this.powered = false;
    }

    private void powerOn() {
        this.operation = Operation.RUN;
        clear();
        this.powered = true;
    }

    /// Handles a key press. While the calculator is off, only `AC` works, and only after it has switched
    /// itself off.
    ///
    /// @param key the pressed key
    public void press(final Key key) {
        if (!this.powered) {
            if (key == Key.AC && this.switchedOn) {
                powerOn();
            }
            return;
        }
        if (key == Key.AC && !this.shift) {
            allClear();
            return;
        }
        if (key == Key.SHIFT) {
            this.shift = !this.shift;
            return;
        }
        final var shifted = this.shift;
        this.shift = false;
        final var before = this.prefix;
        this.prefix = Prefix.NONE;
        if (key == Key.ALPHA) {
            if (shifted) {
                this.alphaLock = !this.alphaLock;
                this.alpha = false;
            } else if (this.alphaLock) {
                this.alphaLock = false;
            } else {
                this.alpha = !this.alpha;
            }
            this.alphaMode = KeyTokens.AlphaMode.CAPITAL;
            return;
        }
        if (this.mode || this.unit) {
            modeKey(key);
            return;
        }
        // while the letters are locked, SHIFT still gives a key its shifted function, such as `=`
        if ((this.alpha || this.alphaLock && !shifted) && alphaKey(key)) {
            return;
        }
        if (this.state == State.LIST) {
            listKey(key, shifted);
            return;
        }
        if (key == Key.FMLA) {
            formulaKey(shifted);
            return;
        }
        switch (this.state) {
            case ERROR -> {
                if (key == Key.LEFT || key == Key.RIGHT) {
                    correct();
                } else if (key == Key.MODE) {
                    this.mode = !shifted;
                }
            }
            case PAUSED -> {
                switch (key) {
                    case EXE -> resume();
                    case MODE -> this.mode = !shifted;
                    case LEFT -> shiftFormula(-1);
                    case RIGHT -> shiftFormula(1);
                    default -> {
                        // no function while an intermediate result is shown
                    }
                }
            }
            default -> key(key, shifted, before);
        }
    }

    /// Handles a key after `ALPHA`: a modifier such as `SML` or `GREEK`, or a key that enters a
    /// character.
    ///
    /// @return `true` if the key was used, `false` if it has its normal function
    private boolean alphaKey(final Key key) {
        if (this.alphaMode == KeyTokens.AlphaMode.CAPITAL) {
            final var modifier = KeyTokens.alphaModifier(key);
            if (modifier != null) {
                this.alphaMode = modifier;
                return true;
            }
        }
        final var step = KeyTokens.alpha(key, this.alphaMode);
        this.alphaMode = KeyTokens.AlphaMode.CAPITAL;
        this.alpha = false;
        if (step == null) {
            return false;
        }
        if (this.state == State.INPUT || this.state == State.PROMPT || this.state == State.RESULT) {
            enter(step);
        }
        return true;
    }

    /// Handles a key while a user formula memory is selected in the WRT or PCL mode.
    private void listKey(final Key key, final boolean shifted) {
        switch (key) {
            case MODE -> this.mode = !shifted;
            case LEFT -> this.memories.select(this.memories.selection() - 1);
            case RIGHT -> this.memories.select(this.memories.selection() + 1);
            case EXE -> {
                if (this.operation == Operation.WRT) {
                    write(0);
                }
            }
            case DEL -> {
                if (shifted && this.operation == Operation.PCL) {
                    this.memories.deleteAll();
                }
            }
            default -> {
                // no function while selecting
            }
        }
    }

    /// Shows the formula of the selected memory for writing.
    private void write(final int position) {
        this.writing = true;
        this.input.clear();
        this.input.addAll(this.memories.selected().steps());
        this.cursor = position;
        this.insert = false;
        this.state = State.INPUT;
    }

    /// Handles `AC`: in the PCL mode it deletes the selected user formula; in the RUN mode it clears
    /// the display.
    private void allClear() {
        this.shift = false;
        this.alpha = false;
        this.alphaLock = false;
        this.alphaMode = KeyTokens.AlphaMode.CAPITAL;
        this.prefix = Prefix.NONE;
        this.mode = false;
        this.unit = false;
        if (this.operation == Operation.RUN) {
            clear();
        } else if (this.operation == Operation.PCL && this.state == State.LIST) {
            this.memories.delete();
        }
    }

    /// Changes the operation mode; a user formula being written is stored.
    private void operation(final Operation next) {
        if (this.writing) {
            this.memories.store(this.input);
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
    private void calculation(final CalculationMode next) {
        if (this.operation == Operation.RUN) {
            this.processor.mode(next);
            clear();
        } else if (this.operation == Operation.WRT && !this.writing) {
            this.memories.mode(next);
        }
    }

    /// The calculation mode: in the WRT mode the one of the selected user formula memory.
    private CalculationMode calculation() {
        return this.operation == Operation.WRT ? this.memories.mode() : this.processor.mode();
    }

    /// Handles a key in the input, prompt or result state.
    ///
    /// @param before the prefix pressed before the key
    private void key(final Key key, final boolean shifted, final Prefix before) {
        final var calculation = calculation();
        if (calculation == CalculationMode.BASE_N && KeyTokens.changedInBaseN(key, shifted)) {
            final var token = KeyTokens.baseN(key, shifted);
            if (token != null) {
                enter(token);
            }
            return;
        }
        if ((calculation == CalculationMode.SD || calculation == CalculationMode.LR) && statisticsKey(key, shifted)) {
            return;
        }
        final var digit = key.digit();
        if (digit >= 0) {
            if (before == Prefix.SUPERSCRIPT) {
                enter(Token.superscript(digit));
            } else if (shifted) {
                if (digit == 0) {
                    enter(Token.RND);
                }
            } else {
                enter(Token.digit(digit));
            }
            return;
        }
        final var hyperbolic = before == Prefix.HYPERBOLIC || before == Prefix.INVERSE_HYPERBOLIC;
        switch (key) {
            case MODE -> {
                this.mode = !shifted;
                this.unit = shifted;
            }
            case HYP -> {
                if (!hyperbolic) {
                    this.prefix = shifted ? Prefix.INVERSE_HYPERBOLIC : Prefix.HYPERBOLIC;
                }
            }
            case POWER -> {
                if (shifted) {
                    enter(Token.POWER);
                } else {
                    this.prefix = Prefix.SUPERSCRIPT;
                }
            }
            case LEFT -> {
                if (shifted) {
                    this.look = this.state == State.PROMPT && !this.look;
                } else {
                    cursorLeft();
                }
            }
            case RIGHT -> {
                if (shifted) {
                    this.insert = this.state != State.RESULT && !this.insert;
                } else {
                    cursorRight();
                }
            }
            case DEL -> {
                if (shifted) {
                    enter(Token.MCL);
                } else {
                    delete();
                }
            }
            case EXE -> {
                if (shifted) {
                    enter(Token.ANS);
                } else {
                    execute();
                }
            }
            case ENG -> engineering(shifted);
            case DMS -> {
                if (shifted) {
                    sexagesimal();
                } else {
                    enter(Token.DMS);
                }
            }
            case SIN, COS, TAN ->
                enter(KeyTokens.trigonometric(key, shifted || before == Prefix.INVERSE_HYPERBOLIC, hyperbolic));
            default -> {
                final var token = KeyTokens.comp(key, shifted);
                if (token != null) {
                    enter(token);
                }
            }
        }
    }

    /// Handles the keys with a special meaning in the SD and LR modes: data input and the statistical
    /// values.
    ///
    /// @return `true` if the key was handled
    private boolean statisticsKey(final Key key, final boolean shifted) {
        if (shifted) {
            final var token = KeyTokens.statistics(key);
            if (token != null) {
                enter(token);
            }
            return token != null || key == Key.SQUARE;
        }
        if (key == Key.ROOT || key == Key.POWER) {
            datum(key == Key.POWER);
            return true;
        }
        return false;
    }

    /// Enters the datum of the input line into the statistics with `DT`, or deletes it with `Cl`.
    /// Variables are read with their current values. Without input, `DT` enters the last datum again and
    /// `Cl` deletes it. In the WRT mode they become steps of the formula.
    private void datum(final boolean delete) {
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
        this.program = null;
        try {
            this.lower = repeated ? this.processor.repeatDatum(delete)
                    : this.processor.datum(this.input, 0, this.input.size(), delete);
        } catch (final CalculationException e) {
            fail(e, Place.LINE);
            return;
        }
        this.engineeringExponent = null;
        this.input.clear();
        this.cursor = 0;
        this.insert = false;
        this.label = "";
        this.state = State.RESULT;
    }

    /// Handles the key after `MODE` or `SHIFT MODE`.
    private void modeKey(final Key key) {
        final var angles = this.unit;
        this.mode = false;
        this.unit = false;
        if (!angles) {
            switch (key) {
                case DIGIT_1 -> {
                    operation(Operation.RUN);
                    return;
                }
                case DIGIT_2 -> {
                    operation(Operation.WRT);
                    return;
                }
                case DIGIT_3 -> {
                    operation(Operation.PCL);
                    return;
                }
                case PLUS, MINUS, TIMES, DIVIDE -> {
                    calculation(switch (key) {
                        case MINUS -> CalculationMode.BASE_N;
                        case TIMES -> CalculationMode.SD;
                        case DIVIDE -> CalculationMode.LR;
                        default -> CalculationMode.COMP;
                    });
                    return;
                }
                default -> {
                    // settings below
                }
            }
        }
        if (this.state == State.PAUSED || this.state == State.ERROR || this.state == State.LIST
                || calculation() == CalculationMode.BASE_N) {
            // angle units and display formats cannot be specified in the Base-n mode
            return;
        }
        if (angles) {
            switch (key) {
                case DIGIT_4 -> enter(Token.UNIT_DEGREES);
                case DIGIT_5 -> enter(Token.UNIT_RADIANS);
                case DIGIT_6 -> enter(Token.UNIT_GRADS);
                default -> {
                    // no unit
                }
            }
            return;
        }
        switch (key) {
            case DIGIT_4 -> enter(Token.DEG);
            case DIGIT_5 -> enter(Token.RAD);
            case DIGIT_6 -> enter(Token.GRA);
            case DIGIT_7 -> enter(Token.FIX);
            case DIGIT_8 -> enter(Token.SCI);
            case DIGIT_9 -> enter(Token.NORM);
            default -> {
                // no mode
            }
        }
    }

    /// The line the cursor works on: the value entered for a variable, or the input line.
    private List<Step> line() {
        return this.state == State.PROMPT ? this.entry : this.input;
    }

    /// Puts a step into the line at the cursor. After a result, an operator continues with the
    /// displayed value; any other step starts a new input.
    private void enter(final Step step) {
        if (this.state == State.RESULT) {
            this.input.clear();
            if (continues(step)) {
                this.input.add(this.processor.literal());
            }
            this.cursor = this.input.size();
            this.insert = false;
            this.state = State.INPUT;
            this.program = null;
        }
        this.engineeringExponent = null;
        this.look = false;
        final var line = line();
        if (this.insert || this.cursor == line.size()) {
            if (this.writing ? freeSteps() <= 0 : line.size() >= MAX_STEPS) {
                return;
            }
            line.add(this.cursor, step);
        } else {
            line.set(this.cursor, step);
        }
        this.cursor++;
    }

    private static boolean continues(final Step step) {
        return step instanceof final Token token && switch (token.kind()) {
            case BINARY, POSTFIX, SUPERSCRIPT, STORE -> true;
            case BASE_N -> token == Token.AND || token == Token.OR || token == Token.XOR;
            default -> false;
        };
    }

    private void cursorLeft() {
        switch (this.state) {
            case RESULT -> {
                if (builtIn()) {
                    shiftFormula(-1);
                } else {
                    edit(this.input.size());
                }
            }
            case PROMPT -> {
                if (showsEntry()) {
                    this.insert = false;
                    this.cursor = Math.max(0, this.cursor - 1);
                } else {
                    shiftFormula(-1);
                }
            }
            case INPUT -> {
                this.insert = false;
                this.cursor = Math.max(0, this.cursor - 1);
            }
            default -> {
                // no cursor
            }
        }
    }

    private void cursorRight() {
        switch (this.state) {
            case RESULT -> {
                if (builtIn()) {
                    shiftFormula(1);
                } else {
                    edit(0);
                }
            }
            case PROMPT -> {
                if (showsEntry()) {
                    this.insert = false;
                    this.cursor = Math.min(this.entry.size(), this.cursor + 1);
                } else {
                    shiftFormula(1);
                }
            }
            case INPUT -> {
                this.insert = false;
                this.cursor = Math.min(this.input.size(), this.cursor + 1);
            }
            default -> {
                // no cursor
            }
        }
    }

    /// Shifts the formula on the upper display by one character; the last character may move up to
    /// the second last position.
    private void shiftFormula(final int direction) {
        final var length = text(this.shown, this.shown.size()).length();
        this.offset = Math.max(0, Math.min(this.offset + direction, length - (DISPLAY_WIDTH - 1)));
    }

    /// Shows the last input line again for editing.
    private void edit(final int position) {
        this.state = State.INPUT;
        this.error = null;
        if (this.lower == null) {
            this.lower = NumberDisplay.ZERO;
        }
        this.insert = false;
        this.cursor = position;
        this.engineeringExponent = null;
    }

    /// Goes to the position of an error, if it can be corrected.
    private void correct() {
        final var position = this.error.position();
        if (this.place == Place.ENTRY) {
            prompt(position);
            this.error = null;
        } else if (this.place == Place.FORMULA) {
            final var memory = this.programMemory;
            operation(Operation.WRT);
            this.memories.select(memory);
            write(position);
        } else if (!builtIn()) {
            edit(Math.min(position, this.input.size()));
        }
    }

    private void delete() {
        if (this.state != State.INPUT && this.state != State.PROMPT) {
            return;
        }
        this.look = false;
        final var line = line();
        if (this.cursor < line.size()) {
            line.remove(this.cursor);
        } else if (this.cursor > 0) {
            line.remove(--this.cursor);
        }
    }

    private void clear() {
        this.input.clear();
        this.entry.clear();
        this.cursor = 0;
        this.insert = false;
        this.state = State.INPUT;
        this.shift = false;
        this.alpha = false;
        this.prefix = Prefix.NONE;
        this.mode = false;
        this.unit = false;
        this.alphaMode = KeyTokens.AlphaMode.CAPITAL;
        this.error = null;
        this.engineeringExponent = null;
        this.processor.clearDisplayed();
        this.lower = NumberDisplay.ZERO;
        this.label = "";
        this.program = null;
        this.look = false;
    }

    private void execute() {
        switch (this.state) {
            case PROMPT -> accept();
            case RESULT -> {
                if (this.program != null) {
                    start(this.program.restarted(), this.programMemory);
                }
            }
            default -> {
                if (this.writing) {
                    return;
                }
                if (!this.input.isEmpty() && this.input.getFirst() == Token.PROG) {
                    this.insert = false;
                    executeMemory();
                } else if (!this.input.isEmpty()) {
                    this.insert = false;
                    start(Program.of(List.copyOf(this.input)), -1);
                }
            }
        }
    }

    /// Carries out the user formula of the input line `Prog n` in its calculation mode, which stays
    /// selected.
    private void executeMemory() {
        final var index = this.input.size() == 2 ? FormulaMemories.index(this.input.get(1).text()) : -1;
        if (index < 0) {
            fail(new CalculationException(ErrorType.SYNTAX, 1), Place.LINE);
            return;
        }
        final var formula = this.memories.get(index);
        if (!formula.isFree()) {
            if (formula.mode() != this.processor.mode()) {
                this.processor.mode(formula.mode());
            }
            start(Program.of(formula.steps()), index);
        }
    }

    /// Starts a program.
    ///
    /// @param memory the memory if the program is a user formula, else -1
    private void start(final Program next, final int memory) {
        this.program = next;
        this.programMemory = memory;
        this.offset = 0;
        this.label = "";
        resume();
    }

    /// Carries out the program up to the next prompt, pause or its end.
    private void resume() {
        final Program.Stop stop;
        try {
            stop = this.program.run(this.processor);
        } catch (final CalculationException e) {
            fail(e, this.programMemory >= 0 ? Place.FORMULA : Place.LINE);
            return;
        } finally {
            if (this.shown != this.program.display()) {
                this.shown = this.program.display();
                this.offset = 0;
            }
        }
        this.engineeringExponent = null;
        if (stop == Program.Stop.PROMPT) {
            this.entry.clear();
            prompt(0);
            return;
        }
        final var outcome = this.program.outcome();
        this.lower = outcome.number();
        this.label = outcome.variable() == null ? "" : field(outcome.variable()) + "=";
        this.state = stop == Program.Stop.PAUSE ? State.PAUSED : State.RESULT;
    }

    /// Asks for the value of a variable.
    ///
    /// @param position the position of the cursor in the entry
    private void prompt(final int position) {
        final var name = this.program.variable();
        this.state = State.PROMPT;
        this.label = field(name) + "?";
        this.lower = this.processor.variable(name);
        this.cursor = position;
        this.insert = false;
        this.look = false;
    }

    /// Takes the entered value for the prompted variable; without an entry the variable keeps its
    /// value.
    private void accept() {
        if (!this.entry.isEmpty()) {
            try {
                this.processor.variable(this.program.variable(), this.entry);
            } catch (final CalculationException e) {
                fail(e, Place.ENTRY);
                return;
            }
        }
        this.program.answered();
        resume();
    }

    /// Tells whether the program is a built-in formula.
    private boolean builtIn() {
        return this.program != null && this.program.builtIn();
    }

    /// The number of steps still free in the user formula memory.
    private int freeSteps() {
        return this.writing ? this.memories.freeSteps(this.input.size()) : this.memories.freeSteps();
    }

    /// Handles `FMLA`: recalls the formula whose number was entered, also instead of the value of a
    /// variable. Without a number, it goes from a running formula to the next one, with `SHIFT` to the
    /// previous one; in the empty input line it recalls the last formula again.
    private void formulaKey(final boolean shifted) {
        if (calculation() == CalculationMode.BASE_N) {
            // formulas cannot be used in the Base-n mode
            return;
        }
        if (this.writing) {
            // in the WRT mode, FMLA enters the formula recalled before, like keys typed at the cursor
            if (this.formulaNumber > 0 && !shifted) {
                FormulaLibrary.formula(this.formulaNumber).parts().getFirst().display().forEach(this::enter);
            }
            return;
        }
        if (this.state == State.PROMPT && !this.entry.isEmpty() && !shifted) {
            recall(this.entry, Place.ENTRY);
            return;
        }
        final var running = builtIn() && this.state != State.INPUT && this.state != State.ERROR;
        if (running || (this.state == State.INPUT && this.input.isEmpty() && this.formulaNumber > 0)) {
            final var step = running ? (shifted ? -1 : 1) : 0;
            recall(Math.floorMod(this.formulaNumber - 1 + step, FormulaLibrary.SIZE) + 1);
            return;
        }
        if (this.state == State.INPUT) {
            recall(this.input.isEmpty() ? List.of(Token.DIGIT_1) : this.input, Place.LINE);
        }
    }

    /// Recalls the built-in formula with an entered number.
    private void recall(final List<Step> digits, final Place from) {
        var number = 0;
        for (final var step : digits) {
            if (!(step instanceof final Token token && token.kind() == Token.Kind.DIGIT)
                    || number > FormulaLibrary.SIZE) {
                number = -1;
                break;
            }
            number = number * 10 + token.digit();
        }
        if (number >= 1 && number <= FormulaLibrary.SIZE) {
            recall(number);
        } else {
            fail(new CalculationException(ErrorType.SYNTAX, 0), from);
        }
    }

    /// Recalls a built-in formula and starts it; the values entered for its variables before are cleared.
    private void recall(final int number) {
        final var formula = FormulaLibrary.formula(number);
        formula.parts().forEach(part -> this.processor.clearVariables(part.inputs()));
        this.formulaNumber = number;
        this.input.clear();
        this.cursor = 0;
        start(Program.of(formula), -1);
    }

    private void fail(final CalculationException e, final Place at) {
        this.error = e;
        this.place = at;
        this.state = State.ERROR;
        this.lower = null;
        this.label = "";
    }

    /// Shifts the decimal point of the displayed result by three places: to the right with `ENG`, to
    /// the left with `←ENG`. The first press shows the engineering form.
    private void engineering(final boolean left) {
        if (this.state != State.RESULT) {
            return;
        }
        final var exponent = this.engineeringExponent == null
                ? Formatter.engineeringExponent(this.processor.displayed()) + (left ? 3 : 0)
                : this.engineeringExponent + (left ? 3 : -3);
        final var display = Formatter.engineering(this.processor.displayed(), exponent);
        if (display != null) {
            this.engineeringExponent = exponent;
            this.lower = display;
        }
    }

    /// Shows the displayed result in degrees, minutes and seconds.
    private void sexagesimal() {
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

    /// Tells whether the upper display shows the value being entered rather than the formula.
    private boolean showsEntry() {
        return !this.entry.isEmpty() && !this.look;
    }

    /// Tells whether the upper display shows the formula being carried out.
    private boolean showsFormula() {
        return switch (this.state) {
            case PROMPT -> !showsEntry();
            case RESULT, PAUSED -> this.program != null && (builtIn() || this.programMemory >= 0
                    || this.program.message() || !this.label.isEmpty());
            default -> false;
        };
    }

    /// Returns the text of the upper display: the input line, the formula being carried out, the
    /// value being entered for a variable, or an error message.
    ///
    /// @return the text; empty while a result of a manual calculation is shown
    public String upper() {
        if (!this.powered) {
            return "";
        }
        if (showsFormula()) {
            return text(this.shown, this.shown.size());
        }
        return switch (this.state) {
            case INPUT -> text(this.input, this.input.size());
            case LIST -> this.memories.list();
            case PROMPT -> text(this.entry, this.entry.size());
            case ERROR -> errorMessage();
            default -> "";
        };
    }

    /// The error message; after the name of the memory if the error is in a user formula.
    private String errorMessage() {
        final var message = this.error.type().message();
        if (this.place != Place.FORMULA) {
            return message;
        }
        final var name = FormulaMemories.name(this.programMemory);
        return name + " ".repeat(DISPLAY_WIDTH - name.length() - message.length()) + message;
    }

    /// Returns the index of the first character of [#upper()] that is visible when no cursor is
    /// shown: a formula may have been shifted with the cursor keys.
    ///
    /// @return the index of the first visible character
    public int upperOffset() {
        return showsFormula() ? this.offset : 0;
    }

    /// Returns the position of the cursor in the text of the upper display.
    ///
    /// @return the index of the character the cursor is under, or -1 if no cursor is shown
    public int cursor() {
        if (!this.powered) {
            return -1;
        }
        return switch (this.state) {
            case INPUT -> text(this.input, this.cursor).length();
            case LIST -> 2 + this.memories.selection();
            case PROMPT -> showsFormula() ? -1 : text(this.entry, this.cursor).length();
            default -> -1;
        };
    }

    /// Tells whether the cursor is shown as a frame: in insert mode, and on the selected memory in
    /// the WRT and PCL modes.
    ///
    /// @return `true` if the cursor is a frame
    public boolean insertMode() {
        return (this.insert || this.state == State.LIST) && cursor() >= 0;
    }

    /// Tells whether the cursor is shown as a block because the input line is nearly full.
    ///
    /// @return `true` from the 73rd step on, and when 6 or fewer steps of the user formula memory
    ///         are free
    public boolean blockCursor() {
        return this.writing ? freeSteps() <= FEW_STEPS : line().size() >= BLOCK_CURSOR_FROM;
    }

    /// Returns the number on the lower display.
    ///
    /// @return the number, or `null` if the lower display is empty
    public NumberDisplay lower() {
        if (!this.powered) {
            return null;
        }
        if (this.state == State.LIST) {
            return new NumberDisplay(String.valueOf(freeSteps()), "");
        }
        if (this.writing) {
            return new NumberDisplay(String.valueOf(this.cursor), "");
        }
        if (this.state == State.ERROR && this.place == Place.FORMULA) {
            // the step number the WRT mode shows at the error
            return new NumberDisplay(String.valueOf(this.error.position()), "");
        }
        return this.state == State.INPUT && !this.input.isEmpty() ? null : this.lower;
    }

    /// Returns the text of the small field at the left of the lower display: the name of a variable
    /// followed by `?` while its value is asked for, or by `=` with its value.
    ///
    /// @return three characters, or the empty string
    public String label() {
        if (!this.powered) {
            return "";
        }
        if (this.state == State.LIST || this.writing
                || this.state == State.ERROR && this.place == Place.FORMULA) {
            return " S=";
        }
        return switch (this.state) {
            case PROMPT, RESULT, PAUSED -> this.label;
            default -> "";
        };
    }

    /// Returns the indicators that are lit.
    ///
    /// @return the indicators
    public Set<Indicator> indicators() {
        final var indicators = EnumSet.noneOf(Indicator.class);
        if (!this.powered) {
            return indicators;
        }
        if (this.shift) {
            indicators.add(Indicator.SHIFT);
        }
        if (this.mode || this.unit) {
            indicators.add(Indicator.MODE);
        }
        switch (calculation()) {
            case BASE_N -> indicators.add(switch (this.processor.radix()) {
                case BINARY -> Indicator.BINARY;
                case OCTAL -> Indicator.OCTAL;
                case DECIMAL -> Indicator.DECIMAL;
                case HEXADECIMAL -> Indicator.HEXADECIMAL;
            });
            case SD -> indicators.add(Indicator.SD);
            case LR -> indicators.add(Indicator.LR);
            default -> {
                // no indicator in the COMP mode
            }
        }
        if (this.alpha || this.alphaLock) {
            indicators.add(Indicator.ALPHA);
        }
        switch (this.operation) {
            case WRT -> indicators.add(Indicator.WRT);
            case PCL -> indicators.add(Indicator.PCL);
            default -> {
                // no indicator in the RUN mode
            }
        }
        switch (this.prefix) {
            case SUPERSCRIPT -> indicators.add(Indicator.POWER);
            case HYPERBOLIC, INVERSE_HYPERBOLIC -> indicators.add(Indicator.HYP);
            default -> {
                // no indicator
            }
        }
        if (this.state == State.PAUSED) {
            indicators.add(Indicator.DISP);
        }
        switch (this.processor.format().mode()) {
            case FIX -> indicators.add(Indicator.FIX);
            case SCI -> indicators.add(Indicator.SCI);
            default -> {
                // no indicator
            }
        }
        if (calculation() != CalculationMode.BASE_N) {
            indicators.add(switch (this.processor.angleUnit()) {
                case DEGREES -> Indicator.DEGREES;
                case RADIANS -> Indicator.RADIANS;
                case GRADS -> Indicator.GRADS;
            });
        }
        return indicators;
    }

    /// Returns the type of the error shown.
    ///
    /// @return the error type, or `null` if no error is shown
    public ErrorType error() {
        return this.state == State.ERROR ? this.error.type() : null;
    }

    /// Returns what the calculator keeps while switched off.
    ///
    /// @return the settings and memories
    public Memory memory() {
        return this.processor.memory(this.writing ? this.memories.all(this.input) : this.memories.all());
    }

    /// Restores what the calculator kept while switched off.
    ///
    /// @param memory the settings and memories
    public void restore(final Memory memory) {
        this.processor.restore(memory);
        this.memories.restore(memory.formulas());
    }

    private static String text(final List<Step> steps, final int count) {
        final var text = new StringBuilder();
        for (var i = 0; i < count; i++) {
            text.append(steps.get(i).text());
        }
        return text.toString();
    }
}
