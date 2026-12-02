package name.ulbricht.casio.fx5000f;

import javafx.application.Application;

/// Entry point.
public final class Main {

    private Main() {
    }

    /// Launches the JavaFX application.
    ///
    /// @param args command line arguments, passed on to JavaFX
    public static void main(final String[] args) {
        Application.launch(CasioFx5000fApp.class, args);
    }
}
