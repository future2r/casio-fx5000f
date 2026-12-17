package name.ulbricht.casio.fx5000f.engine;

import name.ulbricht.casio.fx5000f.engine.Modifiers.Prefix;
import name.ulbricht.casio.fx5000f.engine.Worksheet.State;

/// Finds out what a pressed key means, by the [Modifiers] pressed before it, the calculation mode and
/// what the [Worksheet] is doing, and has the worksheet do it.
final class Keyboard {

    private final Modifiers modifiers;
    private final Worksheet worksheet;

    Keyboard(final Modifiers modifiers, final Worksheet worksheet) {
        this.modifiers = modifiers;
        this.worksheet = worksheet;
    }

    /// Handles a key press.
    void press(final Key key) {
        if (key == Key.AC && !this.modifiers.shift()) {
            this.modifiers.clear();
            this.modifiers.unlock();
            this.worksheet.allClear();
            return;
        }
        if (key == Key.SHIFT) {
            this.modifiers.toggleShift();
            return;
        }
        final var shifted = this.modifiers.takeShift();
        final var before = this.modifiers.takePrefix();
        if (key == Key.ALPHA) {
            this.modifiers.alpha(shifted);
            return;
        }
        if (this.modifiers.modeOrUnit()) {
            modeKey(key);
            return;
        }
        if (this.modifiers.letters(shifted) && alphaKey(key)) {
            return;
        }
        if (this.worksheet.state() == State.LIST) {
            listKey(key, shifted);
            return;
        }
        if (key == Key.FMLA) {
            this.worksheet.formulaKey(shifted);
            return;
        }
        switch (this.worksheet.state()) {
            case ERROR -> errorKey(key, shifted);
            case PAUSED -> pausedKey(key, shifted);
            default -> key(key, shifted, before);
        }
    }

    /// Unlocks the letters.
    void unlock() {
        this.modifiers.unlock();
    }

    /// Handles a key after `ALPHA`: a modifier such as `SML` or `GREEK`, or a key that enters a
    /// character.
    ///
    /// @return `true` if the key was used, `false` if it has its normal function
    private boolean alphaKey(final Key key) {
        if (this.modifiers.alphaModifier(key)) {
            return true;
        }
        final var step = this.modifiers.takeLetter(key);
        if (step == null) {
            return false;
        }
        switch (this.worksheet.state()) {
            case INPUT, PROMPT, RESULT -> this.worksheet.enter(step);
            default -> {
                // no input
            }
        }
        return true;
    }

    /// Handles the key after `MODE` or `SHIFT MODE`.
    private void modeKey(final Key key) {
        final var angles = this.modifiers.takeUnit();
        if (!angles) {
            final var operation = switch (key) {
                case DIGIT_1 -> Worksheet.Operation.RUN;
                case DIGIT_2 -> Worksheet.Operation.WRT;
                case DIGIT_3 -> Worksheet.Operation.PCL;
                default -> null;
            };
            if (operation != null) {
                this.worksheet.operation(operation);
                return;
            }
            final var calculation = switch (key) {
                case PLUS -> CalculationMode.COMP;
                case MINUS -> CalculationMode.BASE_N;
                case TIMES -> CalculationMode.SD;
                case DIVIDE -> CalculationMode.LR;
                default -> null;
            };
            if (calculation != null) {
                this.worksheet.calculation(calculation);
                return;
            }
        }
        switch (this.worksheet.state()) {
            case INPUT, PROMPT, RESULT -> {
                // angle units and display formats cannot be specified in the Base-n mode
                if (this.worksheet.calculation() != CalculationMode.BASE_N) {
                    enter(angles ? KeyTokens.unit(key) : KeyTokens.setting(key));
                }
            }
            default -> {
                // no input
            }
        }
    }

    /// Handles a key while a user formula memory is selected in the WRT or PCL mode.
    private void listKey(final Key key, final boolean shifted) {
        switch (key) {
            case MODE -> mode(shifted);
            case LEFT -> this.worksheet.selectMemory(-1);
            case RIGHT -> this.worksheet.selectMemory(1);
            case EXE -> this.worksheet.writeSelected();
            case DEL -> {
                if (shifted) {
                    this.worksheet.deleteAllMemories();
                }
            }
            default -> {
                // no function while selecting
            }
        }
    }

