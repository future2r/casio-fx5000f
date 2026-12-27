package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.random.RandomGenerator;

import name.ulbricht.casio.fx5000f.math.DecimalMath;
import name.ulbricht.casio.fx5000f.math.Precision;

/// Carries out single calculations, commands and data inputs. It keeps the settings, the constant and
/// answer memories, the variables, the statistical data and the value displayed last.
final class Processor {

    /// The result of a statement.
    ///
    /// @param number   the number on the lower display
    /// @param variable the variable the value was assigned to, or `null`
    record Outcome(NumberDisplay number, String variable) {
    }

    /// A datum of the statistics.
    ///
    /// @param x         the x-datum
    /// @param y         the y-datum, 0 in the SD mode
    /// @param frequency how often it occurs
    private record Datum(BigDecimal x, BigDecimal y, BigDecimal frequency) {
    }

    private final RandomGenerator random;

    private final BigDecimal[] constants = new BigDecimal[Memory.CONSTANTS];
    private final Map<String, BigDecimal> variables = new HashMap<>();
    private BigDecimal answer = BigDecimal.ZERO;
    private BigDecimal displayed = BigDecimal.ZERO;

    private AngleUnit angleUnit = AngleUnit.DEGREES;
    private DisplayFormat format = DisplayFormat.NORM;
    private CalculationMode mode = CalculationMode.COMP;
    private Radix radix = Radix.DECIMAL;

    private final Statistics statistics = new Statistics(this.constants);

    /// The last datum entered with `DT`; `null` if there is none.
    private Datum lastDatum;

    private final Evaluator.Context context = new Evaluator.Context() {
        @Override
        public BigDecimal statistic(final Token token) {
            return Processor.this.statistics.value(token);
        }

        @Override
        public BigDecimal estimate(final Token token, final BigDecimal value) {
            return Processor.this.statistics.estimate(token, value);
        }

        @Override
        public BigDecimal answer() {
            return Processor.this.answer;
        }

        @Override
        public BigDecimal constant(final int index) {
            return Processor.this.constants[index];
        }

        @Override
        public AngleUnit angleUnit() {
            return Processor.this.angleUnit;
        }

        @Override
        public BigDecimal random() {
            return BigDecimal.valueOf(Processor.this.random.nextInt(1000), 3);
        }

        @Override
        public BigDecimal variable(final String name) {
            return Processor.this.variables.getOrDefault(name, BigDecimal.ZERO);
        }
    };

    /// Creates a processor with cleared memories, in degrees and the normal display format.
    ///
    /// @param random the source of the numbers of `Ran#`
    Processor(final RandomGenerator random) {
        this.random = random;
        Arrays.fill(this.constants, BigDecimal.ZERO);
    }

    AngleUnit angleUnit() {
        return this.angleUnit;
    }

    DisplayFormat format() {
        return this.format;
    }

    CalculationMode mode() {
        return this.mode;
    }

    /// Selects the calculation mode; the last datum cannot be repeated afterwards, and the displayed value
    /// is 0, as not every value can be shown in the Base-n mode.
    void mode(final CalculationMode next) {
        this.mode = next;
        this.lastDatum = null;
        clearDisplayed();
    }

    Radix radix() {
        return this.radix;
    }

    /// Returns the value displayed last.
    BigDecimal displayed() {
        return this.displayed;
    }

    /// Sets the displayed value to 0.
    void clearDisplayed() {
        this.displayed = BigDecimal.ZERO;
    }

    /// Returns the displayed value as the first step of a calculation that continues with it.
    Literal literal() {
        return this.mode == CalculationMode.BASE_N
                ? new Literal(this.displayed, this.radix.format(this.displayed.longValue()))
                : Formatter.literal(this.displayed);
    }

    /// Returns the value of a variable for the lower display; `null` if it cannot be shown in the number
    /// system of the Base-n mode, which only has whole numbers.
    NumberDisplay variable(final String name) {
        final var value = this.context.variable(name);
        return format(this.mode == CalculationMode.BASE_N ? value.setScale(0, RoundingMode.DOWN) : value);
    }

    /// Sets variables to 0.
    void clearVariables(final List<String> names) {
        names.forEach(this.variables::remove);
    }

    /// Sets a variable to the value of an entry.
    ///
    /// @throws CalculationException if the entry gives no value
    void variable(final String name, final List<Step> entry) throws CalculationException {
        this.variables.put(name, value(entry, 0, entry.size()));
    }

    /// Returns the displayed value again, for a statement that calculates nothing.
    ///
    /// @param position the position of the statement, for the error of a value that cannot be shown
    Outcome redisplay(final int position) throws CalculationException {
        return new Outcome(show(this.displayed, position), null);
    }

