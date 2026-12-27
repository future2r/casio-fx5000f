import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import javax.imageio.ImageIO;

/// Draws the application icon: the fx-5000F seen from the front, with the black upper part, the
/// grey-green LCD showing a number, the silver keyboard with its dark keys and the orange FMLA key.
///
/// Run from the project root with `java tools/IconGenerator.java`. Every size is drawn on its own
/// with Java2D; small sizes get fewer keys and no digits.
public final class IconGenerator {

    private static final Path WINDOW_ICONS = Path.of("src/main/resources/name/ulbricht/casio/fx5000f/icons");
    private static final Path WINDOWS_ICON = Path.of("src/packaging/windows/casio-fx5000f.ico");
    private static final Path LINUX_ICON = Path.of("src/packaging/linux/casio-fx5000f.png");
    private static final Path MACOS_ICON = Path.of("src/packaging/macos/casio-fx5000f.icns");

    private static final int[] WINDOW_SIZES = {16, 20, 24, 32, 40, 48, 64, 128, 256};
    private static final int[] ICO_SIZES = {16, 20, 24, 32, 40, 48, 64, 256};
    private static final int[] ICNS_SIZES = {16, 32, 64, 128, 256, 512, 1024};
    private static final String[] ICNS_TYPES = {"icp4", "icp5", "icp6", "ic07", "ic08", "ic09", "ic10"};
    private static final int LINUX_SIZE = 256;

    // Colours of the case, taken from the real calculator
    private static final Color CASE = new Color(0x1C1C1E);
    private static final Color SILVER = new Color(0xD2D2D6);
    private static final Color SILVER_EDGE = new Color(0x8E8E94);
    private static final Color LCD = new Color(0xB4BEA6);
    private static final Color SEGMENT = new Color(0x2A2E28);
    private static final Color KEY = new Color(0x26262A);
    private static final Color GREY_KEY = new Color(0x6A6A70);
    private static final Color ORANGE = new Color(0xE8901E);

    /// The seven segments a to g of each digit shown on the LCD: 5, 0, 0, 0.
    private static final boolean[][] DIGITS = {
        {true, false, true, true, false, true, true},
        {true, true, true, true, true, true, false},
        {true, true, true, true, true, true, false},
        {true, true, true, true, true, true, false},
    };

    private IconGenerator() {
    }

    /// Writes all icon files; existing files are overwritten.
    ///
    /// @param args not used
    /// @throws IOException if a file cannot be written
    public static void main(final String[] args) throws IOException {
        for (final var size : WINDOW_SIZES) {
            writePng(WINDOW_ICONS.resolve("app-" + size + ".png"), size);
        }
        writeIco(WINDOWS_ICON, ICO_SIZES);
        writePng(LINUX_ICON, LINUX_SIZE);
        writeIcns(MACOS_ICON);
    }

    /// The motif: an upright calculator filling the height of the icon.
    private static void draw(final Graphics2D g, final int size) {
        // about 7 × 13 cm, a bit wider in small icons so that the keys stay visible
        final var height = size * 0.96;
        final var width = height * (isSmall(size) ? 0.66 : 0.6);
        final var body = new Rectangle2D.Double((size - width) / 2, (size - height) / 2, width, height);
        final var upperHeight = height * 0.36;
        drawCase(g, body, size);
        drawUpperPart(g, new Rectangle2D.Double(body.x, body.y, width, upperHeight), size);
        drawKeyboard(g, body, body.y + upperHeight, size);
    }

    private static boolean isSmall(final int size) {
        return size <= 24;
    }

    private static boolean isMedium(final int size) {
        return !isSmall(size) && size <= 48;
    }

    /// The diameter of the rounded corners of the case, or of a part as wide as the case.
    private static double corner(final Rectangle2D.Double part) {
        return part.width * 0.12;
    }

    private static void drawCase(final Graphics2D g, final Rectangle2D.Double body, final int size) {
        final var corner = corner(body);
        g.setColor(SILVER_EDGE);
        g.fill(new RoundRectangle2D.Double(body.x, body.y, body.width, body.height, corner, corner));
        final var rim = Math.max(1.0, size / 64.0);
        g.setColor(SILVER);
        g.fill(new RoundRectangle2D.Double(body.x + rim, body.y + rim, body.width - 2 * rim, body.height - 2 * rim,
                corner, corner));
    }

    /// The black upper part with the display; only its upper corners are rounded.
    private static void drawUpperPart(final Graphics2D g, final Rectangle2D.Double upper, final int size) {
        final var corner = corner(upper);
        g.setColor(CASE);
        g.fill(new RoundRectangle2D.Double(upper.x, upper.y, upper.width, upper.height, corner, corner));
        g.fill(new Rectangle2D.Double(upper.x, upper.y + upper.height / 2, upper.width, upper.height / 2));
        final var lcd = new Rectangle2D.Double(upper.x + upper.width * 0.1,
                upper.y + upper.height * (isSmall(size) ? 0.22 : 0.28), upper.width * 0.8,
                upper.height * (isSmall(size) ? 0.52 : 0.44));
        g.setColor(LCD);
        g.fill(lcd);
        if (!isSmall(size)) {
            drawDigits(g, lcd, isMedium(size) ? 0.16 : 0.12);
        }
    }

