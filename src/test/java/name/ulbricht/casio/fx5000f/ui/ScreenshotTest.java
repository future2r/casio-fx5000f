package name.ulbricht.casio.fx5000f.ui;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

import javax.imageio.ImageIO;

import javafx.application.Platform;
import javafx.scene.image.Image;

import name.ulbricht.casio.fx5000f.engine.Calculator;
import name.ulbricht.casio.fx5000f.engine.Key;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfSystemProperty;

/// Renders the calculator in a few states into PNG files for visual checks:
/// `mvnw test -Dtest=ScreenshotTest -Dshots=<dir>`; and the picture at the top of the README:
/// `mvnw test -Dtest=ScreenshotTest -Dscreenshot=docs/screenshot.png`.
class ScreenshotTest {

    /// The scene of the README: the result of the built-in formula 62, the Doppler effect.
    private static final String README_SCENE = "DIGIT_6 DIGIT_2 FMLA DIGIT_5 DIGIT_2 DIGIT_2 EXE "
            + "DIGIT_3 DIGIT_4 DIGIT_0 EXE DIGIT_8 EXE DIGIT_1 DIGIT_2 EXE";

    /// Key sequences in the notation of the engine tests: names of [Key] or numbers.
    private static final Map<String, String> SCENES = new LinkedHashMap<>();

    static {
        SCENES.put("cleared", "");
        SCENES.put("off", "DIGIT_1 PLUS DIGIT_2 OFF");
        SCENES.put("input", "DIGIT_2 PLUS DIGIT_3 TIMES OPEN LOG SIN DIGIT_2 SHIFT EXP SQUARE SHIFT MODE DIGIT_5");
        SCENES.put("result", "DIGIT_2 PLUS DIGIT_3 TIMES OPEN LOG SIN DIGIT_2 SHIFT EXP SQUARE SHIFT MODE DIGIT_5 "
                + "PLUS DIGIT_6 POINT DIGIT_8 CLOSE EXE");
        SCENES.put("exponent", "DIGIT_4 POINT DIGIT_5 EXP DIGIT_7 DIGIT_5 TIMES NEGATE DIGIT_2 POINT DIGIT_3 EXP "
                + "NEGATE DIGIT_7 DIGIT_9 EXE");
        SCENES.put("fix", "DIGIT_1 DIVIDE DIGIT_7 EXE MODE DIGIT_7 DIGIT_4 EXE SHIFT");
        SCENES.put("sexagesimal", "SHIFT TAN DIGIT_0 POINT DIGIT_7 DIGIT_4 DIGIT_1 EXE SHIFT DMS");
        SCENES.put("error", "DIGIT_1 DIGIT_4 DIVIDE DIGIT_0 TIMES DIGIT_2 EXE");
        SCENES.put("formula-prompt", "DIGIT_6 DIGIT_2 FMLA DIGIT_5 DIGIT_2 DIGIT_2 EXE DIGIT_3 DIGIT_4 DIGIT_0 EXE "
                + "DIGIT_8 EXE");
        SCENES.put("formula-disp", "DIGIT_1 FMLA DIGIT_2 EXE DIGIT_1 EXE NEGATE DIGIT_1 DIGIT_0 EXE EXE");
        SCENES.put("formula-shifted", "DIGIT_4 DIGIT_1 FMLA RIGHT RIGHT");
        SCENES.put("formula-greek", "DIGIT_2 DIGIT_1 FMLA DIGIT_3 EXE");
        SCENES.put("wrt-list", "MODE DIGIT_2 RIGHT EXE DIGIT_1 MODE DIGIT_2 RIGHT RIGHT");
        SCENES.put("wrt-edit", "DIGIT_5 DIGIT_4 FMLA MODE DIGIT_2 EXE DIGIT_3 STORE ALPHA COLON DIGIT_7 COLON FMLA "
                + "PLUS DIGIT_1 DIGIT_0");
        SCENES.put("base-n", "MODE MINUS SQUARE EXE ENG DIGIT_2 TAN TAN TAN COS SIN EXE");
        SCENES.put("sd", "MODE TIMES DIGIT_5 DIGIT_5 ROOT DIGIT_5 DIGIT_1 ROOT SHIFT DIGIT_3 EXE");
        SCENES.put("long", "DIGIT_1 DIGIT_2 DIGIT_3 DIGIT_4 PLUS DIGIT_5 DIGIT_6 DIGIT_7 DIGIT_8 PLUS DIGIT_9 DIGIT_8 "
                + "DIGIT_7 DIGIT_6 PLUS DIGIT_5 DIGIT_4 DIGIT_3 LEFT LEFT LEFT LEFT LEFT LEFT LEFT LEFT LEFT LEFT "
                + "LEFT LEFT LEFT LEFT LEFT LEFT SHIFT RIGHT HYP");
    }

    @Test
    @EnabledIfSystemProperty(named = "shots", matches = ".+")
    void renderScenes() throws Exception {
        final var dir = Path.of(System.getProperty("shots"));
        Files.createDirectories(dir);
        onFxThread(() -> {
            for (final var scene : SCENES.entrySet()) {
                render(scene.getValue(), 603, 1089, dir.resolve(scene.getKey() + ".png"));
            }
        });
    }

    @Test
    @EnabledIfSystemProperty(named = "screenshot", matches = ".+")
    void renderReadmeScreenshot() throws Exception {
        final var file = Path.of(System.getProperty("screenshot"));
        if (file.getParent() != null) {
            Files.createDirectories(file.getParent());
        }
        onFxThread(() -> render(README_SCENE, 482, 870, file));
    }

    /// Something to do on the JavaFX application thread.
    @FunctionalInterface
    private interface FxTask {
        void run() throws IOException;
    }

    private static void onFxThread(final FxTask task) throws Exception {
        try {
            Platform.startup(() -> { });
        } catch (final IllegalStateException e) {
            // the toolkit is already running
        }
        final var done = new CompletableFuture<Void>();
        Platform.runLater(() -> {
            try {
                task.run();
                done.complete(null);
            } catch (final IOException | RuntimeException e) {
                done.completeExceptionally(e);
            }
        });
        done.get(60, TimeUnit.SECONDS);
    }

    /// Presses the keys of a scene on a new calculator and renders its view.
    private static void render(final String keys, final double width, final double height, final Path file)
            throws IOException {
        final var calculator = new Calculator(new Random(1));
        for (final var key : keys.split(" ")) {
            if (key.equals("OFF")) {
                calculator.switchPower(false);
            } else if (!key.isEmpty()) {
                calculator.press(Key.valueOf(key));
            }
        }
        final var view = new CalculatorView(calculator);
        write(view.render(width, height), file);
        view.dispose();
    }

    private static void write(final Image image, final Path file) throws IOException {
        final var width = (int) image.getWidth();
        final var height = (int) image.getHeight();
        final var reader = image.getPixelReader();
        final var out = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        for (var y = 0; y < height; y++) {
            for (var x = 0; x < width; x++) {
                out.setRGB(x, y, reader.getArgb(x, y));
            }
        }
        ImageIO.write(out, "png", file.toFile());
    }
}
