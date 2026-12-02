package name.ulbricht.casio.fx5000f.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.TreeSet;

import name.ulbricht.casio.fx5000f.engine.BuiltInFormula;
import name.ulbricht.casio.fx5000f.engine.FormulaLibrary;
import name.ulbricht.casio.fx5000f.engine.Step;
import name.ulbricht.casio.fx5000f.engine.Token;

import org.junit.jupiter.api.Test;

/// The dot matrix font has a character for everything the upper display and the variable field show.
class DotFontTest {

    @Test
    void everyDisplayedCharacterHasAGlyph() {
        final var text = new StringBuilder("0123456789 ?=◀←→■_");
        for (final var token : Token.values()) {
            text.append(token.text());
        }
        for (final var error : name.ulbricht.casio.fx5000f.engine.ErrorType.values()) {
            text.append(error.message());
        }
        for (final var formula : FormulaLibrary.formulas()) {
            for (final BuiltInFormula.Part part : formula.parts()) {
                part.display().stream().map(Step::text).forEach(text::append);
                part.program().stream().map(Step::text).forEach(text::append);
            }
        }
        final var missing = new TreeSet<String>();
        text.codePoints().filter(c -> !DotFont.has((char) c)).forEach(c -> missing.add(Character.toString(c)));
        assertEquals(new TreeSet<String>(), missing);
    }
}
