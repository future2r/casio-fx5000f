package name.ulbricht.casio.fx5000f.ui;

import java.util.List;
import java.util.Map;

import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

import name.ulbricht.casio.fx5000f.engine.Characters;
import name.ulbricht.casio.fx5000f.engine.Key;

/// Maps the keys of the PC keyboard to calculator keys. Typed characters are mapped by their character,
/// so the mapping does not depend on the keyboard layout; keys without a character by their key code.
final class KeyboardShortcuts {

    private static final Map<Character, List<Key>> CHARACTERS = Map.ofEntries(
            Map.entry('.', List.of(Key.POINT)), Map.entry(',', List.of(Key.POINT)),
            Map.entry('+', List.of(Key.PLUS)), Map.entry('-', List.of(Key.MINUS)),
            Map.entry('*', List.of(Key.TIMES)), Map.entry('/', List.of(Key.DIVIDE)),
            Map.entry('(', List.of(Key.OPEN)), Map.entry(')', List.of(Key.CLOSE)),
            Map.entry('^', List.of(Key.SHIFT, Key.POWER)), Map.entry('e', List.of(Key.EXP)),
            Map.entry('p', List.of(Key.SHIFT, Key.EXP)), Map.entry('s', List.of(Key.SIN)),
            Map.entry('c', List.of(Key.COS)), Map.entry('t', List.of(Key.TAN)),
            Map.entry('l', List.of(Key.LOG)), Map.entry('n', List.of(Key.LN)),
            Map.entry('r', List.of(Key.SQRT)), Map.entry('q', List.of(Key.SQUARE)),
            Map.entry('i', List.of(Key.RECIPROCAL)), Map.entry('!', List.of(Key.SHIFT, Key.RECIPROCAL)),
            Map.entry('h', List.of(Key.HYP)), Map.entry(':', List.of(Key.COLON)),
            Map.entry('>', List.of(Key.STORE)), Map.entry('~', List.of(Key.NEGATE)),
            Map.entry('k', List.of(Key.SHIFT, Key.PROG)), Map.entry('a', List.of(Key.SHIFT, Key.EXE)),
            Map.entry('m', List.of(Key.MODE)), Map.entry('f', List.of(Key.FMLA)),
            Map.entry('=', List.of(Key.SHIFT, Key.NEGATE)));

    private static final Map<KeyCode, List<Key>> CODES = Map.ofEntries(
            Map.entry(KeyCode.ENTER, List.of(Key.EXE)), Map.entry(KeyCode.BACK_SPACE, List.of(Key.DEL)),
            Map.entry(KeyCode.DELETE, List.of(Key.DEL)), Map.entry(KeyCode.ESCAPE, List.of(Key.AC)),
            Map.entry(KeyCode.LEFT, List.of(Key.LEFT)), Map.entry(KeyCode.RIGHT, List.of(Key.RIGHT)),
            Map.entry(KeyCode.INSERT, List.of(Key.SHIFT, Key.RIGHT)), Map.entry(KeyCode.F1, List.of(Key.SHIFT)),
            Map.entry(KeyCode.F2, List.of(Key.ALPHA)), Map.entry(KeyCode.F3, List.of(Key.MODE)),
            Map.entry(KeyCode.F4, List.of(Key.HYP)));

    private KeyboardShortcuts() {
    }

    /// Returns the calculator keys for a key pressed on the PC keyboard.
    ///
    /// @param event a key pressed event
    /// @return the keys, empty if the key has no meaning
    static List<Key> pressed(final KeyEvent event) {
        if (event.isControlDown() || event.isAltDown() || event.isMetaDown()) {
            return List.of();
        }
        return CODES.getOrDefault(event.getCode(), List.of());
    }

    /// Returns the calculator keys for a character typed on the PC keyboard.
    ///
    /// @param event a key typed event
    /// @return the keys, empty if the character has no meaning
    static List<Key> typed(final KeyEvent event) {
        final var text = event.getCharacter();
        if (text.length() != 1 || event.isControlDown() || event.isAltDown() || event.isMetaDown()) {
            return List.of();
        }
        final var c = text.charAt(0);
        if (c >= '0' && c <= '9') {
            return List.of(Key.digit(c - '0'));
        }
        if (c >= 'A' && c <= 'Z') {
            // capitals are entered with ALPHA and the key carrying the letter
            for (final var key : Key.values()) {
                if (Characters.letter(key) == c) {
                    return List.of(Key.ALPHA, key);
                }
            }
        }
        return CHARACTERS.getOrDefault(c, List.of());
    }
}
