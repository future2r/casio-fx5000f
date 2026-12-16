package name.ulbricht.casio.fx5000f.ui;

import java.util.HashMap;
import java.util.Map;

import name.ulbricht.casio.fx5000f.engine.Characters;

/// The 5×7 dot matrix characters of the upper display. Zero is slashed, as on the original, to set
/// it apart from the letter O; superscripts are small digits in the upper part of the cell.
final class DotFont {

    /// Columns of a character.
    static final int COLUMNS = 5;

    /// Rows of a character.
    static final int ROWS = 7;

    /// Each line: the character, then its seven rows as hexadecimal numbers, bit 4 being the
    /// leftmost column.
    private static final String GLYPHS = """
            ! 04 04 04 04 00 00 04
            " 0A 0A 0A 00 00 00 00
            # 0A 0A 1F 0A 1F 0A 0A
            ( 02 04 08 08 08 04 02
            ) 08 04 02 02 02 04 08
            + 00 04 04 1F 04 04 00
            , 00 00 00 00 0C 04 08
            - 00 00 00 1F 00 00 00
            . 00 00 00 00 00 0C 0C
            / 00 01 02 04 08 10 00
            0 0E 11 13 15 19 11 0E
            1 04 0C 04 04 04 04 0E
            2 0E 11 01 02 04 08 1F
            3 1F 02 04 02 01 11 0E
            4 02 06 0A 12 1F 02 02
            5 1F 10 1E 01 01 11 0E
            6 06 08 10 1E 11 11 0E
            7 1F 01 02 04 08 08 08
            8 0E 11 11 0E 11 11 0E
            9 0E 11 11 0F 01 02 0C
            : 00 0C 0C 00 0C 0C 00
            ; 00 0C 0C 00 0C 04 08
            = 00 00 1F 00 1F 00 00
            ? 0E 11 01 02 04 00 04
            A 0E 11 11 11 1F 11 11
            B 1E 11 11 1E 11 11 1E
            C 0E 11 10 10 10 11 0E
            D 1C 12 11 11 11 12 1C
            E 1F 10 10 1E 10 10 1F
            F 1F 10 10 1E 10 10 10
            G 0E 11 10 17 11 11 0F
            H 11 11 11 1F 11 11 11
            I 0E 04 04 04 04 04 0E
            J 07 02 02 02 02 12 0C
            K 11 12 14 18 14 12 11
            L 10 10 10 10 10 10 1F
            M 11 1B 15 15 11 11 11
            N 11 11 19 15 13 11 11
            O 0E 11 11 11 11 11 0E
            P 1E 11 11 1E 10 10 10
            Q 0E 11 11 11 15 12 0D
            R 1E 11 11 1E 14 12 11
            S 0F 10 10 0E 01 01 1E
            T 1F 04 04 04 04 04 04
            U 11 11 11 11 11 11 0E
            V 11 11 11 11 11 0A 04
            W 11 11 11 15 15 15 0A
            X 11 11 0A 04 0A 11 11
            Y 11 11 11 0A 04 04 04
            Z 1F 01 02 04 08 10 1F
            [ 0E 08 08 08 08 08 0E
            ] 0E 02 02 02 02 02 0E
            ^ 04 0A 11 00 00 00 00
            _ 00 00 00 00 00 00 1F
            a 00 00 0E 01 0F 11 0F
            b 10 10 16 19 11 11 1E
            c 00 00 0E 10 10 11 0E
            d 01 01 0D 13 11 11 0F
            e 00 00 0E 11 1F 10 0E
            f 06 09 08 1C 08 08 08
            g 00 0F 11 11 0F 01 0E
            h 10 10 16 19 11 11 11
            i 04 00 0C 04 04 04 0E
            j 02 00 06 02 02 12 0C
            k 10 10 12 14 18 14 12
            l 0C 04 04 04 04 04 0E
            m 00 00 1A 15 15 11 11
            n 00 00 16 19 11 11 11
            o 00 00 0E 11 11 11 0E
            p 00 00 1E 11 1E 10 10
            q 00 00 0D 13 0F 01 01
            r 00 00 16 19 10 10 10
            s 00 00 0E 10 0E 01 1E
            t 08 08 1C 08 08 09 06
            u 00 00 11 11 11 13 0D
            v 00 00 11 11 11 0A 04
            w 00 00 11 11 15 15 0A
            x 00 00 11 0A 04 0A 11
            y 00 00 11 11 0F 01 0E
            z 00 00 1F 02 04 08 1F
            × 00 11 0A 04 0A 11 00
            → 00 04 02 1F 02 04 00
            ← 00 04 08 1F 08 04 00
            π 00 1F 0A 0A 0A 0A 13
            √ 07 04 04 04 14 0C 04
            ° 0C 12 12 0C 00 00 00
            ⁰ 0E 0A 0A 0A 0E 00 00
            ¹ 04 0C 04 04 0E 00 00
            ² 0E 02 0E 08 0E 00 00
            ³ 0E 02 06 02 0E 00 00
            ⁴ 0A 0A 0E 02 02 00 00
            ⁵ 0E 08 0E 02 0E 00 00
            ⁶ 0E 08 0E 0A 0E 00 00
            ⁷ 0E 02 02 04 04 00 00
            ⁸ 0E 0A 0E 0A 0E 00 00
            ⁹ 0E 0A 0E 02 0E 00 00
            ˣ 0A 04 0A 00 00 00 00
            ʳ 0C 0A 08 08 00 00 00
            ᵍ 06 0A 06 02 0C 00 00
            ◢ 00 01 03 07 0F 1F 00
            ⌟ 00 01 01 01 1F 00 00
            ■ 1F 1F 1F 1F 1F 1F 1F
            ◀ 02 06 0E 1E 0E 06 02
            Δ 04 04 0A 0A 11 11 1F
            Π 1F 11 11 11 11 11 11
            Σ 1F 10 08 04 08 10 1F
            Τ 1F 04 04 04 04 04 04
            Ω 0E 11 11 11 11 0A 1B
            α 00 00 0D 12 12 12 0D
            β 0C 12 12 1C 12 12 1C
            γ 00 00 11 0A 04 04 04
            δ 06 08 04 0E 11 11 0E
            ε 00 00 0E 10 0C 10 0E
            η 00 00 16 19 11 11 01
            θ 0E 11 11 1F 11 11 0E
            λ 08 04 04 0A 0A 11 11
            μ 00 00 11 11 13 1D 10
            ν 00 00 11 11 12 14 18
            ρ 00 00 0E 11 11 1E 10
            σ 00 00 0F 12 12 12 0C
            τ 00 00 1F 04 04 04 03
            φ 04 04 0E 15 15 0E 04
            χ 00 00 19 0A 04 0A 13
            ψ 04 04 15 15 15 0E 04
            ω 00 00 0A 11 15 15 0A
            ℓ 06 09 09 0A 0C 08 07
            ʸ 0A 0A 06 02 0C 00 00
            ᴀ 00 00 0E 11 1F 11 11
            ᴄ 00 00 0F 10 10 10 0F
            ᴘ 00 00 1E 11 1E 10 10
            ʀ 00 00 1E 11 1E 12 11
            ₀ 00 00 00 0E 0A 0A 0E
            ₁ 00 00 00 04 0C 04 0E
            ₂ 00 00 00 0E 06 08 0E
            ₃ 00 00 00 0E 06 02 0E
            ₄ 00 00 00 0A 0E 02 02
            ₅ 00 00 00 0E 0C 02 0C
            ₆ 00 00 00 08 0E 0A 0E
            ₇ 00 00 00 0E 02 04 04
            ₈ 00 00 00 0E 0E 0A 0E
            ₉ 00 00 00 0E 0A 0E 02
            ᵢ 00 00 00 04 00 04 04
            ᵥ 00 00 00 00 0A 0A 04
            ₑ 00 00 00 0E 0E 08 06
            ₓ 00 00 00 00 0A 04 0A
            ₖ 00 00 00 08 0A 0C 0A
            ₘ 00 00 00 00 1A 15 15
            ₚ 00 00 00 0C 0A 0C 08
            ŷ 04 0A 00 11 0F 01 0E
            ȳ 0E 00 11 11 0F 01 0E
            ₋ 00 00 00 00 0E 00 00
             1F 00 11 0A 04 0A 11
             04 0A 00 11 0A 0A 11
             02 06 1A 02 07 00 00
             00 00 0E 1B 1F 18 0F
            """;

