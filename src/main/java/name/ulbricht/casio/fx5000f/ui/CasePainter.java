package name.ulbricht.casio.fx5000f.ui;

import javafx.geometry.VPos;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

import name.ulbricht.casio.fx5000f.engine.Key;

/// Draws the case of the calculator with its keys and labels, in the units of [CaseLayout].
final class CasePainter {

    private static final Color BLACK = Color.web("#1b1b1d");
    private static final Color SILVER = Color.web("#d6d6d9");
    private static final Color SILVER_DARK = Color.web("#b9b9bd");
    private static final Color BROWN = Color.web("#c46a22");
    private static final Color RED = Color.web("#c41e4a");
    private static final Color GREEN = Color.web("#4f9a3f");
    private static final Color BLUE = Color.web("#4a7fc0");
    private static final Color GRID = Color.web("#b07a68");
    private static final Color PANEL = Color.web("#4b4b4e");
    private static final Color PANEL_TEXT = Color.web("#d8d8d8");
    private static final Color GOLD = Color.web("#d6a02a");
    private static final Color BEZEL = Color.web("#58585b");

    private static final String SANS = "Arial";
    private static final double FUNCTION_LABEL_DY = 58;
    private static final double NUMBER_LABEL_DY = 84;
    private static final double LABEL_GAP = 6;
    private static final double BOX_PADDING = 4;

    private CasePainter() {
    }

    /// Draws the case without the contents of the display.
    ///
    /// @param g       the graphics context in case units
    /// @param pressed    the key drawn pressed, or `null`
    /// @param switchedOn whether the power switch is drawn ON
    static void draw(final GraphicsContext g, final Key pressed, final boolean switchedOn) {
        drawBody(g);
        drawSwitch(g, switchedOn);
        drawUpperPart(g);
        drawGrid(g);
        for (final var key : CaseLayout.KEYS) {
            drawKey(g, key, key.key() == pressed);
            drawLabels(g, key);
        }
        drawDecoration(g);
    }

    private static void drawBody(final GraphicsContext g) {
        g.setFill(BLACK);
        g.fillRoundRect(0, 0, CaseLayout.WIDTH, CaseLayout.HEIGHT, 48, 48);
        g.setFill(new LinearGradient(0, 0, 1, 0, true, CycleMethod.NO_CYCLE, new Stop(0, SILVER_DARK),
                new Stop(0.04, SILVER), new Stop(0.96, SILVER), new Stop(1, SILVER_DARK)));
        g.fillRoundRect(8, CaseLayout.UPPER_PART, CaseLayout.WIDTH - 16, CaseLayout.HEIGHT - CaseLayout.UPPER_PART - 8,
                36, 36);
        g.fillRect(8, CaseLayout.UPPER_PART, CaseLayout.WIDTH - 16, 40);
    }

    /// The power switch on the left side: a ridged slider in a dark slot, up for ON, down for OFF.
    private static void drawSwitch(final GraphicsContext g, final boolean on) {
        final var x = CaseLayout.SWITCH_X;
        final var y = CaseLayout.SWITCH_Y;
        final var width = CaseLayout.SWITCH_WIDTH;
        final var height = CaseLayout.SWITCH_HEIGHT;
        g.setFill(Color.web("#070708"));
        g.fillRoundRect(x, y, width, height, 12, 12);
        final var sliderY = on ? y + 6 : y + height / 2;
        final var sliderHeight = height / 2 - 6;
        g.setFill(Color.web("#2a2a2d"));
        g.fillRoundRect(x + 4, sliderY, width - 8, sliderHeight, 10, 10);
        g.setStroke(Color.web("#4a4a4e"));
        g.setLineWidth(3);
        for (var ridge = sliderY + 12; ridge < sliderY + sliderHeight - 8; ridge += 16) {
            g.strokeLine(x + 10, ridge, x + width - 10, ridge);
        }
    }

