package name.ulbricht.casio.fx5000f.engine;

import java.util.Set;

/// The keys pressed before another one to change its meaning: `SHIFT`, `ALPHA` with its modifiers,
/// `MODE`, `SHIFT MODE`, `xⁿ` and `hyp`.
final class Modifiers {

    /// A key that changes the meaning of the next key only; `SHIFT` may stand between the two.
    enum Prefix {
        /// No such key.
        NONE,
        /// `xⁿ`: a digit is entered as exponent.
        SUPERSCRIPT,
        /// `hyp`: a trigonometric key enters a hyperbolic function.
        HYPERBOLIC,
        /// `SHIFT hyp`: a trigonometric key enters an inverse hyperbolic function.
        INVERSE_HYPERBOLIC
    }

    private boolean shift;
    private boolean alpha;
    private boolean alphaLock;
    private KeyTokens.AlphaMode alphaMode = KeyTokens.AlphaMode.CAPITAL;
    private Prefix prefix = Prefix.NONE;
    private boolean mode;
    private boolean unit;

    boolean shift() {
        return this.shift;
    }

    void toggleShift() {
        this.shift = !this.shift;
    }

    /// Returns whether `SHIFT` was pressed, and ends it.
    boolean takeShift() {
        final var shifted = this.shift;
        this.shift = false;
        return shifted;
    }

    void prefix(final Prefix next) {
        this.prefix = next;
    }

    /// Returns the prefix, and ends it.
    Prefix takePrefix() {
        final var before = this.prefix;
        this.prefix = Prefix.NONE;
        return before;
    }

    /// Handles `ALPHA`; with `SHIFT` it locks the letters.
    void alpha(final boolean shifted) {
        if (shifted) {
            this.alphaLock = !this.alphaLock;
            this.alpha = false;
        } else if (this.alphaLock) {
            this.alphaLock = false;
        } else {
            this.alpha = !this.alpha;
        }
        this.alphaMode = KeyTokens.AlphaMode.CAPITAL;
    }

    /// Tells whether the next key enters a letter. While the letters are locked, `SHIFT` still gives a
    /// key its shifted function, such as `=`.
    boolean letters(final boolean shifted) {
        return this.alpha || this.alphaLock && !shifted;
    }

    /// Handles a key after `ALPHA` that may be a modifier such as `SML` or `GREEK`.
    ///
    /// @return `true` if it is one
    boolean alphaModifier(final Key key) {
        final var modifier = this.alphaMode == KeyTokens.AlphaMode.CAPITAL ? KeyTokens.alphaModifier(key) : null;
        if (modifier == null) {
            return false;
        }
        this.alphaMode = modifier;
        return true;
    }

    /// Returns the step a key enters after `ALPHA`, or `null` if it enters none, and ends `ALPHA`.
    Step takeLetter(final Key key) {
        final var step = KeyTokens.alpha(key, this.alphaMode);
        this.alphaMode = KeyTokens.AlphaMode.CAPITAL;
        this.alpha = false;
        return step;
    }

    /// Handles `MODE`: the next key selects a mode.
    void mode() {
        this.mode = true;
    }

    /// Handles `SHIFT MODE`: the next key enters an angle unit.
    void unit() {
        this.unit = true;
    }

    /// Tells whether the next key selects a mode or an angle unit.
    boolean modeOrUnit() {
        return this.mode || this.unit;
    }

    /// Returns whether the next key enters an angle unit rather than selects a mode, and ends both.
    boolean takeUnit() {
        final var angles = this.unit;
        this.mode = false;
        this.unit = false;
        return angles;
    }

    /// Ends all modifiers except the locked letters.
    void clear() {
        this.shift = false;
        this.alpha = false;
        this.alphaMode = KeyTokens.AlphaMode.CAPITAL;
        this.prefix = Prefix.NONE;
        this.mode = false;
        this.unit = false;
    }

    /// Unlocks the letters.
    void unlock() {
        this.alphaLock = false;
    }

    /// Adds the indicators of the active modifiers.
    void addIndicators(final Set<Indicator> indicators) {
        if (this.shift) {
            indicators.add(Indicator.SHIFT);
        }
        if (modeOrUnit()) {
            indicators.add(Indicator.MODE);
        }
        if (this.alpha || this.alphaLock) {
            indicators.add(Indicator.ALPHA);
        }
        switch (this.prefix) {
            case SUPERSCRIPT -> indicators.add(Indicator.POWER);
            case HYPERBOLIC, INVERSE_HYPERBOLIC -> indicators.add(Indicator.HYP);
            default -> {
                // no indicator
            }
        }
    }
}
