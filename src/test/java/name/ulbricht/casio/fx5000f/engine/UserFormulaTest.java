package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

/// User formulas, chapter 5 of the owner's manual (printed pages 70 to 77), and the input of
/// letters with `ALPHA`.
class UserFormulaTest extends CalculatorTestSupport {

    /// Checks the visible upper display, the variable field and the number.
    private void displays(final String keys, final String upper, final String label, final String lower) {
        press(keys);
        final var text = calculator().upper();
        final var start = calculator().cursor() < 0 ? calculator().upperOffset()
                : Math.max(0, calculator().cursor() - 13);
        assertEquals(upper, text.substring(start, Math.min(text.length(), start + 14)).stripTrailing(), keys);
        assertEquals(label, calculator().label().strip(), keys);
        assertEquals(lower, String.valueOf(calculator().lower()), keys);
    }

    @Test
    void lettersGreekLettersAndIndices() {
        input("ALPHA [A] ALPHA : [B] ALPHA ENG (-) ALPHA [V] ALPHA log 2 ALPHA [R] ALPHA √ [L]", "AbθV₂Rʟ");
        input("AC SHIFT ALPHA [X] [Y] ALPHA 2", "XY2");
        assertFalse(calculator().indicators().contains(Indicator.ALPHA));
        input("AC ALPHA FMLA ALPHA x² [X]", " ₓ");
        input("AC ALPHA ln + × 2", "g×2");
    }

    @Test
    void manuallyEnteredFormula() {
        // 5.4
        displays("AC ALPHA [M] SHIFT (-) ( ALPHA [A] + ALPHA [B] ) ÷ 2 EXE", "M=(A+B)/2", "A?", "0.");
        displays("56", "56", "A?", "0.");
        displays("EXE", "M=(A+B)/2", "B?", "0.");
        displays("65", "65", "B?", "0.");
        displays("EXE", "M=(A+B)/2", "M=", "60.5");
        // again, with the values kept
        displays("EXE", "M=(A+B)/2", "A?", "56.");
        displays("EXE EXE", "M=(A+B)/2", "M=", "60.5");
    }

    @Test
    void chainingKeepsTheValues() {
        // 5.1
        press("AC ALPHA [C] SHIFT (-) ALPHA [A] + ALPHA [B] : ALPHA [D] SHIFT (-) ALPHA [A] + ALPHA [B] EXE");
        displays("10 EXE 20 EXE", "C=A+B:D=A+B", "C=", "30.");
        assertTrue(calculator().indicators().contains(Indicator.DISP));
        displays("EXE", "C=A+B:D=A+B", "D=", "30.");
    }

    @Test
    void chainingWithDisplayClearsTheValues() {
        // 5.2
        press("AC ALPHA [C] SHIFT (-) ALPHA [A] + ALPHA [B] SHIFT : ALPHA [D] SHIFT (-) ALPHA [A] + ALPHA [B] EXE");
        displays("10 EXE 20 EXE", "C=A+B◢D=A+B", "C=", "30.");
        displays("EXE", "C=A+B◢D=A+B", "A?", "10.");
        displays("30 EXE 40 EXE", "C=A+B◢D=A+B", "D=", "70.");
    }

    @Test
    void chainingWithoutDisplay() {
        // 5.3
        press("AC ALPHA [C] SHIFT (-) ALPHA [A] + ALPHA [B] SHIFT → ALPHA [D] SHIFT (-) ALPHA [A] + ALPHA [B] EXE");
        displays("10 EXE 20 EXE", "C=A+B⌟D=A+B", "A?", "10.");
        displays("30 EXE 40 EXE", "C=A+B⌟D=A+B", "D=", "70.");
    }

    @Test
    void writingAFormulaWithABuiltInFormula() {
        // 5.5
        displays("54 FMLA MODE 2", "P 0123456789AB", "S=", "675");
        assertTrue(calculator().indicators().contains(Indicator.WRT));
        assertEquals(2, calculator().cursor());
        displays("EXE", "", "S=", "0");
        displays("3 → ALPHA : [M] :", "3→m:", "S=", "4");
        displays("FMLA", "3→m:F=mrω²", "S=", "10");
        displays("+ 10", "3→m:F=mrω²+10", "S=", "13");
        displays("◀ ◀ ◀", "3→m:F=mrω²+10", "S=", "10");
        displays("MODE 2", "P _123456789AB", "S=", "662");
        // execute it: m is assigned by the formula, r and ω are asked for
        displays("MODE 1 Prog 0", "Prog 0", "", "null");
        displays("EXE", "3→m:F=mrω²+10", "m=", "3.");
        assertTrue(calculator().indicators().contains(Indicator.DISP));
        displays("EXE", "3→m:F=mrω²+10", "r?", "0.");
        displays("2 EXE", "3→m:F=mrω²+10", "ω?", "0.");
        displays("5 EXE", "3→m:F=mrω²+10", "F=", "160.");
        // the formula is kept
        assertEquals(13, calculator().memory().formulas().getFirst().size());
    }

    @Test
    void editingAStoredFormula() {
        press("MODE 2 ▶ EXE 1 + 2 MODE 1");
        // the selection stays on P1
        displays("MODE 2 EXE ▶ ▶ ▶ × 3 MODE 1 Prog 1 EXE", "1+2×3", "", "7.");
        assertEquals("1+2×3", String.join("", calculator().memory().formulas().get(1).stream().map(Step::text)
                .toList()));
    }

    @Test
    void deletingAFormula() {
        // 5.7: P2, P3 and P5 hold formulas, 523 steps are free; P3 has 66 steps
        restoreFormulas(50, 66, 36);
        displays("MODE 3", "P 01__4_6789AB", "S=", "523");
        assertTrue(calculator().indicators().contains(Indicator.PCL));
        displays("▶ ▶ ▶", "P 01__4_6789AB", "S=", "523");
        assertEquals(5, calculator().cursor());
        displays("AC", "P 01_34_6789AB", "S=", "589");
        displays("MODE 1", "", "", "0.");
    }

    @Test
    void deletingAllFormulas() {
        // 5.8
        restoreFormulas(50, 66, 36);
        displays("MODE 3", "P 01__4_6789AB", "S=", "523");
        displays("SHIFT DEL", "P 0123456789AB", "S=", "675");
    }

    @Test
    void theMemoryHolds675Steps() {
        restoreFormulas(600, 50, 10);
        displays("MODE 2 EXE", "", "S=", "0");
        press("1 2 3 4 5 6 7 8");
        assertFalse(calculator().blockCursor());
        press("9");
        assertTrue(calculator().blockCursor());
        displays("1 2 3 4 5 6 7", "3456789123456", "S=", "15");
        displays("MODE 2", "P _1__4_6789AB", "S=", "0");
    }

    @Test
    void executingAnEmptyMemoryDoesNothing() {
        displays("Prog 7 EXE", "Prog 7", "", "null");
        press("AC Prog 1 2 EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
    }

    /// Fills P2, P3 and P5 with formulas of the given numbers of steps.
    private void restoreFormulas(final int p2, final int p3, final int p5) {
        final var formulas = new ArrayList<List<Step>>(Memory.CLEARED.formulas());
        formulas.set(2, Collections.nCopies(p2, Token.DIGIT_1));
        formulas.set(3, Collections.nCopies(p3, Token.DIGIT_2));
        formulas.set(5, Collections.nCopies(p5, Token.DIGIT_3));
        final var memory = calculator().memory();
        calculator().restore(new Memory(memory.angleUnit(), memory.format(), memory.mode(), memory.radix(),
                memory.constants(), memory.answer(),
                memory.variables(), formulas));
    }
}
