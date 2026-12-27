package name.ulbricht.casio.fx5000f;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;
import java.util.stream.Collectors;

import name.ulbricht.casio.fx5000f.engine.AngleUnit;
import name.ulbricht.casio.fx5000f.engine.CalculationMode;
import name.ulbricht.casio.fx5000f.engine.DisplayFormat;
import name.ulbricht.casio.fx5000f.engine.Memory;
import name.ulbricht.casio.fx5000f.engine.Radix;
import name.ulbricht.casio.fx5000f.engine.StepCodec;
import name.ulbricht.casio.fx5000f.engine.UserFormula;

/// Keeps the calculator's [Memory] between runs in the user preferences, node
/// `name/ulbricht/casio-fx5000f`, like the battery-backed memory of the original.
final class PermanentMemory {

    private static final String NODE = "name/ulbricht/casio-fx5000f";
    private static final String ANGLE_UNIT = "angleUnit";
    private static final String FORMAT = "format";
    private static final String DIGITS = "digits";
    private static final String CONSTANT = "K";
    private static final String ANSWER = "answer";
    private static final String VARIABLES = "variables";
    private static final String FORMULA = "P";
    private static final String MODE = "mode";
    private static final String RADIX = "radix";

    private final Preferences preferences;

    /// Uses the preferences node of the application.
    PermanentMemory() {
        this(Preferences.userRoot().node(NODE));
    }

    /// Uses the given preferences node.
    PermanentMemory(final Preferences preferences) {
        this.preferences = preferences;
    }

    /// Reads the memory; missing or unreadable values are taken from [Memory#CLEARED].
    Memory load() {
        final var cleared = Memory.CLEARED;
        final var angleUnit = parse(() -> AngleUnit.valueOf(this.preferences.get(ANGLE_UNIT, "")),
                cleared.angleUnit());
        final var format = parse(this::loadFormat, cleared.format());
        final var mode = parse(() -> CalculationMode.valueOf(this.preferences.get(MODE, "")), cleared.mode());
        final var radix = parse(() -> Radix.valueOf(this.preferences.get(RADIX, "")), cleared.radix());
        return new Memory(angleUnit, format, mode, radix, loadConstants(), number(ANSWER, cleared.answer()),
                loadVariables(), loadFormulas());
    }

    private DisplayFormat loadFormat() {
        final var mode = DisplayFormat.Mode.valueOf(this.preferences.get(FORMAT, ""));
        final var digits = this.preferences.getInt(DIGITS, 0);
        final var validDigits = switch (mode) {
            case NORM -> digits == 0;
            case FIX -> digits >= 0 && digits <= 9;
            case SCI -> digits >= 1 && digits <= 10;
        };
        return validDigits ? new DisplayFormat(mode, digits) : DisplayFormat.NORM;
    }

    private List<BigDecimal> loadConstants() {
        final var constants = new ArrayList<BigDecimal>();
        for (var i = 0; i < Memory.CONSTANTS; i++) {
            constants.add(number(CONSTANT + i, Memory.CLEARED.constants().get(i)));
        }
        return constants;
    }

    private Map<String, BigDecimal> loadVariables() {
        final var variables = new HashMap<String, BigDecimal>();
        for (final var entry : text(VARIABLES).split(";")) {
            final var separator = entry.indexOf('=');
            if (separator > 0) {
                final var value = parse(() -> new BigDecimal(entry.substring(separator + 1)), null);
                if (value != null) {
                    variables.put(entry.substring(0, separator), value);
                }
            }
        }
        return variables;
    }

    /// Reads the user formulas; if they do not fit into the memory together, all are dropped.
    private List<UserFormula> loadFormulas() {
        final var formulas = new ArrayList<UserFormula>();
        for (var i = 0; i < Memory.FORMULAS; i++) {
            final var key = FORMULA + i;
            formulas.add(parse(() -> formula(text(key)), UserFormula.FREE));
        }
        final var steps = formulas.stream().mapToInt(UserFormula::size).sum();
        return steps > Memory.FORMULA_STEPS ? Memory.CLEARED.formulas() : formulas;
    }

    /// Writes the memory.
    void save(final Memory memory) {
        this.preferences.put(ANGLE_UNIT, memory.angleUnit().name());
        this.preferences.put(MODE, memory.mode().name());
        this.preferences.put(RADIX, memory.radix().name());
        this.preferences.put(FORMAT, memory.format().mode().name());
        this.preferences.putInt(DIGITS, memory.format().digits());
        for (var i = 0; i < Memory.CONSTANTS; i++) {
            this.preferences.put(CONSTANT + i, memory.constants().get(i).toString());
        }
        this.preferences.put(ANSWER, memory.answer().toString());
        text(VARIABLES, memory.variables().entrySet().stream().sorted(Map.Entry.comparingByKey())
                .map(entry -> entry.getKey() + "=" + entry.getValue()).collect(Collectors.joining(";")));
        for (var i = 0; i < Memory.FORMULAS; i++) {
            final var formula = memory.formulas().get(i);
            text(FORMULA + i, formula.isFree() ? "" : formula.mode() + " " + StepCodec.encode(formula.steps()));
        }
        try {
            this.preferences.flush();
        } catch (final BackingStoreException e) {
            System.getLogger(PermanentMemory.class.getName())
                    .log(System.Logger.Level.WARNING, "Cannot save the calculator memory", e);
        }
    }

    /// Reads a user formula: the name of its calculation mode, a space and its steps.
    private static UserFormula formula(final String text) {
        final var end = text.indexOf(' ');
        return end < 0 ? UserFormula.FREE : new UserFormula(CalculationMode.valueOf(text.substring(0, end)),
                StepCodec.decode(text.substring(end + 1)));
    }

    /// Writes a text of any length. A preference holds a limited number of characters: what does not fit
    /// follows under the key with the suffixes `.1`, `.2` and so on.
    private void text(final String key, final String value) {
        var part = 0;
        for (var i = 0; i == 0 || i < value.length(); i += Preferences.MAX_VALUE_LENGTH) {
            this.preferences.put(partKey(key, part),
                    value.substring(i, Math.min(value.length(), i + Preferences.MAX_VALUE_LENGTH)));
            part++;
        }
        while (this.preferences.get(partKey(key, part), null) != null) {
            this.preferences.remove(partKey(key, part));
            part++;
        }
    }

    /// Reads a text written by [#text(String, String)]; the empty string if there is none.
    private String text(final String key) {
        final var text = new StringBuilder(this.preferences.get(key, ""));
        for (var part = 1; this.preferences.get(partKey(key, part), null) != null; part++) {
            text.append(this.preferences.get(partKey(key, part), ""));
        }
        return text.toString();
    }

    private static String partKey(final String key, final int part) {
        return part == 0 ? key : key + "." + part;
    }

    private BigDecimal number(final String key, final BigDecimal fallback) {
        return parse(() -> new BigDecimal(this.preferences.get(key, "")), fallback);
    }

    /// Returns a parsed value, or the fallback if it cannot be parsed.
    private static <T> T parse(final Supplier<T> parser, final T fallback) {
        try {
            return parser.get();
        } catch (IllegalArgumentException _) {
            // NumberFormatException included
            return fallback;
        }
    }
}
