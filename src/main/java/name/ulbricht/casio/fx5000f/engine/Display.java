package name.ulbricht.casio.fx5000f.engine;

import name.ulbricht.casio.fx5000f.engine.Worksheet.Place;
import name.ulbricht.casio.fx5000f.engine.Worksheet.State;

import java.util.EnumSet;
import java.util.Set;

/// What the display shows of the [Worksheet] and the [Modifiers] while the calculator is on. The public
/// methods of [Calculator] with the same names describe the values.
final class Display {

    /// Characters of the upper display.
    static final int WIDTH = 14;

    /// From this number of steps on, the cursor is shown as a block.
    private static final int BLOCK_CURSOR_FROM = 72;

    /// From this number of free formula steps on, the cursor is shown as a block in the WRT mode.
    private static final int FEW_STEPS = 6;

    private final Modifiers modifiers;
    private final Worksheet worksheet;

    Display(final Modifiers modifiers, final Worksheet worksheet) {
        this.modifiers = modifiers;
        this.worksheet = worksheet;
    }

    /// Tells whether the upper display shows the formula being carried out.
    private boolean showsFormula() {
        return switch (this.worksheet.state()) {
            case PROMPT -> !this.worksheet.showsEntry();
            case RESULT, PAUSED -> {
                final var execution = this.worksheet.execution();
                yield execution != null && (execution.program().builtIn() || execution.userFormula()
                        || execution.program().message() || !this.worksheet.label().isEmpty());
            }
            default -> false;
        };
    }

    String upper() {
        if (showsFormula()) {
            return this.worksheet.execution().text();
        }
        return switch (this.worksheet.state()) {
            case INPUT, PROMPT -> this.worksheet.line().text();
            case LIST -> this.worksheet.memories().list();
            case ERROR -> errorMessage();
            default -> "";
        };
    }

    /// The error message; after the name of the memory if the error is in a user formula.
    private String errorMessage() {
        final var message = this.worksheet.error().type().message();
        if (!errorInFormula()) {
            return message;
        }
        final var name = FormulaMemories.name(this.worksheet.execution().memory());
        return name + " ".repeat(WIDTH - name.length() - message.length()) + message;
    }

    private boolean errorInFormula() {
        return this.worksheet.state() == State.ERROR && this.worksheet.place() == Place.FORMULA;
    }

    int upperOffset() {
        return showsFormula() ? this.worksheet.execution().offset() : 0;
    }

    int cursor() {
        return switch (this.worksheet.state()) {
            case INPUT -> this.worksheet.line().textBeforeCursor().length();
            case LIST -> 2 + this.worksheet.memories().selection();
            case PROMPT -> showsFormula() ? -1 : this.worksheet.line().textBeforeCursor().length();
            default -> -1;
        };
    }

    boolean insertMode() {
        return (this.worksheet.line().inserting() || this.worksheet.state() == State.LIST) && cursor() >= 0;
    }

    boolean blockCursor() {
        return this.worksheet.writing() ? this.worksheet.freeSteps() <= FEW_STEPS
                : this.worksheet.line().size() >= BLOCK_CURSOR_FROM;
    }

    NumberDisplay lower() {
        if (this.worksheet.state() == State.LIST) {
            return number(this.worksheet.freeSteps());
        }
        if (this.worksheet.writing()) {
            return number(this.worksheet.line().cursor());
        }
        if (errorInFormula()) {
            // the step number the WRT mode shows at the error
            return number(this.worksheet.error().position());
        }
        return this.worksheet.state() == State.INPUT && !this.worksheet.line().isEmpty() ? null
                : this.worksheet.lower();
    }

    private static NumberDisplay number(final int steps) {
        return new NumberDisplay(String.valueOf(steps), "");
    }

    String label() {
        if (this.worksheet.state() == State.LIST || this.worksheet.writing() || errorInFormula()) {
            return " S=";
        }
        return switch (this.worksheet.state()) {
            case PROMPT, RESULT, PAUSED -> this.worksheet.label();
            default -> "";
        };
    }

    Set<Indicator> indicators() {
        final var indicators = EnumSet.noneOf(Indicator.class);
        this.modifiers.addIndicators(indicators);
        switch (this.worksheet.operation()) {
            case WRT -> indicators.add(Indicator.WRT);
            case PCL -> indicators.add(Indicator.PCL);
            default -> {
                // no indicator in the RUN mode
            }
        }
        if (this.worksheet.state() == State.PAUSED) {
            indicators.add(Indicator.DISP);
        }
        addSettings(indicators);
        return indicators;
    }

    /// Adds the indicators of the calculation mode, the number system, the display format and the angle
    /// unit.
    private void addSettings(final Set<Indicator> indicators) {
        final var processor = this.worksheet.processor();
        final var calculation = this.worksheet.calculation();
        switch (calculation) {
            case BASE_N -> indicators.add(switch (processor.radix()) {
                case BINARY -> Indicator.BINARY;
                case OCTAL -> Indicator.OCTAL;
                case DECIMAL -> Indicator.DECIMAL;
                case HEXADECIMAL -> Indicator.HEXADECIMAL;
            });
            case SD -> indicators.add(Indicator.SD);
            case LR -> indicators.add(Indicator.LR);
            default -> {
                // no indicator in the COMP mode
            }
        }
        switch (processor.format().mode()) {
            case FIX -> indicators.add(Indicator.FIX);
            case SCI -> indicators.add(Indicator.SCI);
            default -> {
                // no indicator
            }
        }
        if (calculation != CalculationMode.BASE_N) {
            indicators.add(switch (processor.angleUnit()) {
                case DEGREES -> Indicator.DEGREES;
                case RADIANS -> Indicator.RADIANS;
                case GRADS -> Indicator.GRADS;
            });
        }
    }
}