    private static void drawUpperPart(final GraphicsContext g) {
        g.setStroke(Color.web("#2c2c2f"));
        g.setLineWidth(4);
        g.strokeRect(50, 26, CaseLayout.WIDTH - 100, CaseLayout.UPPER_PART - 40);
        g.setTextBaseline(VPos.BASELINE);
        g.setTextAlign(TextAlignment.LEFT);
        g.setFill(Color.web("#e4e4e4"));
        g.setFont(Font.font("Arial Black", FontWeight.BLACK, 54));
        g.fillText("CASIO", 92, 152);
        g.setFont(Font.font("Times New Roman", FontWeight.NORMAL, FontPosture.ITALIC, 48));
        g.fillText("fx-5000F", 302, 150);
        g.setFill(GOLD);
        g.fillRect(530, 116, 574, 44);
        g.setFill(BLACK);
        g.setFont(Font.font(SANS, FontWeight.NORMAL, 36));
        g.setTextAlign(TextAlignment.CENTER);
        g.fillText("SCIENTIFIC  FORMULA 128", 817, 152);
        g.setFill(BEZEL);
        g.fillRect(92, 178, 1015, 284);
        drawModePanel(g);
    }

    /// The guide to the `MODE` key below the display.
    private static void drawModePanel(final GraphicsContext g) {
        final double[] xs = {92, 200, 314, 428, 542, 656, 770, 884, 998, 1107};
        final double[] ys = {468, 508, 548, 588, 628};
        final String[][] rows = {
            {"MODE", "1", "2", "3", "4", "5", "6", "7", "8"},
            {"►", "RUN", "WRT", "PCL", "Deg", "Rad", "Gra", "Fix", "Sci"},
            {"9", "+", "−", "×", "/", "SHIFT", "4", "5", "6"},
            {"Norm", "COMP", "Base-n", "SD", "LR", "MODE", "°", "r", "g"},
        };
        g.setTextAlign(TextAlignment.CENTER);
        g.setTextBaseline(VPos.CENTER);
        g.setFont(Font.font(SANS, FontWeight.NORMAL, 25));
        for (var row = 0; row < rows.length; row++) {
            for (var column = 0; column < rows[row].length; column++) {
                final var merged = (column == 0 && row < 2) || (column == 5 && row >= 2);
                final var top = merged ? ys[row - row % 2] : ys[row];
                final var height = merged ? ys[row - row % 2 + 2] - top : ys[row + 1] - top;
                if (!merged || row % 2 == 0) {
                    g.setFill(PANEL);
                    g.fillRect(xs[column] + 2, top + 2, xs[column + 1] - xs[column] - 4, height - 4);
                }
                final var text = rows[row][column];
                g.setFill(switch (text) {
                    case "Base-n" -> GREEN;
                    case "SD", "LR" -> BLUE;
                    default -> PANEL_TEXT;
                });
                g.fillText(text, (xs[column] + xs[column + 1]) / 2, (ys[row] + ys[row + 1]) / 2);
            }
        }
    }

    /// The brown lines between the function keys and the REPLAY bracket of the cursor keys.
    private static void drawGrid(final GraphicsContext g) {
        final var xs = CaseLayout.GRID_X;
        final var ys = CaseLayout.GRID_Y;
        g.setStroke(GRID);
        g.setLineWidth(2.5);
        g.strokeRect(xs[0], ys[0], xs[xs.length - 1] - xs[0], ys[ys.length - 1] - ys[0]);
        for (var i = 1; i < xs.length - 1; i++) {
            // the two cursor keys share one cell
            g.strokeLine(xs[i], i == 4 ? ys[1] : ys[0], xs[i], ys[ys.length - 1]);
        }
        for (var i = 1; i < ys.length - 1; i++) {
            g.strokeLine(xs[0], ys[i], xs[xs.length - 1], ys[i]);
        }
        final var left = CaseLayout.spec(Key.LEFT);
        final var right = CaseLayout.spec(Key.RIGHT);
        g.setStroke(BROWN);
        g.setLineWidth(2);
        final var middle = (left.x() + right.x()) / 2;
        g.strokeLine(left.x() + left.width() / 2, left.y(), right.x() - right.width() / 2, right.y());
        g.strokeLine(middle, ys[0] + 6, middle, left.y());
        g.setFill(SILVER);
        g.fillRect(middle - 70, ys[0] - 24, 140, 26);
        g.setFill(Color.web("#4a4a4a"));
        g.setFont(Font.font(SANS, FontWeight.BOLD, 24));
        g.setTextAlign(TextAlignment.CENTER);
        g.setTextBaseline(VPos.CENTER);
        g.fillText("REPLAY", middle, ys[0] - 11);
    }

