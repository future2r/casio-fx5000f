package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/// Random key sequences: whatever is pressed, the calculator shows a result or an error message, keeps
/// a display that can be drawn and a memory that can be stored.
class RobustnessTest {

    private static final int SEQUENCES = 2_000;
    private static final int LENGTH = 60;
    private static final Key[] KEYS = Key.values();

    /// Switching off at any time loses no memory, and stored formulas of every mode can be executed.
    @Test
    void storedFormulasAndPower() {
        final var random = new Random(5001);
        for (var i = 0; i < SEQUENCES; i++) {
            final var calculator = new Calculator(new Random(1));
            Keys.press(calculator, "MODE 2 EXE ALPHA [A] ÷ 3 : ALPHA Prog ALPHA [B] ALPHA Prog "
                    + "MODE 2 ▶ MODE - EXE Hex : ALPHA [A] + 1 MODE 2 ▶ MODE × EXE ALPHA [A] DT MODE 1");
            final var pressed = new ArrayList<String>();
            assertDoesNotThrow(() -> {
                for (var j = 0; j < LENGTH; j++) {
                    pressAnything(calculator, random, pressed);
                    checkDisplay(calculator);
                }
            }, pressed::toString);
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"AC", "MODE -", "MODE ×", "MODE ÷", "MODE 2 EXE", "MODE × MODE 2 EXE", "MODE 8 1 EXE"})
    void randomKeys(final String start) {
        final var random = new Random(5000);
        for (var i = 0; i < SEQUENCES; i++) {
            final var calculator = new Calculator(new Random(1));
            Keys.press(calculator, start);
            final var pressed = new ArrayList<Key>();
            assertDoesNotThrow(() -> {
                for (var j = 0; j < LENGTH; j++) {
                    final var key = KEYS[random.nextInt(KEYS.length)];
                    pressed.add(key);
                    calculator.press(key);
                    checkDisplay(calculator);
                }
                calculator.memory().formulas().forEach(formula -> StepCodec.encode(formula.steps()));
            }, () -> start + " " + pressed);
        }
    }

    /// Presses a random key, or now and then executes a formula or switches the power off and on.
    ///
    /// @param pressed receives a description of what is pressed
    private static void pressAnything(final Calculator calculator, final Random random, final List<String> pressed) {
        final var action = random.nextInt(20);
        if (action == 0) {
            pressed.add("power");
            final var memory = calculator.memory();
            calculator.switchPower(false);
            calculator.switchPower(true);
            assertEquals(memory, calculator.memory());
        } else if (action < 3) {
            final var formula = "Prog " + random.nextInt(3) + " EXE";
            pressed.add(formula);
            Keys.press(calculator, formula);
        } else {
            final var key = KEYS[random.nextInt(KEYS.length)];
            pressed.add(key.name());
            calculator.press(key);
        }
    }

    private static void checkDisplay(final Calculator calculator) {
        assertTrue(calculator.cursor() <= calculator.upper().length(), "cursor");
        assertTrue(calculator.label().length() <= 3, "label");
        calculator.indicators();
        final var lower = calculator.lower();
        if (lower != null) {
            assertTrue(lower.mantissa().chars().filter(Character::isLetterOrDigit).count() <= 10, lower.toString());
            assertTrue(lower.exponent().replace("-", "").length() <= 2, lower.toString());
        }
    }
}
