package name.ulbricht.casio.fx5000f;

import java.util.Random;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

import name.ulbricht.casio.fx5000f.engine.Calculator;
import name.ulbricht.casio.fx5000f.ui.CalculatorView;

/// JavaFX application class of the Casio fx-5000F simulation: shows the calculator in a window and
/// keeps its memory between runs.
public final class CasioFx5000fApp extends Application {

    private final PermanentMemory memory = new PermanentMemory();
    private final Calculator calculator = new Calculator(new Random());
    private CalculatorView view;

    /// Creates the application; called by the JavaFX launcher.
    public CasioFx5000fApp() {
    }

    /// Restores the memory and shows the calculator.
    @Override
    public void start(final Stage primaryStage) {
        this.calculator.restore(this.memory.load());
        this.view = new CalculatorView(this.calculator);
        final var scene = new Scene(this.view);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Casio fx-5000F");
        AppIcons.apply(primaryStage);
        primaryStage.show();
        // the window may not be made smaller than the minimum size of the calculator
        primaryStage.setMinWidth(primaryStage.getWidth() - scene.getWidth() + this.view.minWidth(-1));
        primaryStage.setMinHeight(primaryStage.getHeight() - scene.getHeight() + this.view.minHeight(-1));
        this.view.requestFocus();
    }

    /// Saves the memory, like the battery-backed memory of the original.
    @Override
    public void stop() {
        if (this.view != null) {
            this.view.dispose();
            this.memory.save(this.calculator.memory());
        }
    }
}
