package name.ulbricht.casio.fx5000f.engine;

/// A letter in a formula: the name of a variable, or its first character if index digits follow
/// (`a₁`, `v₂`).
///
/// @param symbol the letter: `A` to `Z`, `a` to `z` or a Greek letter
public record Letter(String symbol) implements Step {

    @Override
    public String text() {
        return this.symbol;
    }
}
