package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Random;

/// Base of the tests that drive a calculator with key sequences, starting in degrees.
abstract class CalculatorTestSupport {

    /// The calculator under test, with a fixed random seed.
    private final Calculator calculator = new Calculator(new Random(1));

    /// Returns the calculator under test.
    protected Calculator calculator() {
        return this.calculator;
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

    /// Checks a whole calculation from a cleared state.
    protected void calculates(final String keys, final String expected) {
        press("AC");
        shows(keys, expected);
    }
}
