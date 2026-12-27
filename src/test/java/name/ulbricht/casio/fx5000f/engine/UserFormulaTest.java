package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

import org.junit.jupiter.api.Test;

/// User formulas, chapter 5 of the owner's manual (printed pages 70 to 77), and the input of
/// letters with `ALPHA`.
class UserFormulaTest extends CalculatorTestSupport {

    /// An assignment with 16 variables, as many as the calculator can keep at a time.
    private static final String SIXTEEN_VARIABLES = "ALPHA [X] SHIFT (-) "
            + "ALPHA [A] + ALPHA [B] + ALPHA [C] + ALPHA [D] + ALPHA [E] + ALPHA [F] + ALPHA [G] + "
            + "ALPHA [H] + ALPHA [I] + ALPHA [J] + ALPHA [K] + ALPHA [L] + ALPHA [M] + ALPHA [N] + ALPHA [O] ";

    @Test
    void lettersGreekLettersAndIndices() {
        input("ALPHA [A] ALPHA : [B] ALPHA ENG (-) ALPHA [V] ALPHA log 2 ALPHA [R] ALPHA √ [L]", "AbθV₂Rʟ");
        input("AC SHIFT ALPHA [X] [Y] ALPHA 2", "XY2");
        assertFalse(calculator().indicators().contains(Indicator.ALPHA));
        input("AC ALPHA FMLA ALPHA x² [X]", " ₓ");
        input("AC ALPHA ln + × 2", "g×2");
    }

    @Test
    void shiftAndModeWhileTheLettersAreLocked() {
        input("SHIFT ALPHA [A] SHIFT (-) [B]", "A=B");
        press("MODE 5");
        input("◀", "A=BRad");
        press("MODE 1");
        assertTrue(calculator().indicators().contains(Indicator.ALPHA));
        assertEquals("", calculator().upper());
    }

