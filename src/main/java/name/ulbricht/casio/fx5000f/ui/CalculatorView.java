package name.ulbricht.casio.fx5000f.ui;

import java.util.List;
import java.util.Set;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.WritableImage;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import name.ulbricht.casio.fx5000f.engine.Calculator;
import name.ulbricht.casio.fx5000f.engine.Indicator;
import name.ulbricht.casio.fx5000f.engine.Key;

/// Shows the calculator and operates it with the mouse and the PC keyboard. The case is scaled to
/// the size of the view, keeping its proportions.
public final class CalculatorView extends Region {

    /// Scale of the preferred size: about 460 × 830 pixels.
    private static final double PREFERRED_SCALE = 0.38;

    /// Scale of the minimum size.
    private static final double MINIMUM_SCALE = 0.25;

    private static final Color BACKGROUND = Color.web("#2d2e31");
    private static final double MARGIN = 12;
    private static final Duration BLINK = Duration.millis(500);
    private static final Duration KEY_FLASH = Duration.millis(120);

    /// How long a cursor key must be held down with the mouse before it repeats, and how often it repeats.
    private static final Duration REPEAT_DELAY = Duration.millis(500);
    private static final Duration REPEAT_PERIOD = Duration.millis(80);

    /// The calculator switches itself off about six minutes after the last operation.
    private static final Duration AUTO_POWER_OFF = Duration.minutes(6);

    private final Calculator calculator;
    private final Canvas canvas = new Canvas();
    private final Lcd lcd = new Lcd();
    private final Timeline blinker;
    private final PauseTransition release = new PauseTransition(KEY_FLASH);
    private final Timeline repeater;
    private final PauseTransition autoPowerOff = new PauseTransition(AUTO_POWER_OFF);

    private boolean blink = true;
    private Key pressed;

    /// Creates the view.
    ///
    /// @param calculator the calculator to show and operate
    public CalculatorView(final Calculator calculator) {
        this.calculator = calculator;
        getChildren().add(this.canvas);
        setFocusTraversable(true);
        this.blinker = new Timeline(new KeyFrame(BLINK, _ -> {
            this.blink = !this.blink;
            draw();
        }));
        this.blinker.setCycleCount(Timeline.INDEFINITE);
        this.blinker.play();
        this.release.setOnFinished(_ -> {
            this.pressed = null;
            draw();
        });
        this.repeater = new Timeline(new KeyFrame(REPEAT_PERIOD, _ -> press(this.pressed)));
        this.repeater.setCycleCount(Timeline.INDEFINITE);
        this.repeater.setDelay(REPEAT_DELAY);
        this.autoPowerOff.setOnFinished(_ -> {
            this.calculator.autoPowerOff();
            draw();
        });
        this.autoPowerOff.play();
        setOnMousePressed(this::mousePressed);
        setOnMouseReleased(_ -> {
            this.repeater.stop();
            this.pressed = null;
            draw();
        });
        addEventHandler(KeyEvent.KEY_PRESSED, event -> keyboard(event, KeyboardShortcuts.pressed(event,
                this.calculator.indicators())));
        addEventHandler(KeyEvent.KEY_TYPED, event -> keyboard(event, KeyboardShortcuts.typed(event,
                this.calculator.indicators())));
    }

    private void mousePressed(final MouseEvent event) {
        requestFocus();
        this.repeater.stop();
        final var scale = scale();
        final var x = (event.getX() - offsetX(scale)) / scale;
        final var y = (event.getY() - offsetY(scale)) / scale;
        if (CaseLayout.onSwitch(x, y)) {
            this.calculator.switchPower(!this.calculator.switchedOn());
            this.autoPowerOff.playFromStart();
            draw();
            return;
        }
        final var key = CaseLayout.keyAt(x, y);
        if (key != null) {
            this.release.stop();
            this.pressed = key.key();
            final var repeats = repeats(key.key(), this.calculator.indicators());
            press(key.key());
            if (repeats) {
                this.repeater.playFromStart();
            }
        }
    }

    /// Tells whether a key held down repeats: the cursor keys, unless they have their shifted function.
    static boolean repeats(final Key key, final Set<Indicator> active) {
        return (key == Key.LEFT || key == Key.RIGHT) && !active.contains(Indicator.SHIFT);
    }

    private void keyboard(final KeyEvent event, final List<Key> keys) {
        if (keys.isEmpty()) {
            return;
        }
        event.consume();
        this.repeater.stop();
        keys.forEach(this::press);
        this.pressed = keys.getLast();
        this.release.playFromStart();
        draw();
    }

    private void press(final Key key) {
        this.calculator.press(key);
        // keep the cursor visible while typing
        this.blink = true;
        this.blinker.playFromStart();
        this.autoPowerOff.playFromStart();
        draw();
    }

    /// Stops the blinking of the cursor, the repetition of a key and the automatic power off.
    public void dispose() {
        this.blinker.stop();
        this.repeater.stop();
        this.release.stop();
        this.autoPowerOff.stop();
    }

    @Override
    protected void layoutChildren() {
        this.canvas.setWidth(getWidth());
        this.canvas.setHeight(getHeight());
        draw();
    }

    @Override
    protected double computePrefWidth(final double height) {
        return CaseLayout.WIDTH * PREFERRED_SCALE + 2 * MARGIN;
    }

    @Override
    protected double computePrefHeight(final double width) {
        return CaseLayout.HEIGHT * PREFERRED_SCALE + 2 * MARGIN;
    }

    @Override
    protected double computeMinWidth(final double height) {
        return CaseLayout.WIDTH * MINIMUM_SCALE + 2 * MARGIN;
    }

    @Override
    protected double computeMinHeight(final double width) {
        return CaseLayout.HEIGHT * MINIMUM_SCALE + 2 * MARGIN;
    }

    private double scale() {
        return Math.max(0.01, Math.min((getWidth() - 2 * MARGIN) / CaseLayout.WIDTH,
                (getHeight() - 2 * MARGIN) / CaseLayout.HEIGHT));
    }

    private double offsetX(final double scale) {
        return (getWidth() - CaseLayout.WIDTH * scale) / 2;
    }

    private double offsetY(final double scale) {
        return (getHeight() - CaseLayout.HEIGHT * scale) / 2;
    }

    private void draw() {
        final var g = this.canvas.getGraphicsContext2D();
        g.setFill(BACKGROUND);
        g.fillRect(0, 0, this.canvas.getWidth(), this.canvas.getHeight());
        final var scale = scale();
        g.save();
        g.translate(offsetX(scale), offsetY(scale));
        g.scale(scale, scale);
        CasePainter.draw(g, this.pressed, this.calculator.switchedOn());
        g.translate(CaseLayout.LCD_X, CaseLayout.LCD_Y);
        this.lcd.draw(g, this.calculator, this.blink);
        g.restore();
    }

    /// Renders the view into an image, with the cursor visible.
    ///
    /// @param width  width of the image
    /// @param height height of the image
    /// @return the image
    WritableImage render(final double width, final double height) {
        resize(width, height);
        this.blink = true;
        layoutChildren();
        return this.canvas.snapshot(null, null);
    }
}
