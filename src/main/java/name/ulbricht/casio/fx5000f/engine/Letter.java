package name.ulbricht.casio.fx5000f.engine;

/// A letter in a formula: the name of a variable, its first character if indices follow (`a₁`, `v₂`), or
/// an index letter (`ʀ`).
///
/// @param symbol the letter: `A` to `Z`, `a` to `z`, a Greek letter or an index letter; in the built-in
///               formulas also a letter together with its index letters (`Uₚ`)
public record Letter(String symbol) implements Step {

    @Override
    public String text() {
        return this.symbol;
    }
}
