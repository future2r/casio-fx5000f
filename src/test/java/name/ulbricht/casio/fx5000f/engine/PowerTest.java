package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/// The power switch and the automatic power off after about six minutes.
class PowerTest extends CalculatorTestSupport {

    private void isOff() {
        assertFalse(calculator().powered());
        assertEquals("", calculator().upper());
        assertEquals("", calculator().label());
        assertNull(calculator().lower());
        assertEquals(-1, calculator().cursor());
        assertTrue(calculator().indicators().isEmpty());
    }

    @Test
    void switchingOffKeepsTheMemory() {
        press("MODE 5 EXE MODE 7 2 EXE 7 → SHIFT Prog 3 EXE ALPHA [A] SHIFT (-) 4 EXE MODE 2 EXE 1 + 2 MODE 1 12 +");
        final var memory = calculator().memory();
        assertEquals(7, memory.constants().get(3).intValue());
        assertEquals(4, memory.variables().get("A").intValue());
        calculator().switchPower(false);
        isOff();
        assertFalse(calculator().switchedOn());
        assertEquals(memory, calculator().memory());
        // all keys are without effect, AC too
        press("AC 1 2 EXE MODE 1 AC");
        isOff();
        calculator().switchPower(true);
        assertTrue(calculator().powered());
        assertEquals("", calculator().upper());
        assertEquals("0.", String.valueOf(calculator().lower()));
        assertEquals(memory, calculator().memory());
        // A is asked for with its kept value
        shows("SHIFT Prog 3 + ALPHA [A] EXE", "4.00");
        shows("EXE", "11.00");
    }

    @Test
    void switchingOffLosesARunningFormula() {
        press("1 FMLA 2 EXE");
        calculator().switchPower(false);
        calculator().switchPower(true);
        assertEquals("", calculator().upper());
        assertEquals("", calculator().label());
        // the formula starts again without the value already entered
        displaysPrompt("FMLA", "a?", "0.");
    }

    @Test
    void switchingOffStoresAFormulaBeingWritten() {
        press("MODE 2 EXE 3 × 4");
        calculator().switchPower(false);
        calculator().switchPower(true);
        assertEquals(3, calculator().memory().formulas().getFirst().size());
        assertFalse(calculator().indicators().contains(Indicator.WRT));
    }

    @Test
    void automaticPowerOff() {
        press("1 + 2");
        calculator().autoPowerOff();
        isOff();
        assertTrue(calculator().switchedOn());
        press("1 2 EXE");
        isOff();
        press("AC");
        assertTrue(calculator().powered());
        assertEquals("0.", String.valueOf(calculator().lower()));
        shows("3 × 4 EXE", "12.");
    }

    @Test
    void noAutomaticPowerOffWhenSwitchedOff() {
        calculator().switchPower(false);
        calculator().autoPowerOff();
        press("AC");
        isOff();
    }

    private void displaysPrompt(final String keys, final String label, final String lower) {
        press(keys);
        assertEquals(label, calculator().label().strip());
        assertEquals(lower, String.valueOf(calculator().lower()));
    }
}
