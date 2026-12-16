package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.util.Random;

/// Base of the tests that drive a calculator with key sequences, starting in degrees.
abstract class CalculatorTestSupport {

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

    /// Presses keys and checks the visible part of the upper display, the variable field and the number.
    protected void displays(final String keys, final String upper, final String label, final String lower) {
        press(keys);
        final var text = this.calculator.upper();
        final var start = this.calculator.cursor() < 0 ? this.calculator.upperOffset()
                : Math.max(0, this.calculator.cursor() - 13);
        assertEquals(upper, text.substring(start, Math.min(text.length(), start + 14)).stripTrailing(), keys);
        assertEquals(label, this.calculator.label().strip(), keys);
        assertEquals(lower, String.valueOf(this.calculator.lower()), keys);
    }

    /// Checks a whole calculation from a cleared state.
    protected void calculates(final String keys, final String expected) {
        press("AC");
        shows(keys, expected);
    }
}
