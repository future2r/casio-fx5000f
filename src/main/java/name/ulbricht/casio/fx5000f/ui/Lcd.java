package name.ulbricht.casio.fx5000f.ui;

import java.util.Map;

import javafx.geometry.VPos;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;

import name.ulbricht.casio.fx5000f.engine.Calculator;
import name.ulbricht.casio.fx5000f.engine.Indicator;

/// Draws the liquid crystal display: the upper line of 14 dot matrix characters with cursor and
/// scroll arrows, the row of indicators, and the lower line with the 10-digit seven-segment mantissa,
/// its sign and the two-digit exponent.
///
/// Coordinates are in the units of [CaseLayout], relative to the top left corner of the glass.
final class Lcd {

    /// Width of the glass.
    static final double WIDTH = 918;

    /// Height of the glass.
    static final double HEIGHT = 238;

    /// Characters of the upper line.
    static final int CHARACTERS = 14;

    static final Color GLASS = Color.web("#b7bdac");
    private static final Color INK = Color.web("#1d211c");

    private static final double PITCH = 9;
    private static final double DOT = 7.6;
    private static final double CELL = (DotFont.COLUMNS + 1) * PITCH;
    private static final double UPPER_X = 80;
    private static final double UPPER_Y = 20;

    private static final double INDICATOR_Y = 112;
    private static final Font INDICATOR_FONT = Font.font("Arial", FontWeight.BOLD, 19);

    private static final double SIGN_X = 128;
    private static final double DIGITS_X = 176;
    private static final double DIGIT_PITCH = 59;
    private static final double DIGIT_WIDTH = 40;
    private static final double DIGIT_HEIGHT = 80;
    private static final double LOWER_Y = 138;
    private static final double EXPONENT_X = 784;
    private static final double EXPONENT_PITCH = 40;
    private static final double EXPONENT_WIDTH = 26;
    private static final double EXPONENT_HEIGHT = 50;
    private static final int POSITIONS = 10;
    private static final double SLANT = 0.08;
    private static final double LABEL_X = 30;
    private static final double LABEL_Y = 168;
    private static final double LABEL_PITCH = 5.2;
    private static final double LABEL_DOT = 4.4;

    /// Indicators with their position from the left; boxed ones are drawn inverted.
    private static final Map<Indicator, Double> INDICATOR_X = Map.ofEntries(
            Map.entry(Indicator.SHIFT, 30.0), Map.entry(Indicator.ALPHA, 62.0), Map.entry(Indicator.MODE, 94.0),
            Map.entry(Indicator.POWER, 140.0), Map.entry(Indicator.HYP, 190.0), Map.entry(Indicator.DISP, 370.0),
            Map.entry(Indicator.WRT, 250.0), Map.entry(Indicator.PCL, 250.0), Map.entry(Indicator.LR, 440.0),
            Map.entry(Indicator.SD, 490.0), Map.entry(Indicator.FIX, 640.0), Map.entry(Indicator.SCI, 692.0),
            Map.entry(Indicator.DEGREES, 760.0), Map.entry(Indicator.RADIANS, 760.0),
            Map.entry(Indicator.GRADS, 760.0), Map.entry(Indicator.BINARY, 764.0), Map.entry(Indicator.OCTAL, 764.0),
            Map.entry(Indicator.DECIMAL, 764.0), Map.entry(Indicator.HEXADECIMAL, 764.0));

    /// Segments a to g of the digits 0 to 9 and the hexadecimal digits A to F.
    private static final Map<Character, String> SEGMENTS = Map.ofEntries(
            Map.entry('0', "abcdef"), Map.entry('1', "bc"), Map.entry('2', "abdeg"), Map.entry('3', "abcdg"),
            Map.entry('4', "bcfg"), Map.entry('5', "acdfg"), Map.entry('6', "acdefg"), Map.entry('7', "abc"),
            Map.entry('8', "abcdefg"), Map.entry('9', "abcdfg"), Map.entry('A', "abcefg"), Map.entry('b', "cdefg"),
            Map.entry('C', "adef"), Map.entry('d', "bcdeg"), Map.entry('E', "adefg"), Map.entry('F', "aefg"));

    /// The index of the first character shown on the upper line.
    private int offset;

