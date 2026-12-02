package name.ulbricht.casio.fx5000f.engine;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/// Writes formula steps as text and reads them back, for keeping user formulas between runs: tokens
/// by their name, letters as `L:` followed by the letter, separated by single spaces.
public final class StepCodec {

    private static final String LETTER = "L:";

    private StepCodec() {
    }

    /// Writes steps as text.
    ///
    /// @param steps the steps; values taken over from a result cannot be written
    /// @return the text
    /// @throws IllegalArgumentException if a step cannot be written
    public static String encode(final List<Step> steps) {
        return steps.stream().map(step -> switch (step) {
            case final Token token -> token.name();
            case final Letter letter -> LETTER + letter.symbol();
            case final Literal literal -> throw new IllegalArgumentException("Cannot write " + literal);
        }).collect(Collectors.joining(" "));
    }

    /// Reads steps written by [#encode(List)].
    ///
    /// @param text the text
    /// @return the steps
    /// @throws IllegalArgumentException if the text contains something that is no step
    public static List<Step> decode(final String text) {
        final var steps = new ArrayList<Step>();
        if (text.isBlank()) {
            return steps;
        }
        for (final var part : text.split(" ")) {
            if (part.startsWith(LETTER) && part.length() > LETTER.length()) {
                steps.add(new Letter(part.substring(LETTER.length())));
            } else {
                steps.add(Token.valueOf(part));
            }
        }
        return steps;
    }
}
