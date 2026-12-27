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
    private static final double LABEL_X = 30;
    private static final double LABEL_Y = 168;
    private static final double LABEL_PITCH = 5.2;
    private static final double LABEL_DOT = 4.4;

    /// The indicators with their position from the left.
    private static final Map<Indicator, Double> INDICATOR_X = Map.ofEntries(
            Map.entry(Indicator.SHIFT, 30.0), Map.entry(Indicator.ALPHA, 62.0), Map.entry(Indicator.MODE, 94.0),
            Map.entry(Indicator.POWER, 140.0), Map.entry(Indicator.HYP, 190.0), Map.entry(Indicator.DISP, 370.0),
            Map.entry(Indicator.WRT, 250.0), Map.entry(Indicator.PCL, 250.0), Map.entry(Indicator.LR, 440.0),
            Map.entry(Indicator.SD, 490.0), Map.entry(Indicator.FIX, 640.0), Map.entry(Indicator.SCI, 692.0),
            Map.entry(Indicator.DEGREES, 760.0), Map.entry(Indicator.RADIANS, 760.0),
            Map.entry(Indicator.GRADS, 760.0), Map.entry(Indicator.BINARY, 764.0), Map.entry(Indicator.OCTAL, 764.0),
            Map.entry(Indicator.DECIMAL, 764.0), Map.entry(Indicator.HEXADECIMAL, 764.0));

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
        scrollTo(cursor < 0 ? calculator.upperOffset() : offsetShowing(cursor), text.length());
        for (var i = 0; i < CHARACTERS; i++) {
            final var index = this.offset + i;
            drawUpperCharacter(g, upperCharacter(calculator, index, blink), i);
            if (index == cursor) {
                drawCursor(g, calculator, UPPER_X + i * CELL, blink);
            }
        }
        if (this.offset > 0) {
            drawUpperCharacter(g, '←', -1);
        }
        if (text.length() > this.offset + CHARACTERS) {
            drawUpperCharacter(g, '→', CHARACTERS);
        }
    }

    /// Returns the character at an index of the upper line: the blinking block cursor hides the one below it.
    private static char upperCharacter(final Calculator calculator, final int index, final boolean blink) {
        if (index == calculator.cursor() && blink && calculator.blockCursor() && !calculator.insertMode()) {
            return '■';
        }
        final var text = calculator.upper();
        return index < text.length() ? text.charAt(index) : ' ';
    }

    /// Returns the offset closest to the current one that shows the cursor.
    private int offsetShowing(final int cursor) {
        return Math.clamp(this.offset, cursor - (CHARACTERS - 1), cursor);
    }

    /// Sets the offset, at most so far that the last character is followed by a blank.
    private void scrollTo(final int target, final int length) {
        this.offset = Math.clamp(target, 0, Math.max(0, length - CHARACTERS + 1));
    }

    /// Draws a character of the upper line.
    ///
    /// @param position the position from the left; the scroll arrows are at -1 and [#CHARACTERS]
    private static void drawUpperCharacter(final GraphicsContext g, final char c, final int position) {
        drawCharacter(g, c, UPPER_X + position * CELL, UPPER_Y, PITCH, DOT);
    }

    /// Draws the cursor at a character: a frame in insert mode, else a blinking line below it. The block cursor
    /// is a character, see [#upperCharacter].
    private static void drawCursor(final GraphicsContext g, final Calculator calculator, final double x,
            final boolean blink) {
        if (calculator.insertMode()) {
            g.setStroke(INK);
            g.setLineWidth(2);
            g.strokeRect(x - 3, UPPER_Y - 4, CELL - 3, (DotFont.ROWS + 1) * PITCH + 2);
        } else if (blink && !calculator.blockCursor()) {
            for (var column = 0; column < DotFont.COLUMNS; column++) {
                g.fillRect(x + column * PITCH, UPPER_Y + DotFont.ROWS * PITCH + 2, DOT, DOT);
            }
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

    /// Draws the lit indicators; boxed ones are inverted.
    private static void drawIndicators(final GraphicsContext g, final Calculator calculator) {
        g.setFont(INDICATOR_FONT);
        g.setTextAlign(TextAlignment.LEFT);
        g.setTextBaseline(VPos.CENTER);
        for (final var indicator : calculator.indicators()) {
            final double x = INDICATOR_X.get(indicator);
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
            new SegmentDigit(SIGN_X, LOWER_Y, DIGIT_WIDTH * 0.8, DIGIT_HEIGHT).drawMinus(g);
            text = text.substring(1);
        }
        final var digits = (int) text.chars().filter(c -> SegmentDigit.isDigit((char) c)).count();
        var position = POSITIONS - digits - 1;
        for (final var c : text.toCharArray()) {
            if (SegmentDigit.isDigit(c)) {
                position++;
                new SegmentDigit(digitX(position), LOWER_Y, DIGIT_WIDTH, DIGIT_HEIGHT).draw(g, c);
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
        var digits = exponent;
        if (digits.startsWith("-")) {
            new SegmentDigit(EXPONENT_X - 4, LOWER_Y, EXPONENT_WIDTH * 0.7, EXPONENT_HEIGHT).drawMinus(g);
            digits = digits.substring(1);
        }
        for (var i = 0; i < digits.length(); i++) {
            new SegmentDigit(EXPONENT_X + 24 + i * EXPONENT_PITCH, LOWER_Y, EXPONENT_WIDTH, EXPONENT_HEIGHT)
                    .draw(g, digits.charAt(i));
        }
    }
}