    /// Draws the display.
    ///
    /// @param g          the graphics context, translated to the top left corner of the glass
    /// @param calculator the calculator whose display is drawn
    /// @param blink      whether the blinking cursor is visible
    void draw(final GraphicsContext g, final Calculator calculator, final boolean blink) {
        g.setFill(GLASS);
        g.fillRect(0, 0, WIDTH, HEIGHT);
        g.setFill(INK);
        drawUpper(g, calculator, blink);
        drawIndicators(g, calculator);
        drawLabel(g, calculator.label());
        if (calculator.indicators().contains(Indicator.DISP)) {
            // more results follow
            drawCharacter(g, '◀', 0, LABEL_Y, LABEL_PITCH, LABEL_DOT);
        }
        final var lower = calculator.lower();
        if (lower != null) {
            drawMantissa(g, lower.mantissa());
            drawExponent(g, lower.exponent());
        }
    }

    /// Draws the name of a variable with `?` or `=` in the small dot matrix field of the lower line.
    private static void drawLabel(final GraphicsContext g, final String label) {
        for (var i = 0; i < label.length(); i++) {
            drawCharacter(g, label.charAt(i), LABEL_X + i * (DotFont.COLUMNS + 1) * LABEL_PITCH, LABEL_Y,
                    LABEL_PITCH, LABEL_DOT);
        }
    }

    private void drawUpper(final GraphicsContext g, final Calculator calculator, final boolean blink) {
        final var text = calculator.upper();
        final var cursor = calculator.cursor();
        if (cursor < 0) {
            this.offset = calculator.upperOffset();
        } else {
            this.offset = Math.min(this.offset, cursor);
            this.offset = Math.max(this.offset, cursor - (CHARACTERS - 1));
        }
        this.offset = Math.max(0, Math.min(this.offset, Math.max(0, text.length() - CHARACTERS + 1)));
        for (var i = 0; i < CHARACTERS; i++) {
            final var index = this.offset + i;
            final var x = UPPER_X + i * CELL;
            final var atCursor = index == cursor;
            var c = index < text.length() ? text.charAt(index) : ' ';
            if (atCursor && blink && calculator.blockCursor() && !calculator.insertMode()) {
                c = '■';
            }
            drawCharacter(g, c, x, UPPER_Y, PITCH, DOT);
            if (atCursor && calculator.insertMode()) {
                g.setStroke(INK);
                g.setLineWidth(2);
                g.strokeRect(x - 3, UPPER_Y - 4, CELL - 3, (DotFont.ROWS + 1) * PITCH + 2);
            } else if (atCursor && blink && !calculator.blockCursor()) {
                for (var column = 0; column < DotFont.COLUMNS; column++) {
                    g.fillRect(x + column * PITCH, UPPER_Y + DotFont.ROWS * PITCH + 2, DOT, DOT);
                }
            }
        }
        if (this.offset > 0) {
            drawCharacter(g, '←', UPPER_X - CELL, UPPER_Y, PITCH, DOT);
        }
        if (text.length() > this.offset + CHARACTERS) {
            drawCharacter(g, '→', UPPER_X + CHARACTERS * CELL, UPPER_Y, PITCH, DOT);
        }
    }

    /// Draws a dot matrix character with its top left dot at the given position.
    static void drawCharacter(final GraphicsContext g, final char c, final double x, final double y,
            final double pitch, final double dot) {
        for (var row = 0; row < DotFont.ROWS; row++) {
            for (var column = 0; column < DotFont.COLUMNS; column++) {
                if (DotFont.dot(c, column, row)) {
                    g.fillRect(x + column * pitch, y + row * pitch, dot, dot);
                }
            }
        }
    }

    private static void drawIndicators(final GraphicsContext g, final Calculator calculator) {
        g.setFont(INDICATOR_FONT);
        g.setTextAlign(TextAlignment.LEFT);
        g.setTextBaseline(VPos.CENTER);
        for (final var indicator : calculator.indicators()) {
            final var x = INDICATOR_X.get(indicator);
            if (x == null) {
                continue;
            }
            final var label = indicator.label();
            final var boxed = switch (indicator) {
                case SHIFT, ALPHA, MODE, DISP, DEGREES, RADIANS, GRADS -> true;
                default -> false;
            };
            if (boxed) {
                final var width = label.length() * 12.0 + 8;
                g.setFill(INK);
                g.fillRect(x - 3, INDICATOR_Y - 12, width, 24);
                g.setFill(GLASS);
                g.fillText(label, x + 1, INDICATOR_Y);
                g.setFill(INK);
            } else {
                g.fillText(label, x, INDICATOR_Y);
            }
        }
    }