    /// Carries out one calculation or command.
    ///
    /// @param steps the program
    /// @param from  index of the first step of the statement
    /// @param to    index after the last step of the statement
    /// @return the number to display and the variable it was assigned to
    /// @throws CalculationException if the statement fails
    Outcome statement(final List<Step> steps, final int from, final int to) throws CalculationException {
        if (from == to) {
            throw new CalculationException(ErrorType.SYNTAX, from);
        }
        if (steps.get(from) instanceof final Token token && token.kind() == Token.Kind.COMMAND) {
            command(steps, token, from, to);
            return redisplay(from);
        }
        if (steps.get(to - 1) instanceof final Token token && token.kind() == Token.Kind.DATA_INPUT) {
            return new Outcome(datum(steps, from, to - 1, token == Token.DATA_DELETE), null);
        }
        final var result = evaluate(steps, from, to);
        // a value that does not fit the number system is an error and changes no memory
        final var number = show(result.value(), from);
        if (result.memory() >= 0) {
            this.constants[result.memory()] = result.value();
        } else {
            this.answer = result.value();
        }
        if (result.variable() != null) {
            this.variables.put(result.variable(), result.value());
        }
        this.displayed = result.value();
        return new Outcome(number, result.variable());
    }

    private Evaluator.Result evaluate(final List<Step> steps, final int from, final int to)
            throws CalculationException {
        return this.mode == CalculationMode.BASE_N
                ? BaseNEvaluator.evaluate(steps, from, to, this.radix, this.context)
                : Evaluator.evaluate(steps, from, to, this.context);
    }

    /// Evaluates a calculation that only gives a value, such as a datum or the value of a variable: it
    /// may not store its result.
    private BigDecimal value(final List<Step> steps, final int from, final int to) throws CalculationException {
        for (var i = from; i < to; i++) {
            if (steps.get(i) == Token.STORE || steps.get(i) == Token.EQUALS) {
                throw new CalculationException(ErrorType.SYNTAX, i);
            }
        }
        return evaluate(steps, from, to).value();
    }

    /// Formats a value for the lower display.
    ///
    /// @param position the position of the calculation, for the error of a value that does not fit
    private NumberDisplay show(final BigDecimal value, final int position) throws CalculationException {
        final var number = format(value);
        if (number == null) {
            throw new CalculationException(ErrorType.MATH, position);
        }
        return number;
    }

    /// Formats a value for the lower display: in the Base-n mode in the standard number system, `null` if
    /// it does not fit.
    private NumberDisplay format(final BigDecimal value) {
        if (this.mode != CalculationMode.BASE_N) {
            return Formatter.format(value, this.format);
        }
        if (!DecimalMath.isInteger(value) || value.toBigInteger().bitLength() >= Long.SIZE) {
            return null;
        }
        final var text = this.radix.format(value.longValue());
        return text == null ? null : new NumberDisplay(text, "");
    }

    private void command(final List<Step> steps, final Token command, final int from, final int to)
            throws CalculationException {
        final var length = command == Token.FIX || command == Token.SCI ? 2 : 1;
        if (to - from != length) {
            throw new CalculationException(ErrorType.SYNTAX, Math.min(from + length, to));
        }
        if (!isAvailable(command)) {
            // only possible in a user formula whose calculation mode was changed
            throw new CalculationException(ErrorType.SYNTAX, from);
        }
        switch (command) {
            case DEG -> this.angleUnit = AngleUnit.DEGREES;
            case RAD -> this.angleUnit = AngleUnit.RADIANS;
            case GRA -> this.angleUnit = AngleUnit.GRADS;
            case NORM -> this.format = DisplayFormat.NORM;
            case FIX -> this.format = new DisplayFormat(DisplayFormat.Mode.FIX, digit(steps, from + 1));
            case SCI -> {
                final var digit = digit(steps, from + 1);
                this.format = new DisplayFormat(DisplayFormat.Mode.SCI, digit == 0 ? 10 : digit);
            }
            case RND -> {
                this.displayed = round(this.displayed);
                this.answer = this.displayed;
            }
            case MCL -> Arrays.fill(this.constants, BigDecimal.ZERO);
            case SCL -> {
                this.statistics.clear();
                this.lastDatum = null;
            }
            case BIN -> this.radix = Radix.BINARY;
            case OCT -> this.radix = Radix.OCTAL;
            case DEC -> this.radix = Radix.DECIMAL;
            case HEX -> this.radix = Radix.HEXADECIMAL;
            // a user formula is only executed by an input line of its own
            case PROG -> throw new CalculationException(ErrorType.SYNTAX, from);
            default -> throw new IllegalStateException(command.name());
        }
    }