    private static void drawKey(final GraphicsContext g, final KeySpec key, final boolean pressed) {
        final var w = key.width();
        final var h = key.height();
        final var x = key.x() - w / 2;
        final var y = key.y() - h / 2;
        g.setFill(Color.web("#121213"));
        g.fillRoundRect(x, y, w, h, 14, 14);
        final var face = switch (key.face()) {
            case LIGHT -> Color.web("#cfd0d3");
            case DARK -> Color.web("#2a2a2c");
            case GREY -> Color.web("#6b6c70");
            case ORANGE -> Color.web("#e0901f");
            case RED -> Color.web("#c0213e");
        };
        final var inset = key.face() == KeySpec.Face.DARK ? 12.0 : 7.0;
        final var shift = pressed ? 3.0 : 0.0;
        final var faceColor = pressed ? face.darker() : face;
        g.setFill(new LinearGradient(0, 0, 0, 1, true, CycleMethod.NO_CYCLE, new Stop(0, faceColor.brighter()),
                new Stop(0.25, faceColor), new Stop(1, faceColor.darker())));
        g.fillRoundRect(x + inset, y + inset * 0.6 + shift, w - 2 * inset, h - 2 * inset, 10, 10);
        g.setFill(key.face() == KeySpec.Face.LIGHT ? Color.web("#1d1d1d") : Color.web("#f2f2f2"));
        g.setTextAlign(TextAlignment.CENTER);
        g.setTextBaseline(VPos.CENTER);
        g.setFont(Font.font(SANS, FontWeight.BOLD, keyFontSize(key)));
        g.fillText(key.label(), key.x(), key.y() - inset * 0.4 + shift);
    }

    private static double keyFontSize(final KeySpec key) {
        return switch (key.face()) {
            case DARK -> key.label().length() == 1 ? 60 : 42;
            case GREY -> 42;
            case ORANGE, RED -> key.key() == Key.FMLA ? 36 : 23;
            case LIGHT -> switch (key.key()) {
                case LEFT, RIGHT -> 50;
                default -> key.label().length() > 3 ? 25 : 32;
            };
        };
    }

    private static void drawLabels(final GraphicsContext g, final KeySpec key) {
        final var number = key.height() > 100;
        final var dy = number ? NUMBER_LABEL_DY : FUNCTION_LABEL_DY;
        final var dx = key.width() / 2 + (number ? -2 : 8);
        final var size = number ? 23.0 : 26.0;
        final var aboveCentered = key.aboveRight().isEmpty();
        drawLabel(g, key.aboveLeft(), aboveCentered ? key.x() : key.x() - dx, key.y() - dy, size,
                aboveCentered ? TextAlignment.CENTER : TextAlignment.LEFT);
        drawLabel(g, key.aboveRight(), key.x() + dx, key.y() - dy, size, TextAlignment.RIGHT);
        final var below = number ? key.y() + key.height() / 2 + 16 : key.y() + dy;
        final var belowCentered = key.belowRight().isEmpty() && number;
        drawLabel(g, key.belowLeft(), belowCentered ? key.x() + key.width() / 2 : key.x() - dx, below, size,
                belowCentered ? TextAlignment.CENTER : TextAlignment.LEFT);
        drawLabel(g, key.belowRight(), key.x() + dx, below, size, TextAlignment.RIGHT);
    }