    /// Draws the sign and the digits of the mantissa, right-aligned in the 10 positions; decimal
    /// points and sexagesimal separators belong to the digit before them.
    private static void drawMantissa(final GraphicsContext g, final String mantissa) {
        var text = mantissa;
        if (text.startsWith("-")) {
            drawSegments(g, "g", SIGN_X, LOWER_Y, DIGIT_WIDTH * 0.8, DIGIT_HEIGHT);
            text = text.substring(1);
        }
        final var digits = (int) text.chars().filter(c -> SEGMENTS.containsKey((char) c)).count();
        var position = POSITIONS - digits - 1;
        for (final var c : text.toCharArray()) {
            if (SEGMENTS.containsKey(c)) {
                position++;
                drawSegments(g, SEGMENTS.get(c), digitX(position), LOWER_Y, DIGIT_WIDTH, DIGIT_HEIGHT);
            } else if (c == '.') {
                g.fillRect(digitX(position) + DIGIT_WIDTH + 4, LOWER_Y + DIGIT_HEIGHT - 9, 9, 9);
            } else {
                // sexagesimal separator, high up between the digits
                g.fillRect(digitX(position) + DIGIT_WIDTH + 10, LOWER_Y, 9, 9);
            }
        }
    }

    private static double digitX(final int position) {
        return DIGITS_X + position * DIGIT_PITCH;
    }

    private static void drawExponent(final GraphicsContext g, final String exponent) {
        if (exponent.isEmpty()) {
            return;
        }
        var digits = exponent;
        if (digits.startsWith("-")) {
            drawSegments(g, "g", EXPONENT_X - 4, LOWER_Y, EXPONENT_WIDTH * 0.7, EXPONENT_HEIGHT);
            digits = digits.substring(1);
        }
        for (var i = 0; i < digits.length(); i++) {
            drawSegments(g, SEGMENTS.get(digits.charAt(i)), EXPONENT_X + 24 + i * EXPONENT_PITCH, LOWER_Y,
                    EXPONENT_WIDTH, EXPONENT_HEIGHT);
        }
    }

    /// Draws segments a to g of a seven-segment digit, slanted slightly to the right like the original.
    static void drawSegments(final GraphicsContext g, final String segments, final double x, final double y,
            final double width, final double height) {
        final var t = width * 0.2;
        final var gap = t * 0.3;
        final var middle = y + height / 2;
        final var bottom = y + height;
        final var right = x + width - t;
        for (final var segment : segments.toCharArray()) {
            switch (segment) {
                case 'a' -> horizontal(g, x, y, width, t, gap, bottom);
                case 'g' -> horizontal(g, x, middle - t / 2, width, t, gap, bottom);
                case 'd' -> horizontal(g, x, bottom - t, width, t, gap, bottom);
                case 'f' -> vertical(g, x, y, middle, t, gap, bottom);
                case 'b' -> vertical(g, right, y, middle, t, gap, bottom);
                case 'e' -> vertical(g, x, middle, bottom, t, gap, bottom);
                case 'c' -> vertical(g, right, middle, bottom, t, gap, bottom);
                default -> throw new IllegalArgumentException("segment " + segment);
            }
        }
    }

    /// A horizontal segment of thickness `t` from its top edge `y`, with pointed ends.
    private static void horizontal(final GraphicsContext g, final double x, final double y, final double width,
            final double t, final double gap, final double bottom) {
        final double[] xs = {x + gap + t / 2, x + width - gap - t / 2, x + width - gap, x + width - gap - t / 2,
            x + gap + t / 2, x + gap};
        final double[] ys = {y, y, y + t / 2, y + t, y + t, y + t / 2};
        fillSlanted(g, xs, ys, bottom);
    }

    /// A vertical segment of thickness `t` from `top` to `end`, with pointed ends.
    private static void vertical(final GraphicsContext g, final double x, final double top, final double end,
            final double t, final double gap, final double bottom) {
        final double[] xs = {x + t / 2, x + t, x + t, x + t / 2, x, x};
        final double[] ys = {top + gap, top + gap + t / 2, end - gap - t / 2, end - gap, end - gap - t / 2,
            top + gap + t / 2};
        fillSlanted(g, xs, ys, bottom);
    }

    /// Fills a polygon, shearing it to the right in proportion to the height above `bottom`.
    private static void fillSlanted(final GraphicsContext g, final double[] xs, final double[] ys,
            final double bottom) {
        for (var i = 0; i < xs.length; i++) {
            xs[i] += (bottom - ys[i]) * SLANT;
        }
        g.fillPolygon(xs, ys, xs.length);
    }
}
