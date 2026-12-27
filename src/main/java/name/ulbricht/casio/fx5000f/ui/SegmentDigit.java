package name.ulbricht.casio.fx5000f.ui;

import java.util.Map;

import javafx.scene.canvas.GraphicsContext;

/// The place of a seven-segment digit on the lower line of the display. The segments are named `a` to `g`
/// as usual: clockwise from the top, `g` in the middle. They are slanted slightly to the right like the
/// original.
///
/// @param x      left edge
/// @param y      top edge
/// @param width  width of the digit
/// @param height height of the digit
record SegmentDigit(double x, double y, double width, double height) {

    private static final double SLANT = 0.08;

    /// The segments of the digits 0 to 9 and the hexadecimal digits A to F.
    private static final Map<Character, String> SEGMENTS = Map.ofEntries(
            Map.entry('0', "abcdef"), Map.entry('1', "bc"), Map.entry('2', "abdeg"), Map.entry('3', "abcdg"),
            Map.entry('4', "bcfg"), Map.entry('5', "acdfg"), Map.entry('6', "acdefg"), Map.entry('7', "abc"),
            Map.entry('8', "abcdefg"), Map.entry('9', "abcdfg"), Map.entry('A', "abcefg"), Map.entry('b', "cdefg"),
            Map.entry('C', "adef"), Map.entry('d', "bcdeg"), Map.entry('E', "adefg"), Map.entry('F', "aefg"));

    /// Tells whether a character is shown as a digit.
    static boolean isDigit(final char c) {
        return SEGMENTS.containsKey(c);
    }

    /// Draws a digit.
    void draw(final GraphicsContext g, final char digit) {
        drawSegments(g, SEGMENTS.get(digit));
    }

    /// Draws the minus sign.
    void drawMinus(final GraphicsContext g) {
        drawSegments(g, "g");
    }

    private void drawSegments(final GraphicsContext g, final String segments) {
        final var middle = this.y + this.height / 2;
        final var bottom = this.y + this.height;
        final var right = this.x + this.width - thickness();
        for (final var segment : segments.toCharArray()) {
            switch (segment) {
                case 'a' -> drawHorizontal(g, this.y);
                case 'b' -> drawVertical(g, right, this.y, middle);
                case 'c' -> drawVertical(g, right, middle, bottom);
                case 'd' -> drawHorizontal(g, bottom - thickness());
                case 'e' -> drawVertical(g, this.x, middle, bottom);
                case 'f' -> drawVertical(g, this.x, this.y, middle);
                case 'g' -> drawHorizontal(g, middle - thickness() / 2);
                default -> throw new IllegalArgumentException("segment " + segment);
            }
        }
    }

    private double thickness() {
        return this.width * 0.2;
    }

    /// The space between the ends of two segments.
    private double gap() {
        return thickness() * 0.3;
    }

    /// Draws a horizontal segment with pointed ends.
    private void drawHorizontal(final GraphicsContext g, final double top) {
        final var thickness = thickness();
        final var left = this.x + gap();
        final var right = this.x + this.width - gap();
        final var half = thickness / 2;
        final double[] xs = {left + half, right - half, right, right - half, left + half, left};
        final double[] ys = {top, top, top + half, top + thickness, top + thickness, top + half};
        fillSlanted(g, xs, ys);
    }

    /// Draws a vertical segment with pointed ends.
    private void drawVertical(final GraphicsContext g, final double left, final double from, final double to) {
        final var thickness = thickness();
        final var top = from + gap();
        final var bottom = to - gap();
        final var half = thickness / 2;
        final double[] xs = {left + half, left + thickness, left + thickness, left + half, left, left};
        final double[] ys = {top, top + half, bottom - half, bottom, bottom - half, top + half};
        fillSlanted(g, xs, ys);
    }

    /// Fills a polygon, shearing it to the right in proportion to the height above the bottom of the digit.
    private void fillSlanted(final GraphicsContext g, final double[] xs, final double[] ys) {
        final var bottom = this.y + this.height;
        for (var i = 0; i < xs.length; i++) {
            xs[i] += (bottom - ys[i]) * SLANT;
        }
        g.fillPolygon(xs, ys, xs.length);
    }
}
