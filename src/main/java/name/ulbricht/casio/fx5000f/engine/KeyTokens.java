package name.ulbricht.casio.fx5000f.engine;

/// What the keys enter: the steps printed on and around each key, by calculation mode and by the
/// modifier keys pressed before it.
final class KeyTokens {

    /// What the next key enters after `ALPHA` and one of its modifiers.
    enum AlphaMode {
        /// A capital letter.
        CAPITAL,
        /// A lower case letter (`SML`).
        SMALL,
        /// A Greek letter (`GREEK`).
        GREEK,
        /// A capital as index of a variable name.
        CAPITAL_INDEX,
        /// A lower case letter as index of a variable name.
        SMALL_INDEX,
        /// A digit as index of a variable name.
        DIGIT_INDEX,
        /// A scientific constant (`CONST`).
        CONSTANT
    }

    private KeyTokens() {
    }

    /// Returns the mode a key selects directly after `ALPHA`, or `null` if it is no modifier.
    static AlphaMode alphaModifier(final Key key) {
        return switch (key) {
            case COLON -> AlphaMode.SMALL;
            case ENG -> AlphaMode.GREEK;
            case SQRT -> AlphaMode.CAPITAL_INDEX;
            case SQUARE -> AlphaMode.SMALL_INDEX;
            case LOG -> AlphaMode.DIGIT_INDEX;
            case LN -> AlphaMode.CONSTANT;
            default -> null;
        };
    }

    /// Returns the step a key enters after `ALPHA` in a mode, or `null` if it enters none.
    static Step alpha(final Key key, final AlphaMode mode) {
        return switch (mode) {
            case CONSTANT -> constant(key);
            case DIGIT_INDEX -> key.digit() >= 0 ? Token.index(key.digit()) : null;
            case GREEK -> Characters.greek(key) == 0 ? null : new Letter(String.valueOf(Characters.greek(key)));
            default -> {
                final var symbol = mode == AlphaMode.CAPITAL ? symbol(key) : null;
                if (symbol != null) {
                    yield symbol;
                }
                final var letter = Characters.letter(key);
                final var c = switch (mode) {
                    case SMALL -> Character.toLowerCase(letter);
                    case CAPITAL_INDEX -> letter == 0 ? '\0' : Characters.index(letter);
                    case SMALL_INDEX -> letter == 0 ? '\0' : Characters.index(Character.toLowerCase(letter));
                    default -> letter;
                };
                yield c == 0 ? null : new Letter(String.valueOf(c));
            }
        };
    }

    /// Returns the character other than a letter that a key enters after `ALPHA`, or `null`.
    private static Token symbol(final Key key) {
        return switch (key) {
            case FMLA -> Token.SPACE;
            case PROG -> Token.QUOTE;
            case POINT -> Token.OPEN_BRACKET;
            case EXP -> Token.CLOSE_BRACKET;
            default -> null;
        };
    }

    /// Returns the scientific constant of a key after `ALPHA CONST`, or `null`.
    private static Token constant(final Key key) {
        return switch (key) {
            case DIGIT_1 -> Token.LIGHT_SPEED;
            case DIGIT_2 -> Token.PLANCK;
            case DIGIT_3 -> Token.GRAVITATION;
            case DIGIT_4 -> Token.ELEMENTARY_CHARGE;
            case DIGIT_5 -> Token.ELECTRON_MASS;
            case DIGIT_6 -> Token.ATOMIC_MASS;
            case DIGIT_7 -> Token.AVOGADRO;
            case DIGIT_8 -> Token.BOLTZMANN;
            case DIGIT_9 -> Token.MOLAR_VOLUME;
            case PLUS -> Token.FREE_FALL;
            case MINUS -> Token.GAS_CONSTANT;
            case TIMES -> Token.PERMITTIVITY;
            case DIVIDE -> Token.PERMEABILITY;
            default -> null;
        };
    }

    /// Tells whether a key has its own meaning in the Base-n mode: number systems, hexadecimal digits,
    /// logical operations, or none, as scientific functions are not available. The other keys work as
    /// in the COMP mode.
    static boolean changedInBaseN(final Key key, final boolean shifted) {
        return switch (key) {
            case LOG, LN, SQRT, SQUARE, RECIPROCAL, DMS, HYP, SIN, COS, TAN, NEGATE, ENG, POWER, ROOT, POINT,
                    EXP -> true;
            case DIGIT_0 -> shifted;
            default -> false;
        };
    }

