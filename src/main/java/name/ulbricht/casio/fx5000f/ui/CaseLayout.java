package name.ulbricht.casio.fx5000f.ui;

import java.util.ArrayList;
import java.util.List;

import name.ulbricht.casio.fx5000f.engine.Key;
import name.ulbricht.casio.fx5000f.ui.KeySpec.Face;

/// The geometry of the case, measured on a photo of the calculator: one unit is about 0.06 mm, the
/// case is 1206 × 2178 units (72 × 131 mm).
final class CaseLayout {

    /// Width of the case.
    static final double WIDTH = 1206;

    /// Height of the case.
    static final double HEIGHT = 2178;

    /// Lower edge of the black upper part.
    static final double UPPER_PART = 648;

    /// Top left corner of the LCD glass.
    static final double LCD_X = 142;

    /// Top left corner of the LCD glass.
    static final double LCD_Y = 212;

    /// Left edge of the power switch, which sticks out on the left side of the case.
    static final double SWITCH_X = -4;

    /// Top edge of the power switch.
    static final double SWITCH_Y = 780;

    /// Width of the power switch.
    static final double SWITCH_WIDTH = 62;

    /// Height of the power switch; the slider takes its upper half when ON, its lower half when OFF.
    static final double SWITCH_HEIGHT = 300;

    /// Column boundaries of the grid of function keys.
    static final double[] GRID_X = {104, 272, 440, 608, 776, 944, 1112};

    /// Row boundaries of the grid of function keys.
    static final double[] GRID_Y = {685, 845, 1010, 1175, 1340};

    private static final double[] FUNCTION_X = {179, 350, 517, 687, 853, 1022};
    private static final double[] FUNCTION_Y = {763, 928, 1090, 1257};
    private static final double FUNCTION_WIDTH = 118;
    private static final double FUNCTION_HEIGHT = 76;

    private static final double[] NUMBER_X = {200, 402, 605, 809, 1011};
    private static final double[] NUMBER_Y = {1447, 1632, 1817, 2005};
    private static final double NUMBER_WIDTH = 170;
    private static final double NUMBER_HEIGHT = 128;

    /// The keys of the grid, row by row: key, face, label, and the labels above left, above right, below
    /// left and below right in the markup of [KeySpec].
    private static final String[][] FUNCTION_KEYS = {
        {"SHIFT", "ORANGE", "SHIFT", "", "", "", ""},
        {"ALPHA", "RED", "ALPHA", "b:[A]-LOCK", "", "", ""},
        {"PROG", "LIGHT", "Prog", "b:𝕂", "", "", "r:\""},
        {"LEFT", "LIGHT", "⇦", "b:LOOK", "", "", ""},
        {"RIGHT", "LIGHT", "⇨", "b:INS", "", "", ""},
        {"MODE", "LIGHT", "MODE", "", "", "", ""},
        {"COLON", "LIGHT", ":", "b:◢", "r:[SML]", "", ""},
        {"ENG", "LIGHT", "ENG", "b:←", "r:[GREEK]", "g:Not", "g:[xor]"},
        {"SQRT", "LIGHT", "√", "", "r:[A]", "g:Dec", "g:[d]"},
        {"SQUARE", "LIGHT", "x²", "b:Abs", "r:[a]", "g:Hex", "g:[h]"},
        {"LOG", "LIGHT", "log", "b:10ˣ", "r:[n]", "g:Bin", "g:[b]"},
        {"LN", "LIGHT", "ln", "b:eˣ", "r:[CONST]", "g:Oct", "g:[o]"},
        {"RECIPROCAL", "LIGHT", "x⁻¹", "b:x!", "r:α", "g:[A]", "r:A"},
        {"DMS", "LIGHT", "°'\"", "b:←", "r:β", "g:[B]", "r:B"},
        {"HYP", "LIGHT", "hyp", "", "r:γ", "g:[C]", "r:C"},
        {"SIN", "LIGHT", "sin", "b:sin⁻¹", "r:δ", "g:[D]", "r:D"},
        {"COS", "LIGHT", "cos", "b:cos⁻¹", "r:ε", "g:[E]", "r:E"},
        {"TAN", "LIGHT", "tan", "b:tan⁻¹", "r:η", "g:[F]", "r:F"},
        {"NEGATE", "LIGHT", "(−)", "b:=", "r:θ", "g:Neg", "r:G"},
        {"STORE", "LIGHT", "→", "b:⌟", "r:λ", "", "r:H"},
        {"OPEN", "LIGHT", "(", "b:,", "r:μ", "", "r:I"},
        {"CLOSE", "LIGHT", ")", "b:;", "r:ν", "", "r:J"},
        {"POWER", "LIGHT", "xⁿ", "b:xʸ", "r:ρ", "g:and|u:[cl]", "r:K"},
        {"ROOT", "LIGHT", "ˣ√", "b:³√", "r:σ", "g:or|u:[DT]", "r:L"},
    };