    /// Handles a key while an error message is shown.
    private void errorKey(final Key key, final boolean shifted) {
        switch (key) {
            case LEFT, RIGHT -> this.worksheet.correct();
            case MODE -> mode(shifted);
            default -> {
                // no function while an error is shown
            }
        }
    }

    /// Handles a key while an intermediate result is shown.
    private void pausedKey(final Key key, final boolean shifted) {
        switch (key) {
            case EXE -> this.worksheet.resume();
            case MODE -> mode(shifted);
            case LEFT -> this.worksheet.shiftFormula(-1);
            case RIGHT -> this.worksheet.shiftFormula(1);
            default -> {
                // no function while an intermediate result is shown
            }
        }
    }

    /// Handles `MODE` where no angle unit can be entered.
    private void mode(final boolean shifted) {
        if (!shifted) {
            this.modifiers.mode();
        }
    }

    /// Handles a key in the input, prompt or result state.
    ///
    /// @param before the prefix pressed before the key
    private void key(final Key key, final boolean shifted, final Prefix before) {
        final var calculation = this.worksheet.calculation();
        if (calculation == CalculationMode.BASE_N && KeyTokens.changedInBaseN(key, shifted)) {
            enter(KeyTokens.baseN(key, shifted));
            return;
        }
        if ((calculation == CalculationMode.SD || calculation == CalculationMode.LR) && statisticsKey(key, shifted)) {
            return;
        }
        if (key.digit() >= 0) {
            digitKey(key.digit(), shifted, before);
            return;
        }
        final var hyperbolic = before == Prefix.HYPERBOLIC || before == Prefix.INVERSE_HYPERBOLIC;
        switch (key) {
            case MODE -> {
                if (shifted) {
                    this.modifiers.unit();
                } else {
                    this.modifiers.mode();
                }
            }
            case HYP -> {
                if (!hyperbolic) {
                    this.modifiers.prefix(shifted ? Prefix.INVERSE_HYPERBOLIC : Prefix.HYPERBOLIC);
                }
            }
            case POWER -> {
                if (shifted) {
                    enter(Token.POWER);
                } else {
                    this.modifiers.prefix(Prefix.SUPERSCRIPT);
                }
            }
            case LEFT -> {
                if (shifted) {
                    this.worksheet.toggleLook();
                } else {
                    this.worksheet.cursorLeft();
                }
            }
            case RIGHT -> {
                if (shifted) {
                    this.worksheet.toggleInsert();
                } else {
                    this.worksheet.cursorRight();
                }
            }
            case DEL -> {
                if (shifted) {
                    enter(Token.MCL);
                } else {
                    this.worksheet.delete();
                }
            }
            case EXE -> {
                if (shifted) {
                    enter(Token.ANS);
                } else {
                    this.worksheet.execute();
                }
            }
            case ENG -> this.worksheet.engineering(shifted);
            case DMS -> {
                if (shifted) {
                    this.worksheet.sexagesimal();
                } else {
                    enter(Token.DMS);
                }
            }
            case SIN, COS, TAN ->
                enter(KeyTokens.trigonometric(key, shifted || before == Prefix.INVERSE_HYPERBOLIC, hyperbolic));
            default -> enter(KeyTokens.comp(key, shifted));
        }
    }

    private void digitKey(final int digit, final boolean shifted, final Prefix before) {
        if (before == Prefix.SUPERSCRIPT) {
            enter(Token.superscript(digit));
        } else if (!shifted) {
            enter(Token.digit(digit));
        } else if (digit == 0) {
            enter(Token.RND);
        }
    }

    /// Handles the keys with a special meaning in the SD and LR modes: data input and the statistical
    /// values.
    ///
    /// @return `true` if the key was handled
    private boolean statisticsKey(final Key key, final boolean shifted) {
        if (shifted) {
            final var token = KeyTokens.statistics(key);
            enter(token);
            return token != null || key == Key.SQUARE;
        }
        if (key == Key.ROOT || key == Key.POWER) {
            this.worksheet.datum(key == Key.POWER);
            return true;
        }
        return false;
    }

    /// Enters the step of a key, if it has one.
    private void enter(final Step step) {
        if (step != null) {
            this.worksheet.enter(step);
        }
    }
}
