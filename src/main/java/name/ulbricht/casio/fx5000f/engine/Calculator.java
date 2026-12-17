package name.ulbricht.casio.fx5000f.engine;

import java.util.EnumSet;
import java.util.Set;
import java.util.random.RandomGenerator;

/// The calculator: the power switch, the keys and what the display shows. The [Keyboard] finds out what
/// a key means, the [Worksheet] does it and the [Display] shows the result.
///
/// The input line on the upper display holds up to 79 steps. `EXE` carries out its calculations;
/// the result appears on the lower display. A calculation may consist of several parts separated by
/// `:`, `◢` or `⌟`. After a result, an operator key continues with the displayed value, the cursor
/// keys recall the calculation for correction, and `ENG`, `←ENG` and `←°'"` change the display of
/// the result.
///
/// A calculation with variables asks for their values first; the variable name and its current
/// value appear on the lower display. `FMLA` recalls the built-in formulas of the [FormulaLibrary],
/// which work the same way.
public final class Calculator {

    /// The maximum number of steps of the input line.
    public static final int MAX_STEPS = 79;

    private final Worksheet worksheet;
    private final Keyboard keyboard;
    private final Display display;

    private boolean switchedOn = true;
    private boolean powered = true;

    /// Creates a calculator with cleared memories, in degrees and the normal display format.
    ///
    /// @param random the source of the numbers of `Ran#`
    public Calculator(final RandomGenerator random) {
        final var modifiers = new Modifiers();
        this.worksheet = new Worksheet(modifiers, new Processor(random));
        this.keyboard = new Keyboard(modifiers, this.worksheet);
        this.display = new Display(modifiers, this.worksheet);
    }

    /// Sets the power switch on the left side of the case. Switching off keeps the memory (settings,
    /// constant and answer memory, variables, user formulas) but loses the input line and a running
    /// formula; switching on starts with a cleared display.
    ///
    /// @param on `true` for ON
    public void switchPower(final boolean on) {
        this.switchedOn = on;
        if (on) {
            powerOn();
        } else {
            powerOff();
        }
    }

    /// Switches off as the original does about six minutes after the last key press. The power switch
    /// stays ON; `AC` switches on again.
    public void autoPowerOff() {
        if (this.switchedOn) {
            powerOff();
        }
    }

    /// Tells whether the power switch is ON.
    ///
    /// @return `true` if the switch is ON
    public boolean switchedOn() {
        return this.switchedOn;
    }

    /// Tells whether the calculator is on: the switch is ON and it has not switched itself off.
    ///
    /// @return `true` if the display and the keys work
    public boolean powered() {
        return this.powered;
    }

    private void powerOff() {
        // stores a user formula being written
        this.worksheet.operation(Worksheet.Operation.RUN);
        this.keyboard.unlock();
        this.powered = false;
    }

    private void powerOn() {
        this.worksheet.operation(Worksheet.Operation.RUN);
        this.powered = true;
    }

    /// Handles a key press. While the calculator is off, only `AC` works, and only after it has switched
    /// itself off.
    ///
    /// @param key the pressed key
    public void press(final Key key) {
        if (this.powered) {
            this.keyboard.press(key);
        } else if (key == Key.AC && this.switchedOn) {
            powerOn();
        }
    }

    /// Returns the text of the upper display: the input line, the formula being carried out, the
    /// value being entered for a variable, or an error message.
    ///
    /// @return the text; empty while a result of a manual calculation is shown
    public String upper() {
        return this.powered ? this.display.upper() : "";
    }

    /// Returns the index of the first character of [#upper()] that is visible when no cursor is
    /// shown: a formula may have been shifted with the cursor keys.
    ///
    /// @return the index of the first visible character
    public int upperOffset() {
        return this.display.upperOffset();
    }

    /// Returns the position of the cursor in the text of the upper display.
    ///
    /// @return the index of the character the cursor is under, or -1 if no cursor is shown
    public int cursor() {
        return this.powered ? this.display.cursor() : -1;
    }

    /// Tells whether the cursor is shown as a frame: in insert mode, and on the selected memory in
    /// the WRT and PCL modes.
    ///
    /// @return `true` if the cursor is a frame
    public boolean insertMode() {
        return this.powered && this.display.insertMode();
    }

    /// Tells whether the cursor is shown as a block because the input line is nearly full.
    ///
    /// @return `true` from the 73rd step on, and when 6 or fewer steps of the user formula memory
    ///         are free
    public boolean blockCursor() {
        return this.display.blockCursor();
    }

    /// Returns the number on the lower display.
    ///
    /// @return the number, or `null` if the lower display is empty
    public NumberDisplay lower() {
        return this.powered ? this.display.lower() : null;
    }

    /// Returns the text of the small field at the left of the lower display: the name of a variable
    /// followed by `?` while its value is asked for, or by `=` with its value.
    ///
    /// @return three characters, or the empty string
    public String label() {
        return this.powered ? this.display.label() : "";
    }

    /// Returns the indicators that are lit.
    ///
    /// @return the indicators
    public Set<Indicator> indicators() {
        return this.powered ? this.display.indicators() : EnumSet.noneOf(Indicator.class);
    }

    /// Returns the type of the error shown.
    ///
    /// @return the error type, or `null` if no error is shown
    public ErrorType error() {
        return this.worksheet.state() == Worksheet.State.ERROR ? this.worksheet.error().type() : null;
    }

    /// Returns what the calculator keeps while switched off.
    ///
    /// @return the settings and memories
    public Memory memory() {
        return this.worksheet.memory();
    }

    /// Restores what the calculator kept while switched off.
    ///
    /// @param memory the settings and memories
    public void restore(final Memory memory) {
        this.worksheet.restore(memory);
    }
}