    /// The number keys and the keys beside them, row by row, in the same form.
    private static final String[][] NUMBER_KEYS = {
        {"DIGIT_7", "DARK", "7", "r:Nᴀ", "r:τ", "", ""},
        {"DIGIT_8", "DARK", "8", "r:k", "r:φ", "", ""},
        {"DIGIT_9", "DARK", "9", "r:Vm", "r:χ", "", ""},
        {"DEL", "GREY", "DEL", "b:Mcl", "", "", ""},
        {"AC", "GREY", "AC", "", "", "", ""},
        {"DIGIT_4", "DARK", "4", "r:e|u:[A]", "r:ψ M", "", ""},
        {"DIGIT_5", "DARK", "5", "r:me|u:[B]", "r:ω N", "", ""},
        {"DIGIT_6", "DARK", "6", "r:u|u:[r]", "r:Τ O", "", ""},
        {"TIMES", "DARK", "×", "r:ε₀", "r:Δ", "", ""},
        {"DIVIDE", "DARK", "/", "r:μ₀|u:[Scl]", "r:Π", "", ""},
        {"DIGIT_1", "DARK", "1", "r:c|u:[ȳ]|u:[Σy²]", "r:Σ P", "", ""},
        {"DIGIT_2", "DARK", "2", "r:h|u:[yσn]|u:[Σy]", "r:Ω Q", "", ""},
        {"DIGIT_3", "DARK", "3", "r:G|u:[yσn-1]|u:[Σxy]", "r:R", "", ""},
        {"PLUS", "DARK", "+", "r:g|u:[x̂]", "r:S", "", ""},
        {"MINUS", "DARK", "−", "r:R|u:[ŷ]", "r:T", "", ""},
        {"DIGIT_0", "DARK", "0", "b:Rnd|u:[x̄]|u:[Σx²]", "r:U", "", "r:Z"},
        {"POINT", "DARK", "·", "b:Ran#|u:[xσn]|u:[Σx]", "r:V", "", "r:["},
        {"EXP", "DARK", "EXP", "b:π|u:[xσn-1]|u:[n]", "r:W", "", "r:]"},
        {"FMLA", "ORANGE", "FMLA", "", "r:X", "r:SPACE", ""},
        {"EXE", "GREY", "EXE", "b:Ans", "r:Y", "", ""},
    };

    /// All keys.
    static final List<KeySpec> KEYS = keys();

    private CaseLayout() {
    }

    private static List<KeySpec> keys() {
        final var keys = new ArrayList<KeySpec>();
        for (var i = 0; i < FUNCTION_KEYS.length; i++) {
            keys.add(spec(FUNCTION_KEYS[i], FUNCTION_X[i % FUNCTION_X.length], FUNCTION_Y[i / FUNCTION_X.length],
                    FUNCTION_WIDTH, FUNCTION_HEIGHT));
        }
        for (var i = 0; i < NUMBER_KEYS.length; i++) {
            keys.add(spec(NUMBER_KEYS[i], NUMBER_X[i % NUMBER_X.length], NUMBER_Y[i / NUMBER_X.length],
                    NUMBER_WIDTH, NUMBER_HEIGHT));
        }
        return List.copyOf(keys);
    }

    private static KeySpec spec(final String[] texts, final double x, final double y, final double width,
            final double height) {
        return new KeySpec(Key.valueOf(texts[0]), x, y, width, height, Face.valueOf(texts[1]), texts[2], texts[3],
                texts[4], texts[5], texts[6]);
    }

    /// Returns the key at a point of the case.
    ///
    /// @return the key, or `null` if there is none
    static KeySpec keyAt(final double x, final double y) {
        for (final var key : KEYS) {
            if (key.contains(x, y)) {
                return key;
            }
        }
        return null;
    }

    /// Tells whether a point lies on the power switch.
    static boolean onSwitch(final double x, final double y) {
        return x >= SWITCH_X && x <= SWITCH_X + SWITCH_WIDTH + 20 && y >= SWITCH_Y && y <= SWITCH_Y + SWITCH_HEIGHT;
    }

    /// Returns the layout of a key.
    static KeySpec spec(final Key key) {
        return KEYS.stream().filter(spec -> spec.key() == key).findFirst().orElseThrow();
    }
}
