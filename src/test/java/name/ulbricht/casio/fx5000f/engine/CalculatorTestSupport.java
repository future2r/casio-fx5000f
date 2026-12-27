package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.Random;

/// Base of the tests that drive a calculator with key sequences, starting in degrees.
abstract class CalculatorTestSupport {

    /// Characters of the upper display.
    private static final int CHARACTERS = 14;

    /// The calculator under test, with a fixed random seed.
    private final Calculator calculator = new Calculator(new Random(1));

    /// Returns the calculator under test.
    protected Calculator calculator() {
        return this.calculator;
    }

    /// Returns the contents of a constant memory of the calculator under test.
    protected BigDecimal constant(final int index) {
        return this.calculator.memory().constants().get(index);
    }

    /// Presses keys.
    protected void press(final String keys) {
        Keys.press(this.calculator, keys);
    }

    /// Presses keys and checks the lower display.
    protected void shows(final String keys, final String expected) {
        press(keys);
        assertEquals(expected, String.valueOf(this.calculator.lower()), keys);
    }

    /// Presses keys and checks the upper display.
    protected void input(final String keys, final String expected) {
        press(keys);
        assertEquals(expected, this.calculator.upper(), keys);
    }

    /// Returns the part of the upper display that is visible, without trailing blanks.
    static String visibleUpper(final Calculator calculator) {
        final var text = calculator.upper();
        final var cursor = calculator.cursor();
        final var offset = cursor < 0 ? calculator.upperOffset() : Math.max(0, cursor - (CHARACTERS - 1));
        final var start = Math.min(offset, text.length());
        return text.substring(start, Math.min(text.length(), start + CHARACTERS)).stripTrailing();
    }

    /// Presses keys and checks the visible part of the upper display, the variable field and the number.
    protected void displays(final String keys, final String upper, final String label, final String lower) {
        press(keys);
        assertEquals(upper, visibleUpper(this.calculator), keys);
        assertEquals(label, this.calculator.label().strip(), keys);
        assertEquals(lower, String.valueOf(this.calculator.lower()), keys);
    }

    /// Checks a whole calculation from a cleared state.
    protected void calculates(final String keys, final String expected) {
        press("AC");
        shows(keys, expected);
    }
}
