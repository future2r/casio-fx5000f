package name.ulbricht.casio.fx5000f.ui;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Set;

import name.ulbricht.casio.fx5000f.engine.Indicator;
import name.ulbricht.casio.fx5000f.engine.Key;

import org.junit.jupiter.api.Test;

/// Operating the view; see [ScreenshotTest] for its look.
class CalculatorViewTest {

    @Test
    void onlyCursorKeysRepeat() {
        assertTrue(CalculatorView.repeats(Key.LEFT, Set.of(Indicator.DEGREES)));
        assertTrue(CalculatorView.repeats(Key.RIGHT, Set.of()));
        // LOOK and INS
        assertFalse(CalculatorView.repeats(Key.LEFT, Set.of(Indicator.SHIFT)));
        assertFalse(CalculatorView.repeats(Key.DEL, Set.of()));
    }
}
