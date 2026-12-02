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

import name.ulbricht.casio.fx5000f.math.DecimalMath;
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

    /// The names of the user formula memories, as shown in the WRT and PCL modes.
    private static final String MEMORY_NAMES = "0123456789AB";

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

    /// What the next key enters after `ALPHA` and one of its modifiers.
    private enum AlphaMode {
        /// A capital letter.
        CAPITAL,
        /// A lower case letter (`SML`).
        SMALL,
        /// A Greek letter (`GREEK`).
        GREEK,
        /// A capital as index of a variable name.
        CAPITAL_INDEX,
        /// A lower case letter as index of a variable name.
        SMALL_INDEX,
        /// A digit as index of a variable name.
        DIGIT_INDEX,
        /// A scientific constant (`CONST`).
        CONSTANT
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

    private final RandomGenerator random;

    private final List<Step> input = new ArrayList<>();
    private final List<Step> entry = new ArrayList<>();
    private int cursor;
    private boolean insert;
    private State state = State.INPUT;

    private boolean shift;
    private boolean alpha;
    private boolean alphaLock;
    private AlphaMode alphaMode = AlphaMode.CAPITAL;
    private boolean hyp;
    private boolean superscript;
    private boolean mode;
    private boolean unit;

    private Operation operation = Operation.RUN;
    private final List<List<Step>> formulas = new ArrayList<>();
    private int selection;
    private int editing = -1;
    private boolean showProgram;
    private boolean switchedOn = true;
    private boolean powered = true;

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
    private CalculationMode calculation = CalculationMode.COMP;
    private Radix radix = Radix.DECIMAL;

    private final Statistics statistics = new Statistics(this.constants);

    /// The last datum entered with `DT`: x, y and frequency; `null` if there is none.
    private BigDecimal[] lastDatum;

    private final Evaluator.Context context = new Evaluator.Context() {
        @Override
        public BigDecimal statistic(final Token token) {
            return Calculator.this.statistics.value(token);
        }

        @Override
        public BigDecimal estimate(final Token token, final BigDecimal value) {
            return Calculator.this.statistics.estimate(token, value);
        }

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
        for (var i = 0; i < Memory.FORMULAS; i++) {
            this.formulas.add(List.of());
        }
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
        if (this.editing >= 0) {
            this.formulas.set(this.editing, List.copyOf(this.input));
            this.editing = -1;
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
        if (key == Key.ALPHA) {
            if (shifted) {
                this.alphaLock = !this.alphaLock;
                this.alpha = false;
            } else if (this.alphaLock) {
                this.alphaLock = false;
            } else {
                this.alpha = !this.alpha;
            }
            this.alphaMode = AlphaMode.CAPITAL;
            return;
        }
        if ((this.alpha || this.alphaLock) && alphaKey(key)) {
            return;
        }
        if (this.mode || this.unit) {
            modeKey(key);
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

    /// Handles a key after `ALPHA`: a modifier such as `SML` or `GREEK`, or a key that enters a
    /// character.
    ///
    /// @return `true` if the key was used, `false` if it has its normal function
    private boolean alphaKey(final Key key) {
        if (this.alphaMode == AlphaMode.CAPITAL) {
            final var modifier = switch (key) {
                case COLON -> AlphaMode.SMALL;
                case ENG -> AlphaMode.GREEK;
                case SQRT -> AlphaMode.CAPITAL_INDEX;
                case SQUARE -> AlphaMode.SMALL_INDEX;
                case LOG -> AlphaMode.DIGIT_INDEX;
                case LN -> AlphaMode.CONSTANT;
                default -> null;
            };
            if (modifier != null) {
                this.alphaMode = modifier;
                return true;
            }
        }
        final var step = alphaStep(key, this.alphaMode);
        this.alphaMode = AlphaMode.CAPITAL;
        this.alpha = false;
        if (step == null) {
            return false;
        }
        if (this.state == State.INPUT || this.state == State.PROMPT || this.state == State.RESULT) {
            enter(step);
        }
        return true;
    }

    /// Returns the step a key enters after `ALPHA` in a mode, or `null` if it enters none.
    private static Step alphaStep(final Key key, final AlphaMode mode) {
        return switch (mode) {
            case CONSTANT -> constant(key);
            case DIGIT_INDEX -> key.digit() >= 0 ? Token.index(key.digit()) : null;
            case GREEK -> Characters.greek(key) == 0 ? null : new Letter(String.valueOf(Characters.greek(key)));
            default -> {
                if (key == Key.FMLA && mode == AlphaMode.CAPITAL) {
                    yield Token.SPACE;
                }
                final var letter = Characters.letter(key);
                final var c = switch (mode) {
                    case SMALL -> Character.toLowerCase(letter);
                    case CAPITAL_INDEX -> letter == 0 ? '\0' : Characters.index(letter);
                    case SMALL_INDEX -> letter == 0 ? '\0' : Characters.index(Character.toLowerCase(letter));
                    default -> letter;
                };
                yield c == 0 ? null : new Letter(String.valueOf(c));
            }
        };
    }

    /// Handles a key while a user formula memory is selected in the WRT or PCL mode.
    private void listKey(final Key key, final boolean shifted) {
        switch (key) {
            case MODE -> this.mode = !shifted;
            case LEFT -> this.selection = Math.max(0, this.selection - 1);
            case RIGHT -> this.selection = Math.min(Memory.FORMULAS - 1, this.selection + 1);
            case EXE -> {
                if (this.operation == Operation.WRT) {
                    this.editing = this.selection;
                    this.input.clear();
                    this.input.addAll(this.formulas.get(this.selection));
                    this.cursor = 0;
                    this.insert = false;
                    this.state = State.INPUT;
                }
            }
            case DEL -> {
                if (shifted && this.operation == Operation.PCL) {
                    this.formulas.replaceAll(_ -> List.of());
                }
            }
            default -> {
                // no function while selecting
            }
        }
    }

    /// Handles `AC`: in the PCL mode it deletes the selected user formula; in the RUN mode it clears
    /// the display.
    private void allClear() {
        this.shift = false;
        this.alpha = false;
        this.alphaLock = false;
        this.alphaMode = AlphaMode.CAPITAL;
        this.mode = false;
        this.unit = false;
        if (this.operation == Operation.RUN) {
            clear();
        } else if (this.operation == Operation.PCL && this.state == State.LIST) {
            this.formulas.set(this.selection, List.of());
        }
    }

    /// Changes the operation mode; a user formula being written is stored.
    private void operation(final Operation next) {
        if (this.editing >= 0) {
            this.formulas.set(this.editing, List.copyOf(this.input));
            this.editing = -1;
        }
        clear();
        this.operation = next;
        if (next != Operation.RUN) {
            this.state = State.LIST;
        }
    }

    /// The number of formula steps still free in the user formula memory.
    private int freeSteps() {
        var used = this.editing >= 0 ? this.input.size() : 0;
        for (var i = 0; i < Memory.FORMULAS; i++) {
            if (i != this.editing) {
                used += this.formulas.get(i).size();
            }
        }
        return Memory.FORMULA_STEPS - used;
    }

    /// Carries out the user formula of the input line `Prog n`.
    private void program() {
        final var name = this.input.size() == 2 ? this.input.get(1).text() : "";
        final var index = name.length() == 1 ? MEMORY_NAMES.indexOf(name.charAt(0)) : -1;
        if (index < 0) {
            fail(new CalculationException(ErrorType.SYNTAX, Math.min(1, this.input.size())), false);
            return;
        }
        final var program = this.formulas.get(index);
        if (!program.isEmpty()) {
            start(List.of(new BuiltInFormula.Part(program, List.of(), program)), false, false);
            this.showProgram = true;
        }
    }

    /// Handles the keys with a special meaning in the Base-n mode: number systems, hexadecimal digits
    /// and logical operations; scientific functions are not available.
    ///
    /// @return `true` if the key was handled
    private boolean baseNKey(final Key key, final boolean shifted) {
        final Token token = switch (key) {
            case LOG -> shifted ? Token.BINARY_VALUE : Token.BIN;
            case LN -> shifted ? Token.OCTAL_VALUE : Token.OCT;
            case SQRT -> shifted ? Token.DECIMAL_VALUE : Token.DEC;
            case SQUARE -> shifted ? Token.HEXADECIMAL_VALUE : Token.HEX;
            case RECIPROCAL -> Token.HEX_A;
            case DMS -> Token.HEX_B;
            case HYP -> Token.HEX_C;
            case SIN -> Token.HEX_D;
            case COS -> Token.HEX_E;
            case TAN -> Token.HEX_F;
            case NEGATE -> shifted ? null : Token.NEG;
            case ENG -> shifted ? Token.XOR : Token.NOT;
            case POWER -> shifted ? null : Token.AND;
            case ROOT -> shifted ? null : Token.OR;
            case POINT, EXP, DIGIT_0 -> null;
            default -> Token.SPACE;
        };
        if (token == Token.SPACE || (key == Key.DIGIT_0 && !shifted)) {
            // the key works as in the COMP mode
            return false;
        }
        if (token != null) {
            enter(token);
        }
        return true;
    }

    /// Handles the keys with a special meaning in the SD and LR modes: data input and the statistical
    /// values.
    ///
    /// @return `true` if the key was handled
    private boolean statisticsKey(final Key key, final boolean shifted) {
        if (shifted) {
            final Token token = switch (key) {
                case DIGIT_1 -> Token.MEAN_X;
                case DIGIT_2 -> Token.POPULATION_DEVIATION_X;
                case DIGIT_3 -> Token.SAMPLE_DEVIATION_X;
                case DIGIT_4 -> Token.MEAN_Y;
                case DIGIT_5 -> Token.POPULATION_DEVIATION_Y;
                case DIGIT_6 -> Token.SAMPLE_DEVIATION_Y;
                case DIGIT_7 -> Token.REGRESSION_A;
                case DIGIT_8 -> Token.REGRESSION_B;
                case DIGIT_9 -> Token.CORRELATION;
                case TIMES -> Token.ESTIMATE_X;
                case DIVIDE -> Token.ESTIMATE_Y;
                case OPEN -> Token.COMMA;
                case CLOSE -> Token.SEMICOLON;
                case AC -> Token.SCL;
                default -> null;
            };
            if (token == null) {
                return false;
            }
            enter(token);
            return true;
        }
        switch (key) {
            case ROOT -> datum(false);
            case POWER -> datum(true);
            default -> {
                return false;
            }
        }
        return true;
    }

    /// Enters the datum of the input line into the statistics with `DT`, or deletes it with `Cl`.
    /// Without input, `DT` enters the last datum again and `Cl` deletes it.
    private void datum(final boolean delete) {
        if (this.state != State.INPUT && this.state != State.RESULT) {
            return;
        }
        final var line = this.state == State.INPUT ? List.copyOf(this.input) : List.<Step>of();
        try {
            final BigDecimal[] datum;
            if (line.isEmpty()) {
                if (this.lastDatum == null) {
                    return;
                }
                datum = this.lastDatum.clone();
                if (!delete) {
                    datum[2] = BigDecimal.ONE;
                }
            } else {
                datum = parseDatum(line);
            }
            try {
                this.statistics.add(datum[0], datum[1], delete ? datum[2].negate() : datum[2]);
            } catch (final ArithmeticException e) {
                throw new CalculationException(ErrorType.MATH, line.size());
            }
            this.lastDatum = delete ? null : datum;
            this.displayed = datum[0];
            this.lower = Formatter.format(datum[0], this.format);
        } catch (final CalculationException e) {
            fail(e, false);
            return;
        }
        this.input.clear();
        this.cursor = 0;
        this.insert = false;
        this.parts = null;
        this.label = "";
        this.state = State.RESULT;
    }

    /// Reads `x`, `x;n`, `x,y` or `x,y;n` from the input line.
    private BigDecimal[] parseDatum(final List<Step> line) throws CalculationException {
        final var comma = line.indexOf(Token.COMMA);
        final var semicolon = line.indexOf(Token.SEMICOLON);
        final var xEnd = comma >= 0 ? comma : semicolon >= 0 ? semicolon : line.size();
        final var pair = this.calculation == CalculationMode.LR;
        if (pair != (comma >= 0) || (semicolon >= 0 && semicolon < comma)) {
            throw new CalculationException(ErrorType.SYNTAX, pair ? xEnd : comma);
        }
        final var yEnd = semicolon >= 0 ? semicolon : line.size();
        final var x = Evaluator.evaluate(line, 0, xEnd, this.context).value();
        final var y = pair ? Evaluator.evaluate(line, comma + 1, yEnd, this.context).value() : BigDecimal.ZERO;
        final var frequency = semicolon >= 0
                ? Evaluator.evaluate(line, semicolon + 1, line.size(), this.context).value() : BigDecimal.ONE;
        return new BigDecimal[] {x, y, frequency};
    }

    /// Handles a key in the input, prompt or result state.
    private void key(final Key key, final boolean shifted) {
        if (this.calculation == CalculationMode.BASE_N && baseNKey(key, shifted)) {
            return;
        }
        if ((this.calculation == CalculationMode.SD || this.calculation == CalculationMode.LR)
                && statisticsKey(key, shifted)) {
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
            case NEGATE -> shifted ? Token.EQUALS : Token.NEGATE;
            case STORE -> shifted ? Token.CONTINUE : Token.STORE;
            case OPEN -> shifted ? null : Token.OPEN;
            case CLOSE -> shifted ? null : Token.CLOSE;
            case ROOT -> shifted ? Token.CBRT : Token.ROOT;
            case COLON -> shifted ? Token.DISPLAY : Token.COLON;
            case PROG -> shifted ? Token.CONSTANT_MEMORY : Token.PROG;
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
                    if (this.operation == Operation.RUN) {
                        this.calculation = switch (key) {
                            case MINUS -> CalculationMode.BASE_N;
                            case TIMES -> CalculationMode.SD;
                            case DIVIDE -> CalculationMode.LR;
                            default -> CalculationMode.COMP;
                        };
                        clear();
                    }
                    return;
                }
                default -> {
                    // settings below
                }
            }
        }
        if (this.state == State.PAUSED || this.state == State.ERROR || this.state == State.LIST
                || this.calculation == CalculationMode.BASE_N) {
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
                // Base-n, SD and LR are not available yet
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
                this.input.add(this.calculation == CalculationMode.BASE_N
                        ? new Literal(this.displayed, this.radix.format(this.displayed.longValue()))
                        : Formatter.literal(this.displayed));
            }
            this.cursor = this.input.size();
            this.insert = false;
            this.state = State.INPUT;
        }
        this.engineeringExponent = null;
        this.look = false;
        final var line = line();
        if (this.insert || this.cursor == line.size()) {
            if (this.editing >= 0 ? freeSteps() <= 0 : line.size() >= MAX_STEPS) {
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
        this.alphaMode = AlphaMode.CAPITAL;
        this.error = null;
        this.engineeringExponent = null;
        this.displayed = BigDecimal.ZERO;
        this.lower = NumberDisplay.ZERO;
        this.label = "";
        this.parts = null;
        this.builtIn = false;
        this.showProgram = false;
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
                if (this.editing >= 0) {
                    return;
                }
                if (!this.input.isEmpty() && this.input.getFirst() == Token.PROG) {
                    this.insert = false;
                    program();
                } else if (!this.input.isEmpty()) {
                    this.insert = false;
                    this.showProgram = false;
                    final var program = List.copyOf(this.input);
                    start(List.of(new BuiltInFormula.Part(program, List.of(), program)), false, false);
                }
            }
        }
    }

    /// Handles `FMLA`: recalls the formula whose number was entered, or the next one; with `SHIFT`
    /// the previous one.
    private void formulaKey(final boolean shifted) {
        if (this.calculation == CalculationMode.BASE_N) {
            // formulas cannot be used in the Base-n mode
            return;
        }
        if (this.editing >= 0) {
            // in the WRT mode, FMLA inserts the formula recalled before
            if (this.formulaNumber > 0 && !shifted) {
                FormulaLibrary.formula(this.formulaNumber).parts().getFirst().display().forEach(this::enter);
            }
            return;
        }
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
        } else if (this.calculation == CalculationMode.BASE_N) {
            baseN(steps, from, to);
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
        this.lower = show(this.displayed, from);
    }

    /// Carries out a calculation of the Base-n mode, optionally stored in a constant memory.
    private void baseN(final List<Step> steps, final int from, final int to) throws CalculationException {
        var end = to;
        var memory = -1;
        if (to - from >= 3 && steps.get(to - 3) == Token.STORE && steps.get(to - 2) == Token.CONSTANT_MEMORY
                && steps.get(to - 1) instanceof final Token digit && digit.kind() == Token.Kind.DIGIT) {
            end = to - 3;
            memory = digit.digit();
        }
        final var baseNContext = new BaseNEvaluator.Context() {
            @Override
            public BigDecimal answer() {
                return Calculator.this.answer;
            }

            @Override
            public BigDecimal constant(final int index) {
                return Calculator.this.constants[index];
            }
        };
        final var value = BigDecimal.valueOf(BaseNEvaluator.evaluate(steps, from, end, this.radix, baseNContext));
        if (memory >= 0) {
            this.constants[memory] = value;
        } else {
            this.answer = value;
        }
        this.displayed = value;
    }

    /// Formats a value for the lower display: in the Base-n mode in the standard number system.
    ///
    /// @param position the position of the calculation, for the error of a value that does not fit
    private NumberDisplay show(final BigDecimal value, final int position) throws CalculationException {
        if (this.calculation != CalculationMode.BASE_N) {
            return Formatter.format(value, this.format);
        }
        final var text = DecimalMath.isInteger(value) && value.toBigInteger().bitLength() < Long.SIZE
                ? this.radix.format(value.longValue()) : null;
        if (text == null) {
            throw new CalculationException(ErrorType.MATH, position);
        }
        return new NumberDisplay(text, "");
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
            case SCL -> this.statistics.clear();
            case BIN -> this.radix = Radix.BINARY;
            case OCT -> this.radix = Radix.OCTAL;
            case DEC -> this.radix = Radix.DECIMAL;
            case HEX -> this.radix = Radix.HEXADECIMAL;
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
            case RESULT, PAUSED -> this.parts != null && (this.builtIn || this.showProgram || !this.label.isEmpty());
            default -> false;
        };
    }

    /// The list of user formula memories: `P`, a blank and the names, a used memory shown as `_`.
    private String memoryList() {
        final var text = new StringBuilder("P ");
        for (var i = 0; i < Memory.FORMULAS; i++) {
            text.append(this.formulas.get(i).isEmpty() ? MEMORY_NAMES.charAt(i) : '_');
        }
        return text.toString();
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
            case LIST -> memoryList();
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
        if (!this.powered) {
            return -1;
        }
        return switch (this.state) {
            case INPUT -> text(this.input, this.cursor).length();
            case LIST -> 2 + this.selection;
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
        return this.editing >= 0 ? freeSteps() <= FEW_STEPS : line().size() >= BLOCK_CURSOR_FROM;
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
        if (this.editing >= 0) {
            return new NumberDisplay(String.valueOf(this.cursor), "");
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
        if (this.state == State.LIST || this.editing >= 0) {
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
        switch (this.calculation) {
            case BASE_N -> indicators.add(switch (this.radix) {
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
        if (this.calculation != CalculationMode.BASE_N) {
            indicators.add(switch (this.angleUnit) {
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
        final var programs = new ArrayList<>(this.formulas);
        if (this.editing >= 0) {
            programs.set(this.editing, List.copyOf(this.input));
        }
        return new Memory(this.angleUnit, this.format, this.calculation, this.radix, List.of(this.constants),
                this.answer, this.variables, programs);
    }

    /// Restores what the calculator kept while switched off.
    ///
    /// @param memory the settings and memories
    public void restore(final Memory memory) {
        this.angleUnit = memory.angleUnit();
        this.format = memory.format();
        this.calculation = memory.mode();
        this.radix = memory.radix();
        memory.constants().toArray(this.constants);
        this.answer = memory.answer();
        this.variables.clear();
        this.variables.putAll(memory.variables());
        this.formulas.clear();
        this.formulas.addAll(memory.formulas());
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
