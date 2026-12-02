package name.ulbricht.casio.fx5000f;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/// JavaFX application class of the Casio fx-5000F simulation: shows the calculator in a window.
public final class CasioFx5000fApp extends Application {

    /// Width of the window content in pixels, in the proportions of the real case (7.1 × 13 cm).
    private static final double WIDTH = 355;

    /// Height of the window content in pixels.
    private static final double HEIGHT = 650;

    /// Colour of the dark upper part of the case.
    private static final Color CASE = Color.web("#1c1c1e");

    /// Creates the application; called by the JavaFX launcher.
    public CasioFx5000fApp() {
    }

    /// Shows the primary stage.
    @Override
    public void start(final Stage primaryStage) {
        final var root = new StackPane();
        final var scene = new Scene(root, WIDTH, HEIGHT, CASE);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Casio fx-5000F");
        primaryStage.setResizable(false);
        AppIcons.apply(primaryStage);
        primaryStage.show();
    }
}
