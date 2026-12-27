package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Random;

import org.junit.jupiter.api.Test;

/// The examples of section 2-2 of the owner's manual, correcting entries (printed pages 18 to 20),
/// and the limits of the input line.
class EditingTest extends CalculatorTestSupport {

    @Test
    void changingACharacter() {
        input("122", "122");
        press("◀");
        assertEquals(2, calculator().cursor());
        input("3", "123");
        assertEquals(3, calculator().cursor());
    }

    @Test
    void changingAFunction() {
        input("cos 60", "cos 60");
        press("◀ ◀ ◀");
        assertEquals(0, calculator().cursor());
        input("sin", "sin 60");
        assertEquals("sin ".length(), calculator().cursor());
    }

    @Test
    void deletingACharacter() {
        input("369 × × 2", "369××2");
        input("◀ ◀ DEL", "369×2");
        assertEquals(4, calculator().cursor());
        input("▶ DEL", "369×");
    }

    @Test
    void insertingAFunction() {
        input("2.36 x²", "2.36²");
        press("◀ ◀ ◀ ◀ ◀");
        assertEquals(0, calculator().cursor());
        press("SHIFT ▶");
        assertTrue(calculator().insertMode());
        input("sin", "sin 2.36²");
        assertTrue(calculator().insertMode());
        press("▶");
        assertFalse(calculator().insertMode());
    }

    /// A free memory gives no result, so the input line stays.
    @Test
    void exeEndsTheInsertMode() {
        press("Prog 0 ◀ SHIFT ▶");
        assertTrue(calculator().insertMode());
        input("EXE", "Prog 0");
        assertFalse(calculator().insertMode());
    }

    @Test
    void inputLineHoldsAtMost79Steps() {
        press("1".repeat(78));
        assertTrue(calculator().blockCursor());
        press("2 3 4");
        assertEquals("1".repeat(78) + "2", calculator().upper());
    }

    @Test
    void memoryCanBeRestored() {
        press("MODE 5 EXE MODE 8 3 EXE 2 → SHIFT Prog 4 EXE 7 EXE");
        final var memory = calculator().memory();
        assertEquals(AngleUnit.RADIANS, memory.angleUnit());
        assertEquals(new DisplayFormat(DisplayFormat.Mode.SCI, 3), memory.format());
        assertEquals(2, memory.constants().get(4).intValue());
        assertEquals(7, memory.answer().intValue());
        final var other = new Calculator(new Random(2));
        other.restore(memory);
        assertEquals(memory, other.memory());
        Keys.press(other, "SHIFT Prog 4 + SHIFT EXE EXE");
        assertEquals("9.00^00", other.lower().toString());
    }

    @Test
    void clearKeepsSettings() {
        press("MODE 7 2 EXE 1 + 2");
        input("AC", "");
        assertEquals("0.", calculator().lower().toString());
        assertEquals(DisplayFormat.Mode.FIX, calculator().memory().format().mode());
    }
}
