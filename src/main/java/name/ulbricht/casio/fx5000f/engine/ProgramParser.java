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
            .filter(ProgramParser::isAllowed)
            .sorted(Comparator.comparingInt((Token token) -> token.text().length()).reversed())
            .toList();

    private static final Map<String, Token> CONSTANTS = Map.ofEntries(
            Map.entry("c", Token.LIGHT_SPEED), Map.entry("h", Token.PLANCK), Map.entry("G", Token.GRAVITATION),
            Map.entry("e", Token.ELEMENTARY_CHARGE), Map.entry("me", Token.ELECTRON_MASS),
            Map.entry("u", Token.ATOMIC_MASS), Map.entry("NA", Token.AVOGADRO), Map.entry("k", Token.BOLTZMANN),
            Map.entry("Vm", Token.MOLAR_VOLUME), Map.entry("g", Token.FREE_FALL), Map.entry("R", Token.GAS_CONSTANT),
            Map.entry("ε0", Token.PERMITTIVITY), Map.entry("μ0", Token.PERMEABILITY));

    private final String text;
    private final List<Step> steps = new ArrayList<>();
    private int position;

    private ProgramParser(final String text) {
        this.text = text;
    }

    /// Tells whether a token is written in formulas by its text: not the digit tokens written as
    /// digits, not the tokens whose text is ambiguous, and no constants (written in braces).
    private static boolean isAllowed(final Token token) {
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
        return new ProgramParser(normalize(formula)).run();
    }

    private List<Step> run() {
        while (this.position < this.text.length()) {
            this.steps.add(next());
        }
        return List.copyOf(this.steps);
    }

    /// Reads the step at the current position.
    private Step next() {
        final var c = this.text.charAt(this.position);
        if (c == '{') {
            return constant();
        }
        if (c == '-' && expectsOperand()) {
            this.position++;
            return Token.NEGATE;
        }
        final var token = token();
        if (token != null) {
            this.position += token.text().length();
            return token;
        }
        if (Character.isLetter(c)) {
            return letter();
        }
        throw new IllegalArgumentException("Unexpected '" + c + "' at " + this.position + " in " + this.text);
    }

    /// Reads a scientific constant in braces.
    private Token constant() {
        final var end = this.text.indexOf('}', this.position);
        final var constant = end < 0 ? null : CONSTANTS.get(this.text.substring(this.position + 1, end));
        if (constant == null) {
            throw new IllegalArgumentException("Unknown constant at " + this.position + " in " + this.text);
        }
        this.position = end + 1;
        return constant;
    }

    /// Reads a letter; subscript letters and small capitals belong to the letter before them (Uₚ, iᴄ).
    private Letter letter() {
        final var start = this.position++;
        while (this.position < this.text.length() && isAttached(this.text.charAt(this.position))) {
            this.position++;
        }
        return new Letter(this.text.substring(start, this.position));
    }

    /// Returns the longest token whose text starts at the current position, or `null`.
    private Token token() {
        for (final var token : TOKENS) {
            if (this.text.startsWith(token.text(), this.position)) {
                return token;
            }
        }
        return null;
    }

    /// Tells whether a character is a subscript letter or small capital that is part of a name.
    private static boolean isAttached(final char c) {
        return Characters.isIndex(c) || (c >= 'ᵢ' && c <= 'ᵪ');
    }

    private boolean expectsOperand() {
        if (this.steps.isEmpty()) {
            return true;
        }
        return this.steps.getLast() instanceof final Token token && switch (token.kind()) {
            case BINARY, OPEN, PREFIX, EQUALS, SEPARATOR, STORE -> true;
            default -> false;
        };
    }
}