    /// Returns the token of a key [changed in the Base-n mode][#changedInBaseN(Key, boolean)], or
    /// `null` if the key has no function there.
    static Token baseN(final Key key, final boolean shifted) {
        return switch (key) {
            case LOG -> shifted ? Token.BINARY_VALUE : Token.BIN;
            case LN -> shifted ? Token.OCTAL_VALUE : Token.OCT;
            case SQRT -> shifted ? Token.DECIMAL_VALUE : Token.DEC;
            case SQUARE -> shifted ? Token.HEXADECIMAL_VALUE : Token.HEX;
            case RECIPROCAL -> Token.HEX_A;
            case DMS -> Token.HEX_B;
            case HYP -> Token.HEX_C;
            case SIN -> Token.HEX_D;
            case COS -> Token.HEX_E;
            case TAN -> Token.HEX_F;
            case NEGATE -> shifted ? Token.EQUALS : Token.NEG;
            case ENG -> shifted ? Token.XOR : Token.NOT;
            case POWER -> shifted ? null : Token.AND;
            case ROOT -> shifted ? null : Token.OR;
            default -> null;
        };
    }

    /// Returns the token of a key after `SHIFT` that differs in the SD and LR modes from the COMP mode,
    /// or `null`.
    static Token statistics(final Key key) {
        return switch (key) {
            case DIGIT_1 -> Token.MEAN_X;
            case DIGIT_2 -> Token.POPULATION_DEVIATION_X;
            case DIGIT_3 -> Token.SAMPLE_DEVIATION_X;
            case DIGIT_4 -> Token.MEAN_Y;
            case DIGIT_5 -> Token.POPULATION_DEVIATION_Y;
            case DIGIT_6 -> Token.SAMPLE_DEVIATION_Y;
            case DIGIT_7 -> Token.REGRESSION_A;
            case DIGIT_8 -> Token.REGRESSION_B;
            case DIGIT_9 -> Token.CORRELATION;
            case TIMES -> Token.ESTIMATE_X;
            case DIVIDE -> Token.ESTIMATE_Y;
            case OPEN -> Token.COMMA;
            case CLOSE -> Token.SEMICOLON;
            case AC -> Token.SCL;
            // DT takes the place of the root; Abs and ∛ cannot be used in these modes
            case ROOT -> Token.ROOT;
            default -> null;
        };
    }

    /// Returns the token of a key in the COMP mode, or `null` if the key has no function or is handled
    /// by the [Keyboard] itself.
    static Token comp(final Key key, final boolean shifted) {
        return switch (key) {
            case POINT -> shifted ? Token.RANDOM : Token.POINT;
            case EXP -> shifted ? Token.PI : Token.EXP;
            case PLUS -> shifted ? null : Token.PLUS;
            case MINUS -> shifted ? null : Token.MINUS;
            case TIMES -> shifted ? null : Token.TIMES;
            case DIVIDE -> shifted ? null : Token.DIVIDE;
            case SQRT -> shifted ? null : Token.SQRT;
            case SQUARE -> shifted ? Token.ABS : Token.SQUARE;
            case LOG -> shifted ? Token.TEN_POWER : Token.LOG;
            case LN -> shifted ? Token.E_POWER : Token.LN;
            case RECIPROCAL -> shifted ? Token.FACTORIAL : Token.RECIPROCAL;
            case NEGATE -> shifted ? Token.EQUALS : Token.NEGATE;
            case STORE -> shifted ? Token.CONTINUE : Token.STORE;
            case OPEN -> shifted ? null : Token.OPEN;
            case CLOSE -> shifted ? null : Token.CLOSE;
            case ROOT -> shifted ? Token.CBRT : Token.ROOT;
            case COLON -> shifted ? Token.DISPLAY : Token.COLON;
            case PROG -> shifted ? Token.CONSTANT_MEMORY : Token.PROG;
            default -> null;
        };
    }

    /// Returns the display format or angle unit a key selects after `MODE`, or `null`.
    static Token setting(final Key key) {
        return switch (key) {
            case DIGIT_4 -> Token.DEG;
            case DIGIT_5 -> Token.RAD;
            case DIGIT_6 -> Token.GRA;
            case DIGIT_7 -> Token.FIX;
            case DIGIT_8 -> Token.SCI;
            case DIGIT_9 -> Token.NORM;
            default -> null;
        };
    }

    /// Returns the angle unit a key enters behind a number after `SHIFT MODE`, or `null`.
    static Token unit(final Key key) {
        return switch (key) {
            case DIGIT_4 -> Token.UNIT_DEGREES;
            case DIGIT_5 -> Token.UNIT_RADIANS;
            case DIGIT_6 -> Token.UNIT_GRADS;
            default -> null;
        };
    }

    /// Returns the function of `sin`, `cos` or `tan`.
    static Token trigonometric(final Key key, final boolean inverse, final boolean hyperbolic) {
        final Token[] tokens;
        if (hyperbolic) {
            tokens = inverse ? new Token[] {Token.ASINH, Token.ACOSH, Token.ATANH}
                    : new Token[] {Token.SINH, Token.COSH, Token.TANH};
        } else {
            tokens = inverse ? new Token[] {Token.ASIN, Token.ACOS, Token.ATAN}
                    : new Token[] {Token.SIN, Token.COS, Token.TAN};
        }
        return tokens[key.ordinal() - Key.SIN.ordinal()];
    }
}
