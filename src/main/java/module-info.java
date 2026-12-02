/// Simulation of the CASIO fx-5000F scientific formula calculator.
module name.ulbricht.casio.fx5000f {
    requires javafx.controls;
    // java.util.prefs for the settings and the permanent memory
    requires java.prefs;

    // Only the JavaFX launcher needs access, to create the application class
    exports name.ulbricht.casio.fx5000f to javafx.graphics;
}
