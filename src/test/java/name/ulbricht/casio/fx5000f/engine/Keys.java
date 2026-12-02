package name.ulbricht.casio.fx5000f.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/// Translates key sequences written like in the owner's manual into keys, for example
/// `100 ÷ 6 EXE` or `SHIFT sin 0.5 EXE`. Numbers stand for their digit and point keys; the cursor
/// keys are written `◀` and `▶`, the store key `→`, and `[M]` is the key with the letter M.
final class Keys {

    private static final Map<String, Key> NAMES = Map.ofEntries(
            Map.entry("SHIFT", Key.SHIFT), Map.entry("ALPHA", Key.ALPHA), Map.entry("Prog", Key.PROG),
            Map.entry("◀", Key.LEFT), Map.entry("▶", Key.RIGHT), Map.entry("MODE", Key.MODE),
            Map.entry(":", Key.COLON), Map.entry("ENG", Key.ENG), Map.entry("√", Key.SQRT),
            Map.entry("x²", Key.SQUARE), Map.entry("log", Key.LOG), Map.entry("ln", Key.LN),
            Map.entry("x⁻¹", Key.RECIPROCAL), Map.entry("°'\"", Key.DMS), Map.entry("hyp", Key.HYP),
            Map.entry("sin", Key.SIN), Map.entry("cos", Key.COS), Map.entry("tan", Key.TAN),
            Map.entry("(-)", Key.NEGATE), Map.entry("→", Key.STORE), Map.entry("(", Key.OPEN),
            Map.entry(")", Key.CLOSE), Map.entry("xⁿ", Key.POWER), Map.entry("ˣ√", Key.ROOT),
            Map.entry("DEL", Key.DEL), Map.entry("AC", Key.AC), Map.entry("×", Key.TIMES),
            Map.entry("÷", Key.DIVIDE), Map.entry("+", Key.PLUS), Map.entry("-", Key.MINUS),
            Map.entry("EXP", Key.EXP), Map.entry("FMLA", Key.FMLA), Map.entry("EXE", Key.EXE),
            // labels of the Base-n, SD and LR modes
            Map.entry("Bin", Key.LOG), Map.entry("Oct", Key.LN), Map.entry("Dec", Key.SQRT),
            Map.entry("Hex", Key.SQUARE), Map.entry("Neg", Key.NEGATE), Map.entry("Not", Key.ENG),
            Map.entry("and", Key.POWER),
            Map.entry("or", Key.ROOT), Map.entry("DT", Key.ROOT), Map.entry("Cl", Key.POWER),
            Map.entry("A", Key.RECIPROCAL), Map.entry("B", Key.DMS), Map.entry("C", Key.HYP), Map.entry("D", Key.SIN),
            Map.entry("E", Key.COS), Map.entry("F", Key.TAN));

    private Keys() {
    }

    /// Parses a key sequence.
    ///
    /// @param sequence key names and numbers separated by spaces
    /// @return the keys
    static List<Key> parse(final String sequence) {
        final var keys = new ArrayList<Key>();
        for (final var word : sequence.trim().split("\\s+")) {
            final var key = NAMES.get(word);
            if (key != null) {
                keys.add(key);
            } else if (word.matches("\\[[A-Z]]")) {
                keys.add(letterKey(word.charAt(1)));
            } else if (word.matches("[0-9.]+")) {
                for (final var c : word.toCharArray()) {
                    keys.add(c == '.' ? Key.POINT : Key.digit(c - '0'));
                }
            } else {
                throw new IllegalArgumentException("Unknown key: " + word);
            }
        }
        return keys;
    }

    /// Returns the key that carries a letter.
    private static Key letterKey(final char letter) {
        for (final var key : Key.values()) {
            if (Characters.letter(key) == letter) {
                return key;
            }
        }
        throw new IllegalArgumentException("No key for " + letter);
    }

    /// Presses the keys of a sequence.
    ///
    /// @param calculator the calculator
    /// @param sequence   the key sequence
    static void press(final Calculator calculator, final String sequence) {
        parse(sequence).forEach(calculator::press);
    }
}
