package name.ulbricht.casio.fx5000f;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;
import java.util.stream.Collectors;

import name.ulbricht.casio.fx5000f.engine.AngleUnit;
import name.ulbricht.casio.fx5000f.engine.CalculationMode;
import name.ulbricht.casio.fx5000f.engine.DisplayFormat;
import name.ulbricht.casio.fx5000f.engine.Memory;
import name.ulbricht.casio.fx5000f.engine.Radix;
import name.ulbricht.casio.fx5000f.engine.Step;
import name.ulbricht.casio.fx5000f.engine.StepCodec;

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
        final var format = parse(() -> {
            final var mode = DisplayFormat.Mode.valueOf(this.preferences.get(FORMAT, ""));
            final var digits = this.preferences.getInt(DIGITS, 0);
            final var valid = switch (mode) {
                case NORM -> true;
                case FIX -> digits >= 0 && digits <= 9;
                case SCI -> digits >= 1 && digits <= 10;
            };
            return valid ? new DisplayFormat(mode, mode == DisplayFormat.Mode.NORM ? 0 : digits) : cleared.format();
        }, cleared.format());
        final var constants = new ArrayList<BigDecimal>();
        for (var i = 0; i < Memory.CONSTANTS; i++) {
            constants.add(number(CONSTANT + i, cleared.constants().get(i)));
        }
        final var variables = new HashMap<String, BigDecimal>();
        for (final var entry : this.preferences.get(VARIABLES, "").split(";")) {
            final var separator = entry.indexOf('=');
            if (separator > 0) {
                final var value = parse(() -> new BigDecimal(entry.substring(separator + 1)), null);
                if (value != null) {
                    variables.put(entry.substring(0, separator), value);
                }
            }
        }
        final var formulas = new ArrayList<List<Step>>();
        for (var i = 0; i < Memory.FORMULAS; i++) {
            final var key = FORMULA + i;
            formulas.add(parse(() -> StepCodec.decode(this.preferences.get(key, "")), List.of()));
        }
        if (formulas.stream().mapToInt(List::size).sum() > Memory.FORMULA_STEPS) {
            formulas.replaceAll(_ -> List.of());
        }
        final var mode = parse(() -> CalculationMode.valueOf(this.preferences.get(MODE, "")), cleared.mode());
        final var radix = parse(() -> Radix.valueOf(this.preferences.get(RADIX, "")), cleared.radix());
        return new Memory(angleUnit, format, mode, radix, constants, number(ANSWER, cleared.answer()), variables,
                formulas);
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
        this.preferences.put(VARIABLES, memory.variables().entrySet().stream().sorted(Map.Entry.comparingByKey())
                .map(entry -> entry.getKey() + "=" + entry.getValue()).collect(Collectors.joining(";")));
        for (var i = 0; i < Memory.FORMULAS; i++) {
            this.preferences.put(FORMULA + i, StepCodec.encode(memory.formulas().get(i)));
        }
        try {
            this.preferences.flush();
        } catch (final BackingStoreException e) {
            System.getLogger(PermanentMemory.class.getName())
                    .log(System.Logger.Level.WARNING, "Cannot save the calculator memory", e);
        }
    }

    private BigDecimal number(final String key, final BigDecimal fallback) {
        return parse(() -> new BigDecimal(this.preferences.get(key, "")), fallback);
    }

    /// Reads a value that may fail to parse.
    @FunctionalInterface
    private interface Parser<T> {
        T parse();
    }

    private static <T> T parse(final Parser<T> parser, final T fallback) {
        try {
            return parser.parse();
        } catch (IllegalArgumentException _) {
            // NumberFormatException included
            return fallback;
        }
    }
}