    private static final Map<Character, int[]> FONT = new HashMap<>();

    static {
        FONT.put(' ', new int[ROWS]);
        for (final var line : GLYPHS.split("\n")) {
            final var parts = line.split(" ");
            final var rows = new int[ROWS];
            for (var row = 0; row < ROWS; row++) {
                rows[row] = Integer.parseInt(parts[row + 1], 16);
            }
            FONT.put(line.charAt(0), rows);
        }
    }

    private DotFont() {
    }

    /// Returns the dots of a character; unknown characters are shown as `?`.
    ///
    /// @param c the character
    /// @return seven rows, bit 4 being the leftmost column
    static int[] glyph(final char c) {
        final var glyph = FONT.get(c);
        if (glyph != null) {
            return glyph;
        }
        final var base = Characters.base(c);
        return base != 0 && FONT.containsKey(base) ? small(FONT.get(base)) : FONT.get('?');
    }

    /// Shrinks a character into the lower four rows, for index letters that have no own glyph.
    private static int[] small(final int[] glyph) {
        final var rows = new int[ROWS];
        final int[] sampled = {0, 2, 4, 6};
        for (var i = 0; i < sampled.length; i++) {
            rows[ROWS - sampled.length + i] = glyph[sampled[i]];
        }
        return rows;
    }

    /// Tells whether the font has a character, also as shrunk index letter.
    static boolean has(final char c) {
        return FONT.containsKey(c) || (Characters.base(c) != 0 && FONT.containsKey(Characters.base(c)));
    }

    /// Tells whether a dot of a character is set.
    static boolean dot(final char c, final int column, final int row) {
        return (glyph(c)[row] >> (COLUMNS - 1 - column) & 1) != 0;
    }
}
