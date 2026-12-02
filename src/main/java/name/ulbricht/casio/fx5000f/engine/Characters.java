package name.ulbricht.casio.fx5000f.engine;

import java.util.EnumMap;
import java.util.Map;

/// The characters entered with `ALPHA`: the letters printed in red at the lower right of the keys,
/// the Greek letters at their upper right (`ALPHA GREEK`), and the letters written small after a
/// variable name as its index (`ALPHA A` for capitals, `ALPHA a` for lower case letters).
public final class Characters {

    /// Capitals of the index letters A to Z, `0` where no character exists.
    private static final String SMALL_CAPITALS = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘ\0ʀꜱᴛᴜᴠᴡ\0ʏᴢ";

    /// Lower case index letters a to z, `0` where no character exists.
    private static final String SUBSCRIPTS = "ₐ\0\0\0ₑ\0\0ₕᵢⱼₖₗₘₙₒₚ\0ᵣₛₜᵤᵥ\0ₓ\0\0";

    private static final Map<Key, Character> LETTERS = new EnumMap<>(Key.class);
    private static final Map<Key, Character> GREEK = new EnumMap<>(Key.class);

    static {
        final Key[] letterKeys = {Key.RECIPROCAL, Key.DMS, Key.HYP, Key.SIN, Key.COS, Key.TAN, Key.NEGATE, Key.STORE,
            Key.OPEN, Key.CLOSE, Key.POWER, Key.ROOT, Key.DIGIT_7, Key.DIGIT_8, Key.DIGIT_9, Key.DIGIT_4,
            Key.DIGIT_5, Key.DIGIT_6, Key.TIMES, Key.DIVIDE, Key.DIGIT_1, Key.DIGIT_2, Key.DIGIT_3, Key.PLUS,
            Key.MINUS, Key.DIGIT_0};
        for (var i = 0; i < letterKeys.length; i++) {
            LETTERS.put(letterKeys[i], (char) ('A' + i));
        }
        final Key[] greekKeys = {Key.RECIPROCAL, Key.DMS, Key.HYP, Key.SIN, Key.COS, Key.TAN, Key.NEGATE, Key.STORE,
            Key.OPEN, Key.CLOSE, Key.POWER, Key.ROOT, Key.DIGIT_7, Key.DIGIT_8, Key.DIGIT_9, Key.DIGIT_4,
            Key.DIGIT_5, Key.DIGIT_6, Key.TIMES, Key.DIVIDE, Key.DIGIT_1, Key.DIGIT_2};
        final var greek = "αβγδεηθλμνρστφχψωΤΔΠΣΩ";
        for (var i = 0; i < greekKeys.length; i++) {
            GREEK.put(greekKeys[i], greek.charAt(i));
        }
    }

    private Characters() {
    }

    /// Returns the capital letter of a key.
    ///
    /// @param key the key
    /// @return `A` to `Z`, or 0 if the key has no letter
    public static char letter(final Key key) {
        return LETTERS.getOrDefault(key, '\0');
    }

    /// Returns the Greek letter of a key.
    ///
    /// @param key the key
    /// @return the letter, or 0 if the key has no Greek letter
    public static char greek(final Key key) {
        return GREEK.getOrDefault(key, '\0');
    }

    /// Returns the index character of a letter: a small capital for a capital, a subscript letter for a
    /// lower case letter.
    ///
    /// @param letter `A` to `Z` or `a` to `z`
    /// @return the index character, or 0 if there is none
    public static char index(final char letter) {
        if (letter >= 'A' && letter <= 'Z') {
            return SMALL_CAPITALS.charAt(letter - 'A');
        }
        if (letter >= 'a' && letter <= 'z') {
            return SUBSCRIPTS.charAt(letter - 'a');
        }
        return '\0';
    }

    /// Tells whether a character is an index letter, which belongs to the variable name before it.
    ///
    /// @param c the character
    /// @return `true` for small capitals and subscript letters
    public static boolean isIndex(final char c) {
        return c != '\0' && (SMALL_CAPITALS.indexOf(c) >= 0 || SUBSCRIPTS.indexOf(c) >= 0);
    }

    /// Returns the letter an index letter stands for.
    ///
    /// @param c an index letter
    /// @return the letter, or 0 if `c` is no index letter
    public static char base(final char c) {
        final var capital = c == '\0' ? -1 : SMALL_CAPITALS.indexOf(c);
        if (capital >= 0) {
            return (char) ('A' + capital);
        }
        final var small = c == '\0' ? -1 : SUBSCRIPTS.indexOf(c);
        return small >= 0 ? (char) ('a' + small) : '\0';
    }
}
