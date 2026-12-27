package name.ulbricht.casio.fx5000f.ui;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import java.util.Set;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import name.ulbricht.casio.fx5000f.engine.Indicator;
import name.ulbricht.casio.fx5000f.engine.Key;

import org.junit.jupiter.api.Test;

/// The mapping of the PC keyboard.
class KeyboardShortcutsTest {

    private static List<Key> typed(final String character, final Indicator... active) {
        return typed(character, false, false, active);
    }

    private static List<Key> typedWithControl(final String character) {
        return typed(character, true, false);
    }

    private static List<Key> typedWithAlt(final String character) {
        return typed(character, false, true);
    }

    /// Types a character with AltGr, which JavaFX reports as control and alt.
    private static List<Key> typedWithAltGr(final String character) {
        return typed(character, true, true);
    }

    private static List<Key> typed(final String character, final boolean control, final boolean alt,
            final Indicator... active) {
        return KeyboardShortcuts.typed(
                new KeyEvent(KeyEvent.KEY_TYPED, character, "", KeyCode.UNDEFINED, false, control, alt, false),
                Set.of(active));
    }

    private static List<Key> pressed(final KeyCode code, final Indicator... active) {
        return pressed(code, false, active);
    }

    private static List<Key> pressedWithControl(final KeyCode code) {
        return pressed(code, true);
    }

    private static List<Key> pressed(final KeyCode code, final boolean control, final Indicator... active) {
        return KeyboardShortcuts.pressed(new KeyEvent(KeyEvent.KEY_PRESSED, "", "", code, false, control, false,
                false), Set.of(active));
    }

    @Test
    void charactersEnterDigitsAndOperators() {
        assertEquals(List.of(Key.DIGIT_7), typed("7"));
        assertEquals(List.of(Key.POINT), typed(","));
        assertEquals(List.of(Key.TIMES), typed("*"));
        assertEquals(List.of(Key.DIVIDE), typed("/"));
        assertEquals(List.of(Key.SHIFT, Key.POWER), typed("^"));
        assertEquals(List.of(Key.SHIFT, Key.EXP), typed("p"));
        assertEquals(List.of(Key.ALPHA, Key.DIGIT_7), typed("M"));
        assertEquals(List.of(Key.SHIFT, Key.NEGATE), typed("="));
        assertEquals(List.of(Key.ALPHA, Key.PROG), typed("\""));
        assertEquals(List.of(Key.ALPHA, Key.POINT), typedWithAltGr("["));
        assertEquals(List.of(), typed("€"));
    }

    @Test
    void charactersWithModifiers() {
        assertEquals(List.of(Key.NEGATE), typedWithAltGr("~"));
        assertEquals(List.of(), typedWithControl("m"));
        assertEquals(List.of(), typedWithAlt("m"));
    }

    @Test
    void capitalsWhileTheCalculatorWaitsForALetter() {
        assertEquals(List.of(Key.DIGIT_7), typed("M", Indicator.ALPHA));
        assertEquals(List.of(Key.DIGIT_7), typed("7", Indicator.ALPHA));
    }

    @Test
    void charactersWhileShiftIsActive() {
        assertEquals(List.of(Key.POWER), typed("^", Indicator.SHIFT));
        assertEquals(List.of(Key.PLUS), typed("+", Indicator.SHIFT));
        assertEquals(List.of(Key.RIGHT), pressed(KeyCode.INSERT, Indicator.SHIFT));
        assertEquals(List.of(Key.SHIFT), pressed(KeyCode.F1, Indicator.SHIFT));
    }

    @Test
    void specialKeys() {
        assertEquals(List.of(Key.EXE), pressed(KeyCode.ENTER));
        assertEquals(List.of(Key.AC), pressed(KeyCode.ESCAPE));
        assertEquals(List.of(Key.DEL), pressed(KeyCode.BACK_SPACE));
        assertEquals(List.of(Key.SHIFT, Key.RIGHT), pressed(KeyCode.INSERT));
        assertEquals(List.of(), pressedWithControl(KeyCode.ENTER));
        assertEquals(List.of(), pressed(KeyCode.A));
    }
}