    /// Draws labels in the markup of [KeySpec] in one line.
    private static void drawLabel(final GraphicsContext g, final String markup, final double x, final double y,
            final double size, final TextAlignment alignment) {
        if (markup.isEmpty()) {
            return;
        }
        final var parts = markup.split("\\|");
        var total = -LABEL_GAP;
        for (final var part : parts) {
            total += partWidth(part, size) + LABEL_GAP;
        }
        var left = switch (alignment) {
            case CENTER -> x - total / 2;
            case RIGHT -> x - total;
            default -> x;
        };
        g.setTextAlign(TextAlignment.LEFT);
        g.setTextBaseline(VPos.CENTER);
        for (final var part : parts) {
            final var color = switch (part.charAt(0)) {
                case 'b' -> BROWN;
                case 'r' -> RED;
                case 'g' -> GREEN;
                default -> BLUE;
            };
            final var raw = part.substring(2);
            final var open = boxStart(raw);
            g.setFill(color);
            if (open < 0) {
                final var font = Font.font(SANS, FontWeight.BOLD, size);
                g.setFont(font);
                g.fillText(raw, left, y);
            } else {
                // prefix, boxed text in a smaller font, suffix
                final var close = raw.indexOf(']');
                final var font = Font.font(SANS, FontWeight.BOLD, size);
                final var small = Font.font(SANS, FontWeight.BOLD, size * 0.8);
                final var prefix = raw.substring(0, open);
                final var inner = raw.substring(open + 1, close);
                final var boxX = left + width(prefix, font);
                final var boxWidth = width(inner, small) + 2 * BOX_PADDING;
                g.setFont(font);
                g.fillText(prefix, left, y);
                g.fillText(raw.substring(close + 1), boxX + boxWidth + 2, y);
                g.setFont(small);
                g.fillText(inner, boxX + BOX_PADDING, y);
                g.setStroke(color);
                g.setLineWidth(1.5);
                g.strokeRect(boxX, y - size * 0.5, boxWidth, size);
            }
            left += partWidth(part, size) + LABEL_GAP;
        }
    }

    /// Returns the index of the `[` that starts a box, or -1 if the text has no box.
    private static int boxStart(final String text) {
        final var open = text.indexOf('[');
        return open >= 0 && text.indexOf(']') > open ? open : -1;
    }

    /// The width of a label part in the markup of [KeySpec].
    private static double partWidth(final String part, final double size) {
        final var raw = part.substring(2);
        final var font = Font.font(SANS, FontWeight.BOLD, size);
        final var open = boxStart(raw);
        if (open < 0) {
            return width(raw, font);
        }
        final var close = raw.indexOf(']');
        return width(raw.substring(0, open), font)
                + width(raw.substring(open + 1, close), Font.font(SANS, FontWeight.BOLD, size * 0.8))
                + 2 * BOX_PADDING + 2 + width(raw.substring(close + 1), font);
    }

    private static double width(final String text, final Font font) {
        final var measure = new Text(text);
        measure.setFont(font);
        return measure.getLayoutBounds().getWidth();
    }

    private static void drawDecoration(final GraphicsContext g) {
        g.setTextBaseline(VPos.CENTER);
        g.setTextAlign(TextAlignment.LEFT);
        g.setFill(Color.web("#555558"));
        g.setFont(Font.font(SANS, FontWeight.BOLD, 22));
        final var ac = CaseLayout.spec(Key.AC);
        g.fillText("ON", ac.x() + ac.width() / 2 + 14, ac.y());
        final var divide = CaseLayout.spec(Key.DIVIDE);
        g.setFont(Font.font(SANS, FontWeight.BOLD, 34));
        g.fillText("÷", divide.x() + divide.width() / 2 + 14, divide.y());
        g.setFill(Color.web("#8c5a6e"));
        g.setFont(Font.font(SANS, FontWeight.NORMAL, 30));
        g.setTextBaseline(VPos.BASELINE);
        g.fillText("SCIENTIFIC CALCULATOR", 117, 2140);
        // switch labels, written from top to bottom
        g.save();
        g.translate(84, 930);
        g.rotate(90);
        g.setFill(Color.web("#555558"));
        g.setFont(Font.font(SANS, FontWeight.BOLD, 22));
        g.setTextAlign(TextAlignment.CENTER);
        g.setTextBaseline(VPos.CENTER);
        g.fillText("ON ◄   ► OFF", 0, 0);
        g.restore();
    }
}
