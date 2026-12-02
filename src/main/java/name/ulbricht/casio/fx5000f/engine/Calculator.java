package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.random.RandomGenerator;

import name.ulbricht.casio.fx5000f.math.Precision;

/// The calculator in the RUN and COMP modes: takes key presses and keeps what the display shows.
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

    private static final int MEMORIES = Memory.CONSTANTS;

    /// What the calculator is doing.
    private enum State {
        /// Editing the input line.
        INPUT,
        /// Asking for the value of a variable.
        PROMPT,
        /// Showing a result.
        RESULT,
        /// Showing an intermediate result, waiting for `EXE`.
        PAUSED,
        /// Showing an error message.
        ERROR
    }

    private final RandomGenerator random;

    private final List<Step> input = new ArrayList<>();
    private final List<Step> entry = new ArrayList<>();
    private int cursor;
    private boolean insert;
    private State state = State.INPUT;

    private boolean shift;
    private boolean alpha;
    private boolean hyp;
    private boolean superscript;
    private boolean mode;
    private boolean unit;
    private boolean constant;

    private final BigDecimal[] constants = new BigDecimal[MEMORIES];
    private final Map<String, BigDecimal> variables = new HashMap<>();
    private BigDecimal answer = BigDecimal.ZERO;
    private BigDecimal displayed = BigDecimal.ZERO;
    private NumberDisplay lower = NumberDisplay.ZERO;
    private String label = "";
    private Integer engineeringExponent;
    private CalculationException error;
    private boolean entryError;

    /// The program being carried out: the parts of a built-in formula, or the input line.
    private List<BuiltInFormula.Part> parts;
    private boolean builtIn;
    private boolean cyclic;
    private int part;
    private int statement;
    private boolean prepared;
    private final List<String> pending = new ArrayList<>();
    private final Set<String> known = new HashSet<>();
    private List<Step> shown = List.of();
    private boolean look;
    private int offset;
    private int formulaNumber;

    private AngleUnit angleUnit = AngleUnit.DEGREES;
    private DisplayFormat format = DisplayFormat.NORM;

    private final Evaluator.Context context = new Evaluator.Context() {
        @Override
        public BigDecimal answer() {
            return Calculator.this.answer;
        }

        @Override
        public BigDecimal constant(final int index) {
            return Calculator.this.constants[index];
        }

        @Override
        public AngleUnit angleUnit() {
            return Calculator.this.angleUnit;
        }

        @Override
        public BigDecimal random() {
            return BigDecimal.valueOf(Calculator.this.random.nextInt(1000), 3);
        }

        @Override
        public BigDecimal variable(final String name) {
            return Calculator.this.variable(name);
        }
    };

    /// Creates a calculator with cleared memories, in degrees and the normal display format.
    ///
    /// @param random the source of the numbers of `Ran#`
    public Calculator(final RandomGenerator random) {
        this.random = random;
        Arrays.fill(this.constants, BigDecimal.ZERO);
    }

    /// Handles a key press.
    ///
    /// @param key the pressed key
    public void press(final Key key) {
        if (key == Key.AC && !this.shift) {
            clear();
            return;
        }
        if (key == Key.SHIFT) {
            this.shift = !this.shift;
            return;
        }
        if (key == Key.ALPHA) {
            this.alpha = !this.alpha;
            return;
        }
        final var shifted = this.shift;
        this.shift = false;
        if (this.alpha) {
            this.alpha = false;
            // only the scientific constants are available yet
            this.constant = key == Key.LN;
            return;
        }
        if (this.mode || this.unit) {
            modeKey(key);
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
                }
            }
            case PAUSED -> {
                if (key == Key.EXE) {
                    resume();
                }
            }
            default -> key(key, shifted);
        }
    }

    /// Handles a key in the input, prompt or result state.
    private void key(final Key key, final boolean shifted) {
        if (this.constant) {
            this.constant = false;
            final var token = constant(key);
            if (token != null) {
                enter(token);
            }
            return;
        }
        final var digit = key.digit();
        if (digit >= 0) {
            if (this.superscript) {
                this.superscript = false;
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
        this.superscript = false;
        final var wasHyp = this.hyp;
        this.hyp = false;
        switch (key) {
            case MODE -> {
                this.mode = !shifted;
                this.unit = shifted;
            }
            case HYP -> this.hyp = !wasHyp;
            case POWER -> {
                if (shifted) {
                    enter(Token.POWER);
                } else {
                    this.superscript = true;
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
            case SIN, COS, TAN -> enter(trigonometric(key, shifted, wasHyp));
            default -> {
                final var token = token(key, shifted);
                if (token != null) {
                    enter(token);
                }
            }
        }
    }

    /// Returns the token of a key without special handling, or `null` if the key has no function in
    /// the COMP mode.
    private static Token token(final Key key, final boolean shifted) {
        return switch (key) {
            case POINT -> shifted ? Token.RANDOM : Token.POINT;
            case EXP -> shifted ? Token.PI : Token.EXP;
            case PLUS -> shifted ? null : Token.PLUS;
            case MINUS -> shifted ? null : Token.MINUS;
            case TIMES -> shifted ? null : Token.TIMES;
            case DIVIDE -> shifted ? null : Token.DIVIDE;
            case SQRT -> shifted ? null : Token.SQRT;
            case SQUARE -> shifted ? Token.ABS : Token.SQUARE;
            case LOG -> shifted ? Token.TEN_POWER : Token.LOG;
            case LN -> shifted ? Token.E_POWER : Token.LN;
            case RECIPROCAL -> shifted ? Token.FACTORIAL : Token.RECIPROCAL;
            case NEGATE -> shifted ? null : Token.NEGATE;
            case STORE -> shifted ? Token.CONTINUE : Token.STORE;
            case OPEN -> shifted ? null : Token.OPEN;
            case CLOSE -> shifted ? null : Token.CLOSE;
            case ROOT -> shifted ? Token.CBRT : Token.ROOT;
            case COLON -> shifted ? Token.DISPLAY : Token.COLON;
            case PROG -> shifted ? Token.CONSTANT_MEMORY : null;
            default -> null;
        };
    }

    /// Returns the scientific constant of a key after `ALPHA CONST`, or `null`.
    private static Token constant(final Key key) {
        return switch (key) {
            case DIGIT_1 -> Token.LIGHT_SPEED;
            case DIGIT_2 -> Token.PLANCK;
            case DIGIT_3 -> Token.GRAVITATION;
            case DIGIT_4 -> Token.ELEMENTARY_CHARGE;
            case DIGIT_5 -> Token.ELECTRON_MASS;
            case DIGIT_6 -> Token.ATOMIC_MASS;
            case DIGIT_7 -> Token.AVOGADRO;
            case DIGIT_8 -> Token.BOLTZMANN;
            case DIGIT_9 -> Token.MOLAR_VOLUME;
            case PLUS -> Token.FREE_FALL;
            case MINUS -> Token.GAS_CONSTANT;
            case TIMES -> Token.PERMITTIVITY;
            case DIVIDE -> Token.PERMEABILITY;
            default -> null;
        };
    }

    private static Token trigonometric(final Key key, final boolean shifted, final boolean hyperbolic) {
        final Token[] tokens;
        if (hyperbolic) {
            tokens = shifted ? new Token[] {Token.ASINH, Token.ACOSH, Token.ATANH}
                    : new Token[] {Token.SINH, Token.COSH, Token.TANH};
        } else {
            tokens = shifted ? new Token[] {Token.ASIN, Token.ACOS, Token.ATAN}
                    : new Token[] {Token.SIN, Token.COS, Token.TAN};
        }
        return tokens[key.ordinal() - Key.SIN.ordinal()];
    }

    /// Handles the key after `MODE` or `SHIFT MODE`.
    private void modeKey(final Key key) {
        final var angles = this.unit;
        this.mode = false;
        this.unit = false;
        if (this.state == State.PAUSED || this.state == State.ERROR) {
            if (!angles && (key == Key.DIGIT_1 || key == Key.PLUS)) {
                clear();
            }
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
            case DIGIT_1, PLUS -> clear();
            case DIGIT_4 -> enter(Token.DEG);
            case DIGIT_5 -> enter(Token.RAD);
            case DIGIT_6 -> enter(Token.GRA);
            case DIGIT_7 -> enter(Token.FIX);
            case DIGIT_8 -> enter(Token.SCI);
            case DIGIT_9 -> enter(Token.NORM);
            default -> {
                // WRT, PCL, Base-n, SD and LR are not available yet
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
                this.input.add(Formatter.literal(this.displayed));
            }
            this.cursor = this.input.size();
            this.insert = false;
            this.state = State.INPUT;
        }
        this.engineeringExponent = null;
        this.look = false;
        final var line = line();
        if (this.insert || this.cursor == line.size()) {
            if (line.size() >= MAX_STEPS) {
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
            default -> false;
        };
    }

    private void cursorLeft() {
        switch (this.state) {
            case RESULT -> {
                if (this.builtIn) {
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
                if (this.builtIn) {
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
        this.insert = false;
        this.cursor = position;
        this.engineeringExponent = null;
    }

    /// Goes to the position of an error, if it can be corrected.
    private void correct() {
        if (this.entryError) {
            final var name = this.pending.getFirst();
            this.label = field(name) + "?";
            this.lower = Formatter.format(variable(name), this.format);
            this.state = State.PROMPT;
            this.cursor = Math.min(this.error.position(), this.entry.size());
            this.insert = false;
            this.error = null;
        } else if (!this.builtIn && this.parts != null) {
            edit(Math.min(this.error.position(), this.input.size()));
        }
    }

    private void delete() {
        if (this.state != State.INPUT && this.state != State.PROMPT) {
            return;
        }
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
        this.hyp = false;
        this.superscript = false;
        this.mode = false;
        this.unit = false;
        this.constant = false;
        this.error = null;
        this.engineeringExponent = null;
        this.displayed = BigDecimal.ZERO;
        this.lower = NumberDisplay.ZERO;
        this.label = "";
        this.parts = null;
        this.builtIn = false;
        this.look = false;
    }

    private void execute() {
        switch (this.state) {
            case PROMPT -> accept();
            case RESULT -> {
                if (this.parts != null) {
                    start(this.parts, this.builtIn, this.cyclic);
                }
            }
            default -> {
                if (!this.input.isEmpty()) {
                    this.insert = false;
                    final var program = List.copyOf(this.input);
                    start(List.of(new BuiltInFormula.Part(program, List.of(), program)), false, false);
                }
            }
        }
    }

    /// Handles `FMLA`: recalls the formula whose number was entered, or the next one; with `SHIFT`
    /// the previous one.
    private void formulaKey(final boolean shifted) {
        final var running = this.builtIn && this.state != State.INPUT && this.state != State.ERROR;
        if (running || (this.state == State.INPUT && this.input.isEmpty() && this.formulaNumber > 0)) {
            final var step = running ? (shifted ? -1 : 1) : 0;
            recall(Math.floorMod(this.formulaNumber - 1 + step, FormulaLibrary.SIZE) + 1);
            return;
        }
        if (this.state != State.INPUT) {
            return;
        }
        var number = 0;
        for (final var step : this.input) {
            if (!(step instanceof final Token token && token.kind() == Token.Kind.DIGIT)
                    || number > FormulaLibrary.SIZE) {
                number = -1;
                break;
            }
            number = number * 10 + token.digit();
        }
        if (this.input.isEmpty()) {
            number = 1;
        }
        if (number >= 1 && number <= FormulaLibrary.SIZE) {
            recall(number);
        } else {
            this.error = new CalculationException(ErrorType.SYNTAX, 0);
            this.entryError = false;
            this.state = State.ERROR;
        }
    }

    /// Recalls a built-in formula and starts it.
    private void recall(final int number) {
        final var formula = FormulaLibrary.formula(number);
        this.formulaNumber = number;
        this.input.clear();
        this.cursor = 0;
        start(formula.parts(), true, formula.cyclic());
    }

    /// Starts a program from its first part.
    private void start(final List<BuiltInFormula.Part> program, final boolean formula, final boolean cycle) {
        this.parts = program;
        this.builtIn = formula;
        this.cyclic = cycle;
        this.part = 0;
        this.statement = 0;
        this.prepared = false;
        this.known.clear();
        this.offset = 0;
        this.label = "";
        resume();
    }

    /// Carries out the program up to the next prompt, pause or its end.
    private void resume() {
        while (true) {
            final var current = this.parts.get(this.part);
            final var steps = current.program();
            if (this.shown != current.display()) {
                this.shown = current.display();
                this.offset = 0;
            }
            final var to = statementEnd(steps, this.statement);
            if (!this.prepared) {
                this.prepared = true;
                this.pending.clear();
                if (this.builtIn) {
                    if (this.statement == 0) {
                        this.pending.addAll(current.inputs());
                    }
                } else {
                    Evaluator.variables(steps, this.statement, to).stream()
                            .filter(name -> !this.known.contains(name)).forEach(this.pending::add);
                }
            }
            if (!this.pending.isEmpty()) {
                prompt();
                return;
            }
            try {
                statement(steps, this.statement, to);
            } catch (final CalculationException e) {
                fail(e, false);
                return;
            }
            this.prepared = false;
            if (to < steps.size()) {
                final var separator = steps.get(to);
                this.statement = to + 1;
                if (separator != Token.COLON) {
                    this.known.clear();
                }
                if (separator != Token.CONTINUE) {
                    this.state = State.PAUSED;
                    return;
                }
            } else if (this.part + 1 < this.parts.size() || this.cyclic) {
                this.part = (this.part + 1) % this.parts.size();
                this.statement = 0;
                this.state = State.PAUSED;
                return;
            } else {
                this.state = State.RESULT;
                return;
            }
        }
    }

    private static int statementEnd(final List<Step> steps, final int from) {
        var to = from;
        while (to < steps.size() && !(steps.get(to) instanceof final Token token
                && token.kind() == Token.Kind.SEPARATOR)) {
            to++;
        }
        return to;
    }

    /// Asks for the value of the next pending variable.
    private void prompt() {
        final var name = this.pending.getFirst();
        this.state = State.PROMPT;
        this.label = field(name) + "?";
        this.lower = Formatter.format(variable(name), this.format);
        this.entry.clear();
        this.cursor = 0;
        this.insert = false;
        this.look = false;
    }

    /// Takes the entered value for the prompted variable; without an entry the variable keeps its
    /// value.
    private void accept() {
        final var name = this.pending.getFirst();
        if (!this.entry.isEmpty()) {
            try {
                this.variables.put(name, Evaluator.evaluate(this.entry, 0, this.entry.size(), this.context).value());
            } catch (final CalculationException e) {
                fail(e, true);
                return;
            }
        }
        this.known.add(name);
        this.pending.removeFirst();
        this.entry.clear();
        this.cursor = 0;
        resume();
    }

    private void fail(final CalculationException e, final boolean inEntry) {
        this.error = e;
        this.entryError = inEntry;
        this.state = State.ERROR;
        this.lower = null;
        this.label = "";
    }

    /// Carries out one calculation or command and displays its result.
    private void statement(final List<Step> steps, final int from, final int to) throws CalculationException {
        if (from == to) {
            throw new CalculationException(ErrorType.SYNTAX, from);
        }
        this.label = "";
        if (steps.get(from) instanceof final Token token && token.kind() == Token.Kind.COMMAND) {
            command(steps, token, from, to);
        } else {
            final var result = Evaluator.evaluate(steps, from, to, this.context);
            if (result.memory() >= 0) {
                this.constants[result.memory()] = result.value();
            } else {
                this.answer = result.value();
            }
            if (result.variable() != null) {
                this.variables.put(result.variable(), result.value());
                this.known.add(result.variable());
                this.label = field(result.variable()) + "=";
            }
            this.displayed = result.value();
        }
        this.engineeringExponent = null;
        this.lower = Formatter.format(this.displayed, this.format);
    }

    private void command(final List<Step> steps, final Token command, final int from, final int to)
            throws CalculationException {
        final var length = command == Token.FIX || command == Token.SCI ? 2 : 1;
        if (to - from != length) {
            throw new CalculationException(ErrorType.SYNTAX, Math.min(from + length, to));
        }
        switch (command) {
            case DEG -> this.angleUnit = AngleUnit.DEGREES;
            case RAD -> this.angleUnit = AngleUnit.RADIANS;
            case GRA -> this.angleUnit = AngleUnit.GRADS;
            case NORM -> this.format = DisplayFormat.NORM;
            case FIX, SCI -> {
                if (!(steps.get(from + 1) instanceof final Token token && token.kind() == Token.Kind.DIGIT)) {
                    throw new CalculationException(ErrorType.SYNTAX, from + 1);
                }
                final var digits = token.digit();
                this.format = command == Token.FIX ? new DisplayFormat(DisplayFormat.Mode.FIX, digits)
                        : new DisplayFormat(DisplayFormat.Mode.SCI, digits == 0 ? 10 : digits);
            }
            case RND -> {
                this.displayed = round(this.displayed);
                this.answer = this.displayed;
            }
            case MCL -> Arrays.fill(this.constants, BigDecimal.ZERO);
            default -> throw new IllegalStateException(command.name());
        }
    }

    /// Rounds a value to the digits of the current display format.
    private BigDecimal round(final BigDecimal value) {
        return Precision.internal(switch (this.format.mode()) {
            case FIX -> value.setScale(this.format.digits(), RoundingMode.HALF_UP);
            case SCI -> value.round(new MathContext(this.format.digits(), RoundingMode.HALF_UP));
            case NORM -> value.round(Precision.DISPLAY);
        });
    }

    /// Shifts the decimal point of the displayed result by three places: to the right with `ENG`, to
    /// the left with `←ENG`. The first press shows the engineering form.
    private void engineering(final boolean left) {
        if (this.state != State.RESULT) {
            return;
        }
        final var exponent = this.engineeringExponent == null
                ? Formatter.engineeringExponent(this.displayed) + (left ? 3 : 0)
                : this.engineeringExponent + (left ? 3 : -3);
        final var display = Formatter.engineering(this.displayed, exponent);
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
        final var display = Formatter.sexagesimal(this.displayed);
        if (display == null) {
            fail(new CalculationException(ErrorType.MATH, this.input.size()), false);
        } else {
            this.lower = display;
        }
    }

    private BigDecimal variable(final String name) {
        return this.variables.getOrDefault(name, BigDecimal.ZERO);
    }

    /// The name of a variable right-aligned in the two-character field of the lower display.
    private static String field(final String name) {
        return name.length() < 2 ? " " + name : name;
    }

    /// Tells whether the upper display shows the value being entered rather than the formula.
    private boolean showsEntry() {
        return !this.entry.isEmpty() && !this.look;
    }

    /// Tells whether the upper display shows the formula being carried out.
    private boolean showsFormula() {
        return switch (this.state) {
            case PROMPT -> !showsEntry();
            case RESULT, PAUSED -> this.parts != null && (this.builtIn || !this.label.isEmpty());
            default -> false;
        };
    }

    /// Returns the text of the upper display: the input line, the formula being carried out, the
    /// value being entered for a variable, or an error message.
    ///
    /// @return the text; empty while a result of a manual calculation is shown
    public String upper() {
        if (showsFormula()) {
            return text(this.shown, this.shown.size());
        }
        return switch (this.state) {
            case INPUT -> text(this.input, this.input.size());
            case PROMPT -> text(this.entry, this.entry.size());
            case ERROR -> this.error.type().message();
            default -> "";
        };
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
        return switch (this.state) {
            case INPUT -> text(this.input, this.cursor).length();
            case PROMPT -> showsFormula() ? -1 : text(this.entry, this.cursor).length();
            default -> -1;
        };
    }

    /// Tells whether new steps are inserted at the cursor instead of replacing the step there.
    ///
    /// @return `true` in insert mode
    public boolean insertMode() {
        return this.insert && cursor() >= 0;
    }

    /// Tells whether the cursor is shown as a block because the input line is nearly full.
    ///
    /// @return `true` from the 73rd step on
    public boolean blockCursor() {
        return line().size() >= BLOCK_CURSOR_FROM;
    }

    /// Returns the number on the lower display.
    ///
    /// @return the number, or `null` if the lower display is empty
    public NumberDisplay lower() {
        return this.state == State.INPUT && !this.input.isEmpty() ? null : this.lower;
    }

    /// Returns the text of the small field at the left of the lower display: the name of a variable
    /// followed by `?` while its value is asked for, or by `=` with its value.
    ///
    /// @return three characters, or the empty string
    public String label() {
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
        if (this.shift) {
            indicators.add(Indicator.SHIFT);
        }
        if (this.mode || this.unit) {
            indicators.add(Indicator.MODE);
        }
        if (this.alpha) {
            indicators.add(Indicator.ALPHA);
        }
        if (this.superscript) {
            indicators.add(Indicator.POWER);
        }
        if (this.hyp) {
            indicators.add(Indicator.HYP);
        }
        if (this.state == State.PAUSED) {
            indicators.add(Indicator.DISP);
        }
        switch (this.format.mode()) {
            case FIX -> indicators.add(Indicator.FIX);
            case SCI -> indicators.add(Indicator.SCI);
            default -> {
                // no indicator
            }
        }
        indicators.add(switch (this.angleUnit) {
            case DEGREES -> Indicator.DEGREES;
            case RADIANS -> Indicator.RADIANS;
            case GRADS -> Indicator.GRADS;
        });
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
        return new Memory(this.angleUnit, this.format, List.of(this.constants), this.answer);
    }

    /// Restores what the calculator kept while switched off.
    ///
    /// @param memory the settings and memories
    public void restore(final Memory memory) {
        this.angleUnit = memory.angleUnit();
        this.format = memory.format();
        memory.constants().toArray(this.constants);
        this.answer = memory.answer();
    }

    /// Returns the contents of a constant memory.
    ///
    /// @param index 0 to 9
    /// @return the value
    public BigDecimal constant(final int index) {
        return this.constants[index];
    }

    /// Returns the contents of the answer memory.
    ///
    /// @return the value
    public BigDecimal answer() {
        return this.answer;
    }

    /// Returns the unit of angular measurement.
    ///
    /// @return the unit
    public AngleUnit angleUnit() {
        return this.angleUnit;
    }

    /// Returns the display format.
    ///
    /// @return the format
    public DisplayFormat displayFormat() {
        return this.format;
    }

    private static String text(final List<Step> steps, final int count) {
        final var text = new StringBuilder();
        for (var i = 0; i < count; i++) {
            text.append(steps.get(i).text());
        }
        return text.toString();
    }
}
