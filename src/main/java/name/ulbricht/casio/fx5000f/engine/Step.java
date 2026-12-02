package name.ulbricht.casio.fx5000f.engine;

/// One step of the input line: what a single key operation enters, shown as one unit on the upper
/// display. The cursor moves by steps, and the input line holds at most 79 of them.
public sealed interface Step permits Token, Literal, Letter {

    /// Returns the characters shown on the upper display.
    ///
    /// @return the display text, at least one character
    String text();
}
