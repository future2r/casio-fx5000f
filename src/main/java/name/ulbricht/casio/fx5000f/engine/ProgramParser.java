package name.ulbricht.casio.fx5000f.engine;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

/// Parses a formula written in the characters the calculator shows, such as `S=√(s(s-a)(s-b)(s-c))`,
/// into input steps. Scientific constants are written in braces (`{g}`), variable indices as
/// subscript digits (`v₂`), functions with their trailing space (`sin A`); a `-` where an operand
/// is expected is the negative sign.
final class ProgramParser {

    /// Texts of the tokens that may appear in a formula, longest first.
    private static final List<Token> TOKENS = List.of(Token.values()).stream()
            .filter(ProgramParser::allowed)
            .sorted(Comparator.comparingInt((Token token) -> token.text().length()).reversed())
            .toList();

    private static final Map<String, Token> CONSTANTS = Map.ofEntries(
            Map.entry("c", Token.LIGHT_SPEED), Map.entry("h", Token.PLANCK), Map.entry("G", Token.GRAVITATION),
            Map.entry("e", Token.ELEMENTARY_CHARGE), Map.entry("me", Token.ELECTRON_MASS),
            Map.entry("u", Token.ATOMIC_MASS), Map.entry("NA", Token.AVOGADRO), Map.entry("k", Token.BOLTZMANN),
            Map.entry("Vm", Token.MOLAR_VOLUME), Map.entry("g", Token.FREE_FALL), Map.entry("R", Token.GAS_CONSTANT),
            Map.entry("ε0", Token.PERMITTIVITY), Map.entry("μ0", Token.PERMEABILITY));

    private ProgramParser() {
    }

    /// Tells whether a token is written in formulas by its text: not the digit tokens written as
    /// digits, not the tokens whose text is ambiguous, and no constants (written in braces).
    private static boolean allowed(final Token token) {
        return switch (token) {
            case EXP, DMS, UNIT_DEGREES, CONSTANT_MEMORY, NEGATE, SUPERSCRIPT_2, MEAN_X, POPULATION_DEVIATION_X,
                 SAMPLE_DEVIATION_X, MEAN_Y, POPULATION_DEVIATION_Y, SAMPLE_DEVIATION_Y, REGRESSION_A, REGRESSION_B,
                 CORRELATION, ESTIMATE_X, ESTIMATE_Y -> false;
            default -> token.constant() == null && switch (token.kind()) {
                case COMMAND, DATA, HEX_DIGIT, RADIX, BASE_N -> false;
                default -> true;
            };
        };
    }

    /// Replaces the usual notation of the superscript -1 (`⁻¹`), of the power of e (`e^`) and of the
    /// power (`^`, except in `10^`) by the characters the display shows: one character U+E000 for
    /// the -1, one character U+E001 (a bold e) for the power of e, and `xʸ` for the power.
    ///
    /// @param text a formula or display text
    /// @return the text in the characters of the display
    static String normalize(final String text) {
        return text.replace("⁻¹", "").replace("e^", "").replaceAll("(?<!10)\\^", "xʸ");
    }

    /// Parses a formula.
    ///
    /// @param formula the formula
    /// @return the steps
    /// @throws IllegalArgumentException if the text contains something that is no step
    static List<Step> parse(final String formula) {
        final var text = normalize(formula);
        final var steps = new ArrayList<Step>();
        var i = 0;
        while (i < text.length()) {
            final var c = text.charAt(i);
            if (c == '{') {
                final var end = text.indexOf('}', i);
                final var constant = end < 0 ? null : CONSTANTS.get(text.substring(i + 1, end));
                if (constant == null) {
                    throw new IllegalArgumentException("Unknown constant at " + i + " in " + text);
                }
                steps.add(constant);
                i = end + 1;
            } else if (c == '-' && expectsOperand(steps)) {
                steps.add(Token.NEGATE);
                i++;
            } else {
                final var token = token(text, i);
                if (token != null) {
                    steps.add(token);
                    i += token.text().length();
                } else if (Character.isLetter(c)) {
                    // subscript letters and small capitals belong to the letter before them (Uₚ, iᴄ)
                    var end = i + 1;
                    while (end < text.length() && attached(text.charAt(end))) {
                        end++;
                    }
                    steps.add(new Letter(text.substring(i, end)));
                    i = end;
                } else {
                    throw new IllegalArgumentException("Unexpected '" + c + "' at " + i + " in " + text);
                }
            }
        }
        return List.copyOf(steps);
    }

    /// Returns the longest token whose text starts at a position, or `null`.
    private static Token token(final String text, final int i) {
        for (final var token : TOKENS) {
            if (text.startsWith(token.text(), i)) {
                return token;
            }
        }
        return null;
    }

    /// Tells whether a character is a subscript letter or small capital that is part of a name.
    private static boolean attached(final char c) {
        return Characters.isIndex(c) || (c >= 'ᵢ' && c <= 'ᵪ');
    }

    private static boolean expectsOperand(final List<Step> steps) {
        if (steps.isEmpty()) {
            return true;
        }
        return steps.getLast() instanceof final Token token && switch (token.kind()) {
            case BINARY, OPEN, PREFIX, EQUALS, SEPARATOR, STORE -> true;
            default -> false;
        };
    }
}
