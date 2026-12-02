package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.random.RandomGenerator;

import name.ulbricht.casio.fx5000f.math.Precision;

/// The calculator in the COMP mode for manual calculations: takes key presses and keeps what the
/// display shows.
///
/// The input line on the upper display holds up to 79 steps. `EXE` carries out its calculations;
/// the result appears on the lower display. A calculation may consist of several parts separated by
/// `:`, `◢` or `⌟`. After a result, an operator key continues with the displayed value, the cursor
/// keys recall the calculation for correction, and `ENG`, `←ENG` and `←°'"` change the display of
/// the result.
public final class Calculator {

    /// The maximum number of steps of the input line.
    public static final int MAX_STEPS = 79;

    /// From this number of steps on, the cursor is shown as a block.
    private static final int BLOCK_CURSOR_FROM = 72;

    private static final int MEMORIES = Memory.CONSTANTS;

    /// What the calculator is doing.
    private enum State {
        /// Editing the input line.
        INPUT,
        /// Showing a result.
        RESULT,
        /// Showing an intermediate result, waiting for `EXE`.
        PAUSED,
        /// Showing an error message.
        ERROR
    }

    private final RandomGenerator random;

    private final List<Step> input = new ArrayList<>();
    private int cursor;
    private boolean insert;
    private State state = State.INPUT;

    private boolean shift;
    private boolean alpha;
    private boolean hyp;
    private boolean superscript;
    private boolean mode;
    private boolean unit;

    private final BigDecimal[] constants = new BigDecimal[MEMORIES];
    private BigDecimal answer = BigDecimal.ZERO;
    private BigDecimal displayed = BigDecimal.ZERO;
    private NumberDisplay lower = NumberDisplay.ZERO;
    private Integer engineeringExponent;
    private CalculationException error;
    private int nextStatement;