    /// Tells whether a command can be used in the current calculation mode.
    private boolean isAvailable(final Token command) {
        return switch (command) {
            case DEG, RAD, GRA, NORM, FIX, SCI, RND -> this.mode != CalculationMode.BASE_N;
            case BIN, OCT, DEC, HEX -> this.mode == CalculationMode.BASE_N;
            default -> true;
        };
    }

    private static int digit(final List<Step> steps, final int position) throws CalculationException {
        if (steps.get(position) instanceof final Token token && token.kind() == Token.Kind.DIGIT) {
            return token.digit();
        }
        throw new CalculationException(ErrorType.SYNTAX, position);
    }

    /// Rounds a value to the digits of the current display format.
    private BigDecimal round(final BigDecimal value) {
        return Precision.internal(switch (this.format.mode()) {
            case FIX -> value.setScale(this.format.digits(), RoundingMode.HALF_UP);
            case SCI -> Precision.round(value, this.format.digits());
            case NORM -> Precision.round(value, Precision.DISPLAY_DIGITS);
        });
    }

    /// Tells whether there is a last datum to repeat or delete.
    boolean hasDatum() {
        return this.lastDatum != null;
    }

    /// Enters the last datum once more, or deletes it.
    ///
    /// @param delete `true` to delete the datum
    /// @return the x-datum for the lower display
    /// @throws CalculationException if the sums leave the range of numbers
    NumberDisplay repeatDatum(final boolean delete) throws CalculationException {
        final var last = this.lastDatum;
        return enter(delete ? last : new Datum(last.x(), last.y(), BigDecimal.ONE), delete, 0);
    }

    /// Enters a datum into the statistics, or deletes it.
    ///
    /// @param steps  the steps with `x`, `x;n`, `x,y` or `x,y;n`
    /// @param from   index of the first step of the datum
    /// @param to     index after the last step of the datum
    /// @param delete `true` to delete the datum
    /// @return the x-datum for the lower display
    /// @throws CalculationException if the datum cannot be read or the sums leave the range of numbers
    NumberDisplay datum(final List<Step> steps, final int from, final int to, final boolean delete)
            throws CalculationException {
        if (this.mode != CalculationMode.SD && this.mode != CalculationMode.LR) {
            // only possible in a user formula whose calculation mode was changed
            throw new CalculationException(ErrorType.SYNTAX, to);
        }
        return enter(parseDatum(steps, from, to), delete, to);
    }

    private NumberDisplay enter(final Datum datum, final boolean delete, final int position)
            throws CalculationException {
        try {
            this.statistics.add(datum.x(), datum.y(), delete ? datum.frequency().negate() : datum.frequency());
        } catch (final ArithmeticException e) {
            throw new CalculationException(ErrorType.MATH, position);
        }
        this.lastDatum = delete ? null : datum;
        this.displayed = datum.x();
        return Formatter.format(this.displayed, this.format);
    }

    private Datum parseDatum(final List<Step> steps, final int from, final int to) throws CalculationException {
        final var comma = indexOf(Token.COMMA, steps, from, to);
        final var semicolon = indexOf(Token.SEMICOLON, steps, from, to);
        final var xEnd = Math.min(comma, semicolon);
        final var hasComma = comma < to;
        if (this.mode == CalculationMode.LR) {
            if (!hasComma || semicolon < comma) {
                throw new CalculationException(ErrorType.SYNTAX, xEnd);
            }
        } else if (hasComma) {
            throw new CalculationException(ErrorType.SYNTAX, comma);
        }
        final var x = value(steps, from, xEnd);
        final var y = hasComma ? value(steps, comma + 1, semicolon) : BigDecimal.ZERO;
        final var frequency = semicolon < to ? value(steps, semicolon + 1, to) : BigDecimal.ONE;
        return new Datum(x, y, frequency);
    }

    /// Returns the index of a token in a range, or the end of the range.
    private static int indexOf(final Token token, final List<Step> steps, final int from, final int to) {
        final var index = steps.subList(from, to).indexOf(token);
        return index < 0 ? to : from + index;
    }

    /// Returns the settings and memories together with the user formulas.
    Memory memory(final List<UserFormula> formulas) {
        return new Memory(this.angleUnit, this.format, this.mode, this.radix, List.of(this.constants), this.answer,
                this.variables, formulas);
    }

    /// Restores the settings and memories.
    void restore(final Memory memory) {
        this.angleUnit = memory.angleUnit();
        this.format = memory.format();
        this.mode = memory.mode();
        this.radix = memory.radix();
        memory.constants().toArray(this.constants);
        this.answer = memory.answer();
        this.variables.clear();
        this.variables.putAll(memory.variables());
    }
}
