package name.ulbricht.casio.fx5000f.ui;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

/// A part of the labels around a key: text of one colour, of which some may be boxed and written smaller.
///
/// @param color  the colour of text and box
/// @param prefix the text in front of the box, or all text if there is no box
/// @param boxed  the text in the box, or `null` if there is no box
/// @param suffix the text after the box
record LabelPart(Color color, String prefix, String boxed, String suffix) {

    private static final double BOX_PADDING = 4;
    private static final double BOX_MARGIN = 2;

    /// Reads a part of a label in the markup of [KeySpec], such as `u:[Scl]`.
    static LabelPart parse(final String markup) {
        final var color = switch (markup.charAt(0)) {
            case 'b' -> CasePainter.BROWN;
            case 'r' -> CasePainter.RED;
            case 'g' -> CasePainter.GREEN;
            default -> CasePainter.BLUE;
        };
        final var text = markup.substring(2);
        final var open = text.indexOf('[');
        final var close = text.indexOf(']');
        if (open < 0 || close < open) {
            // a single bracket is a character
            return new LabelPart(color, text, null, "");
        }
        return new LabelPart(color, text.substring(0, open), text.substring(open + 1, close),
                text.substring(close + 1));
    }

    /// Returns the width of the part with a font size.
    double width(final double size) {
        final var prefixWidth = width(this.prefix, font(size));
        return this.boxed == null ? prefixWidth
                : prefixWidth + boxWidth(size) + BOX_MARGIN + width(this.suffix, font(size));
    }

    /// Draws the part.
    ///
    /// @param left left edge
    /// @param y    vertical centre
    /// @param size font size
    void draw(final GraphicsContext g, final double left, final double y, final double size) {
        g.setFill(this.color);
        g.setFont(font(size));
        g.fillText(this.prefix, left, y);
        if (this.boxed == null) {
            return;
        }
        final var boxX = left + width(this.prefix, font(size));
        final var boxWidth = boxWidth(size);
        g.fillText(this.suffix, boxX + boxWidth + BOX_MARGIN, y);
        g.setFont(boxFont(size));
        g.fillText(this.boxed, boxX + BOX_PADDING, y);
        g.setStroke(this.color);
        g.setLineWidth(1.5);
        g.strokeRect(boxX, y - size * 0.5, boxWidth, size);
    }

    private double boxWidth(final double size) {
        return width(this.boxed, boxFont(size)) + 2 * BOX_PADDING;
    }

    private static Font font(final double size) {
        return Font.font(CasePainter.SANS, FontWeight.BOLD, size);
    }

    private static Font boxFont(final double size) {
        return font(size * 0.8);
    }

    private static double width(final String text, final Font font) {
        final var measure = new Text(text);
        measure.setFont(font);
        return measure.getLayoutBounds().getWidth();
    }
}