    private AngleUnit angleUnit = AngleUnit.DEGREES;
    private DisplayFormat format = DisplayFormat.NORM;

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
            // letters are not used in manual calculations
            this.alpha = false;
            return;
        }
        if (this.mode || this.unit) {
            modeKey(key);
            return;
        }
        switch (this.state) {
            case ERROR -> {
                if (key == Key.LEFT || key == Key.RIGHT) {
                    edit(Math.min(this.error.position(), this.input.size()));
                }
            }
            case PAUSED -> {
                if (key == Key.EXE) {
                    run(this.nextStatement);
                }
            }
            default -> key(key, shifted);
        }
    }

    /// Handles a key in the input or result state.
    private void key(final Key key, final boolean shifted) {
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
                if (!shifted) {
                    cursorLeft();
                }
            }
            case RIGHT -> {
                if (shifted) {
                    this.insert = this.state == State.INPUT && !this.insert;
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

    /// Puts a step into the input line at the cursor. After a result, an operator continues with the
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
        if (this.insert || this.cursor == this.input.size()) {
            if (this.input.size() >= MAX_STEPS) {
                return;
            }
            this.input.add(this.cursor, step);
        } else {
            this.input.set(this.cursor, step);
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
        if (this.state == State.RESULT) {
            edit(this.input.size());
        } else if (this.state == State.INPUT) {
            this.insert = false;
            this.cursor = Math.max(0, this.cursor - 1);
        }
    }

    private void cursorRight() {
        if (this.state == State.RESULT) {
            edit(0);
        } else if (this.state == State.INPUT) {
            this.insert = false;
            this.cursor = Math.min(this.input.size(), this.cursor + 1);
        }
    }

    /// Shows the last input line again for editing.
    private void edit(final int position) {
        this.state = State.INPUT;
        this.error = null;
        this.insert = false;
        this.cursor = position;
        this.engineeringExponent = null;
    }

    private void delete() {
        if (this.state != State.INPUT) {
            return;
        }
        if (this.cursor < this.input.size()) {
            this.input.remove(this.cursor);
        } else if (this.cursor > 0) {
            this.input.remove(--this.cursor);
        }
    }

    private void clear() {
        this.input.clear();
        this.cursor = 0;
        this.insert = false;
        this.state = State.INPUT;
        this.shift = false;
        this.alpha = false;
        this.hyp = false;
        this.superscript = false;
        this.mode = false;
        this.unit = false;
        this.error = null;
        this.engineeringExponent = null;
        this.displayed = BigDecimal.ZERO;
        this.lower = NumberDisplay.ZERO;
    }

    private void execute() {
        if (this.state == State.INPUT && this.input.isEmpty()) {
            return;
        }
        this.insert = false;
        run(0);
    }

    /// Carries out the calculations of the input line from the given one on, up to the next pause.
    private void run(final int first) {
        final var context = new Evaluator.Context() {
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
        };
        var from = first;
        while (true) {
            var to = from;
            while (to < this.input.size() && !(this.input.get(to) instanceof final Token token
                    && token.kind() == Token.Kind.SEPARATOR)) {
                to++;
            }
            try {
                statement(from, to, context);
            } catch (final CalculationException e) {
                this.error = e;
                this.state = State.ERROR;
                this.lower = null;
                return;
            }
            if (to >= this.input.size()) {
                this.state = State.RESULT;
                return;
            }
            from = to + 1;
            if (this.input.get(to) != Token.CONTINUE) {
                this.nextStatement = from;
                this.state = State.PAUSED;
                return;
            }
        }
    }

    /// Carries out one calculation or command and displays its result.
    private void statement(final int from, final int to, final Evaluator.Context context)
            throws CalculationException {
        if (from == to) {
            throw new CalculationException(ErrorType.SYNTAX, from);
        }
        if (this.input.get(from) instanceof final Token token && token.kind() == Token.Kind.COMMAND) {
            command(token, from, to);
        } else {
            final var result = Evaluator.evaluate(this.input, from, to, context);
            if (result.memory() >= 0) {
                this.constants[result.memory()] = result.value();
            } else {
                this.answer = result.value();
            }
            this.displayed = result.value();
        }
        this.engineeringExponent = null;
        this.lower = Formatter.format(this.displayed, this.format);
    }

    private void command(final Token command, final int from, final int to) throws CalculationException {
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
                if (!(this.input.get(from + 1) instanceof final Token token && token.kind() == Token.Kind.DIGIT)) {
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
            this.error = new CalculationException(ErrorType.MATH, this.input.size());
            this.state = State.ERROR;
            this.lower = null;
        } else {
            this.lower = display;
        }
    }

    /// Returns the text of the upper display: the input line, or an error message.
    ///
    /// @return the text; empty while a result is shown
    public String upper() {
        return switch (this.state) {
            case INPUT -> text(this.input.size());
            case ERROR -> this.error.type().message();
            default -> "";
        };
    }

    /// Returns the position of the cursor in the text of the upper display.
    ///
    /// @return the index of the character the cursor is under, or -1 if no cursor is shown
    public int cursor() {
        return this.state == State.INPUT ? text(this.cursor).length() : -1;
    }

    /// Tells whether new steps are inserted at the cursor instead of replacing the step there.
    ///
    /// @return `true` in insert mode
    public boolean insertMode() {
        return this.insert;
    }

    /// Tells whether the cursor is shown as a block because the input line is nearly full.
    ///
    /// @return `true` from the 73rd step on
    public boolean blockCursor() {
        return this.input.size() >= BLOCK_CURSOR_FROM;
    }

    /// Returns the number on the lower display.
    ///
    /// @return the number, or `null` if the lower display is empty
    public NumberDisplay lower() {
        return this.state == State.INPUT && !this.input.isEmpty() ? null : this.lower;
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

    private String text(final int steps) {
        final var text = new StringBuilder();
        for (var i = 0; i < steps; i++) {
            text.append(this.input.get(i).text());
        }
        return text.toString();
    }
}