    /// The dark keys; the bottom row ends with the orange FMLA key and the grey EXE key.
    private static void drawKeyboard(final Graphics2D g, final Rectangle2D.Double body, final double top,
            final int size) {
        final var count = keysPerRow(size);
        final var padX = body.width * 0.1;
        final var keysTop = top + body.height * 0.05;
        final var keysBottom = body.y + body.height - body.height * 0.06;
        final var cellWidth = (body.width - 2 * padX) / count;
        final var cellHeight = (keysBottom - keysTop) / count;
        final var gap = Math.max(1.0, cellWidth * (isSmall(size) ? 0.25 : 0.2));
        final var width = cellWidth - gap;
        final var height = cellHeight - gap;
        for (var row = 0; row < count; row++) {
            for (var column = 0; column < count; column++) {
                final var x = body.x + padX + column * cellWidth + gap / 2;
                final var y = keysTop + row * cellHeight + gap / 2;
                g.setColor(row == count - 1 ? bottomKeyColor(count - 1 - column) : KEY);
                g.fill(new RoundRectangle2D.Double(x, y, width, height, width * 0.25, width * 0.25));
            }
        }
    }

    /// The number of keys in a row, which is also the number of rows.
    private static int keysPerRow(final int size) {
        if (isSmall(size)) {
            return 3;
        }
        return isMedium(size) ? 4 : 5;
    }

    private static Color bottomKeyColor(final int positionFromRight) {
        return switch (positionFromRight) {
            case 0 -> GREY_KEY;
            case 1 -> ORANGE;
            default -> KEY;
        };
    }

    /// Draws the number 5000 right-aligned in seven segments, like the lower line of the LCD.
    ///
    /// @param weight the thickness of the segments in proportion to the height of the digits
    private static void drawDigits(final Graphics2D g, final Rectangle2D.Double lcd, final double weight) {
        final var digitHeight = lcd.height * 0.62;
        final var digitWidth = digitHeight * 0.5;
        final var thickness = Math.max(1.0, digitHeight * weight);
        final var spacing = digitWidth * 0.45;
        final var y = lcd.y + (lcd.height - digitHeight) / 2;
        var x = lcd.x + lcd.width - lcd.width * 0.08 - DIGITS.length * (digitWidth + spacing) + spacing;
        g.setColor(SEGMENT);
        for (final var segments : DIGITS) {
            final var middle = y + digitHeight / 2 - thickness / 2;
            final var bottom = y + digitHeight - thickness;
            final var right = x + digitWidth - thickness;
            final var halfHeight = digitHeight / 2;
            fillIf(g, segments[0], x, y, digitWidth, thickness);
            fillIf(g, segments[1], right, y, thickness, halfHeight);
            fillIf(g, segments[2], right, y + halfHeight, thickness, halfHeight);
            fillIf(g, segments[3], x, bottom, digitWidth, thickness);
            fillIf(g, segments[4], x, y + halfHeight, thickness, halfHeight);
            fillIf(g, segments[5], x, y, thickness, halfHeight);
            fillIf(g, segments[6], x, middle, digitWidth, thickness);
            x += digitWidth + spacing;
        }
    }

    private static void fillIf(final Graphics2D g, final boolean on, final double x, final double y,
            final double width, final double height) {
        if (on) {
            g.fill(new Rectangle2D.Double(x, y, width, height));
        }
    }

    private static byte[] render(final int size) throws IOException {
        final var image = new BufferedImage(size, size, BufferedImage.TYPE_INT_ARGB);
        final var g = image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
        g.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        draw(g, size);
        g.dispose();
        final var bytes = new ByteArrayOutputStream();
        ImageIO.write(image, "png", bytes);
        return bytes.toByteArray();
    }

    private static void writePng(final Path file, final int size) throws IOException {
        Files.createDirectories(file.getParent());
        Files.write(file, render(size));
    }

    /// Writes a Windows icon whose entries are PNG images (supported since Windows Vista).
    private static void writeIco(final Path file, final int... sizes) throws IOException {
        final var pngs = new ArrayList<byte[]>();
        for (final var size : sizes) {
            pngs.add(render(size));
        }
        final var headerSize = 6 + 16 * sizes.length;
        final var total = headerSize + pngs.stream().mapToInt(png -> png.length).sum();
        final var buffer = ByteBuffer.allocate(total).order(ByteOrder.LITTLE_ENDIAN);
        buffer.putShort((short) 0).putShort((short) 1).putShort((short) sizes.length);
        var offset = headerSize;
        for (var i = 0; i < sizes.length; i++) {
            final var dimension = (byte) (sizes[i] >= 256 ? 0 : sizes[i]);
            buffer.put(dimension).put(dimension).put((byte) 0).put((byte) 0);
            buffer.putShort((short) 1).putShort((short) 32);
            buffer.putInt(pngs.get(i).length).putInt(offset);
            offset += pngs.get(i).length;
        }
        pngs.forEach(buffer::put);
        Files.createDirectories(file.getParent());
        Files.write(file, buffer.array());
    }

    /// Writes a macOS icon whose entries are PNG images.
    private static void writeIcns(final Path file) throws IOException {
        final var entries = new ByteArrayOutputStream();
        for (var i = 0; i < ICNS_SIZES.length; i++) {
            final var png = render(ICNS_SIZES[i]);
            entries.write(ICNS_TYPES[i].getBytes(StandardCharsets.US_ASCII));
            entries.write(ByteBuffer.allocate(4).putInt(8 + png.length).array());
            entries.write(png);
        }
        final var icns = new ByteArrayOutputStream();
        icns.write("icns".getBytes(StandardCharsets.US_ASCII));
        icns.write(ByteBuffer.allocate(4).putInt(8 + entries.size()).array());
        entries.writeTo(icns);
        Files.createDirectories(file.getParent());
        Files.write(file, icns.toByteArray());
    }
}