    @Test
    void oneVariableForAResult() {
        press("ALPHA [A] SHIFT (-) 5 → ALPHA [B] EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        press("◀");
        assertEquals(3, calculator().cursor());
    }

    @Test
    void calculationModeOfAFormula() {
        // printed page 74: the mode is specified while the memory is selected
        press("MODE 2 MODE ×");
        assertTrue(calculator().indicators().contains(Indicator.SD));
        press("EXE SHIFT AC : 10 DT 20 SHIFT ) 2 DT : SHIFT 1 MODE 1");
        assertFalse(calculator().indicators().contains(Indicator.SD));
        assertEquals(CalculationMode.COMP, calculator().memory().mode());
        // a formula keeps its mode, a free memory has the current one
        press("MODE 2");
        assertTrue(calculator().indicators().contains(Indicator.SD));
        press("▶");
        assertFalse(calculator().indicators().contains(Indicator.SD));
        displays("MODE 1 Prog 0 EXE EXE", "Scl:10DT20;2DT", "", "20.");
        displays("EXE", "Scl:10DT20;2DT", "", "16.66666667");
        assertEquals(3, constant(3).intValueExact());
        // the mode stays selected
        assertEquals(CalculationMode.SD, calculator().memory().mode());
    }

    @Test
    void changingTheModeOfAStoredFormula() {
        press("MODE 2 EXE 12 MODE 2 MODE - MODE 1");
        assertEquals(CalculationMode.BASE_N, calculator().memory().formulas().getFirst().mode());
        // not while writing
        press("MODE 2 EXE MODE +");
        assertTrue(calculator().indicators().contains(Indicator.DECIMAL));
        assertEquals(CalculationMode.BASE_N, calculator().memory().formulas().getFirst().mode());
        // the built-in formulas cannot be recalled in the Base-n mode
        displays("FMLA", "12", "S=", "0");
    }

    @Test
    void dataInAFormula() {
        press("MODE 2 MODE ÷ EXE SHIFT AC : ALPHA [X] SHIFT ( ALPHA [Y] DT 5 SHIFT ( 6 DT 5 SHIFT ( 6 Cl MODE 1");
        press("Prog 0 EXE EXE");
        displays("1 EXE 2 EXE", "Scl:X,YDT5,6DT", "", "5.");
        assertEquals(1, constant(3).intValueExact());
        assertEquals(2, constant(6).intValueExact());
        // DT without a datum, also directly after another DT
        press("MODE 2 ▶ MODE × EXE 1 DT DT MODE 1 Prog 1 EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        assertEquals("2", calculator().lower().mantissa());
        // DT in a formula of the COMP mode
        press("MODE 2 MODE + MODE 1 Prog 1 EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        assertEquals("1", calculator().lower().mantissa());
    }

    @Test
    void errorInAFormula() {
        // Appendix B, printed page 224
        displays("MODE 2 EXE 1 + 2 : 3 ÷ 0 + 1 MODE 1 Prog 0 EXE EXE", "P0    Ma ERROR", "S=", "7");
        assertEquals(ErrorType.MATH, calculator().error());
        // the cursor keys go to the error in the formula
        displays("▶", "1+2:3/0+1", "S=", "7");
        assertEquals(7, calculator().cursor());
        assertTrue(calculator().indicators().contains(Indicator.WRT));
        displays("◀ 4 MODE 1 Prog 0 EXE EXE", "1+2:3/4+1", "", "1.75");
        displays("AC MODE 2 ▶ EXE 1 + + MODE 1 Prog 1 EXE", "P1   Syn ERROR", "S=", "2");
        displays("AC", "", "", "0.");
    }

    @Test
    void errorInAValueOfAFormula() {
        press("MODE 2 EXE ALPHA [A] + 1 MODE 1 Prog 0 EXE");
        displays("1 ÷ 0 EXE", "Ma ERROR", "", "null");
        displays("◀ DEL 4 EXE", "A+1", "", "1.25");
        // an error of the result display is none of the formula
        displays("AC 1 EXP 50 → SHIFT Prog 1 EXE AC MODE 2 ▶ EXE SHIFT Prog 1 MODE 1 Prog 1 EXE SHIFT °'\"",
                "Ma ERROR", "", "null");
    }

    @Test
    void everyLetterCanBeAnIndex() {
        final var names = new HashSet<String>();
        for (var letter = 'A'; letter <= 'Z'; letter++) {
            for (final var modifier : List.of("√", "x²")) {
                press("AC 1 → ALPHA [V] ALPHA " + modifier + " [" + letter + "] EXE");
                assertNull(calculator().error());
                assertEquals(4, calculator().upper().length());
                names.add(calculator().upper());
            }
        }
        assertEquals(52, names.size());
        assertEquals(52, calculator().memory().variables().size());
    }

    @Test
    void aResultIsStoredOnce() {
        for (final var mode : List.of("MODE +", "MODE -")) {
            press(mode + " 5 → SHIFT Prog 1 → ALPHA [A] EXE");
            assertEquals(ErrorType.SYNTAX, calculator().error());
            press("◀");
            assertEquals(4, calculator().cursor());
            assertEquals(0, constant(1).signum());
        }
    }

    @Test
    void builtInFormulaWithinAFormula() {
        // the steps at the cursor are overwritten, in the insert mode they are kept
        press("54 FMLA MODE 2 EXE 1 2 3 4 5 6 7 8 ◀ ◀ ◀ ◀ ◀ ◀");
        displays("FMLA", "12F=mrω²", "S=", "8");
        displays("MODE 2 ▶ EXE 1 2 ◀ SHIFT ▶ FMLA", "1F=mrω²2", "S=", "7");
    }

    @Test
    void sixteenVariables() {
        displays(SIXTEEN_VARIABLES + "EXE " + "1 EXE ".repeat(15), "X=A+B+C+D+E+F+", "X=", "15.");
        press("AC " + SIXTEEN_VARIABLES + "+ ALPHA [P] EXE");
        assertEquals(ErrorType.MEMORY, calculator().error());
        press("◀");
        assertEquals(32, calculator().cursor());
    }

    @Test
    void separatorsAndTheNumberOfVariables() {
        // : keeps the variables, ◢ and ⌟ clear them
        press("AC " + SIXTEEN_VARIABLES + ": ALPHA [P] EXE " + "EXE ".repeat(16));
        assertEquals(ErrorType.MEMORY, calculator().error());
        press("AC " + SIXTEEN_VARIABLES + "SHIFT : ALPHA [P] EXE " + "EXE ".repeat(16));
        assertEquals("P?", calculator().label().strip());
        press("AC " + SIXTEEN_VARIABLES + "SHIFT → ALPHA [P] EXE " + "EXE ".repeat(15));
        assertEquals("P?", calculator().label().strip());
    }

    @Test
    void sixteenVariablesInBaseN() {
        press("MODE - " + SIXTEEN_VARIABLES + "+ ALPHA [P] EXE");
        assertEquals(ErrorType.MEMORY, calculator().error());
    }

    @Test
    void messages() {
        press("5 EXE MODE 2 EXE SHIFT ALPHA Prog [H] [I] FMLA . [B] EXP Prog ALPHA : "
                + "ALPHA Prog ALPHA [S] SHIFT (-) ALPHA Prog ALPHA [A] + 1 SHIFT : "
                + "ALPHA Prog : ALPHA Prog SHIFT → ALPHA [A] MODE 1 7 EXE");
        displays("Prog 0 EXE", "HI [B]", "", "7.");
        assertTrue(calculator().indicators().contains(Indicator.DISP));
        displays("EXE", "\"HI [B]\":\"S=\"A", "A?", "0.");
        displays("2 EXE", "S=", "", "3.");
        // a separator in a message is a character, and ⌟ shows no message
        displays("EXE", "\"HI [B]\":\"S=\"A", "A?", "2.");
        displays("EXE", "\"HI [B]\":\"S=\"A", "", "2.");
    }

    @Test
    void longAndIncompleteMessages() {
        final var letters = "ALPHA Prog " + "ALPHA [A] ".repeat(14) + "ALPHA [B] ALPHA Prog ";
        displays(letters + ": 1 EXE", "AAAAAAAAAAAAAA", "", "0.");
        displays("▶", "AAAAAAAAAAAAAB", "", "0.");
        press("AC ALPHA Prog ALPHA [A] EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        press("AC 1 + ALPHA Prog 2 ALPHA Prog EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        press("◀");
        assertEquals(2, calculator().cursor());
    }

    @Test
    void progIsNotPartOfACalculation() {
        press("1 : Prog EXE EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        input("▶", "1:Prog ");
        press("AC MODE 2 EXE Prog MODE 1 Prog 0 EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        press("AC Prog EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        input("▶", "Prog ");
    }

    @Test
    void longNamesAreCutInTheVariableField() {
        displays("ALPHA [A] ALPHA log 1 ALPHA log 2 SHIFT (-) (-) 5 EXE", "A₁₂=-5", "A₁=", "-5.");
        displays("AC ALPHA [A] ALPHA log 1 ALPHA log 2 EXE", "A₁₂", "A₁?", "-5.");
    }

    @Test
    void countingSteps() {
        // Appendix C, printed page 228
        displays("MODE 2 EXE ALPHA : [N] SHIFT (-)", "n=", "S=", "2");
        displays("sin ALPHA : [I] ÷ sin ALPHA : [R]", "n=sin i/sin r", "S=", "7");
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
        assertEquals("1+2×3", String.join("", calculator().memory().formulas().get(1).steps().stream().map(Step::text)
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
        final var formulas = new ArrayList<>(Memory.CLEARED.formulas());
        formulas.set(2, new UserFormula(CalculationMode.COMP, Collections.nCopies(p2, Token.DIGIT_1)));
        formulas.set(3, new UserFormula(CalculationMode.COMP, Collections.nCopies(p3, Token.DIGIT_2)));
        formulas.set(5, new UserFormula(CalculationMode.COMP, Collections.nCopies(p5, Token.DIGIT_3)));
        final var memory = calculator().memory();
        calculator().restore(new Memory(memory.angleUnit(), memory.format(), memory.mode(), memory.radix(),
                memory.constants(), memory.answer(),
                memory.variables(), formulas));
    }
}
