package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/// Operating the built-in formulas, chapter 4 of the owner's manual (printed pages 64 to 68), and
/// the scientific constants of section 3-7 (printed pages 59 to 61).
class FormulaOperationTest extends CalculatorTestSupport {

    @Test
    void recallingByNumber() {
        // 4.1
        displays("5 FMLA", "S=√(s(s-a)(s-b", "a?", "0.");
    }

    @Test
    void searchingSequentially() {
        // 4.2
        displays("1 FMLA", "ax²+bx+c=0", "a?", "0.");
        displays("FMLA", "a₁x+b₁y=c₁ a₂x", "a₁?", "0.");
        displays("FMLA", "a₁x+b₁y+c₁z=d₁", "a₁?", "0.");
        displays("SHIFT FMLA", "a₁x+b₁y=c₁ a₂x", "a₁?", "0.");
        displays("AC 128 FMLA FMLA", "ax²+bx+c=0", "a?", "0.");
    }

    @Test
    void inputtingValuesAndObtainingResults() {
        // 4.3, 4.4
        displays("1 FMLA", "ax²+bx+c=0", "a?", "0.");
        displays("2", "2", "a?", "0.");
        displays("EXE", "ax²+bx+c=0", "b?", "0.");
        displays("5 EXE", "ax²+bx+c=0", "c?", "0.");
        displays("3 EXE", "ax²+bx+c=0", "d=", "0.");
        assertTrue(calculator().indicators().contains(Indicator.DISP));
        displays("EXE", "ax²+bx+c=0", "x=", "-1.");
        assertTrue(calculator().indicators().contains(Indicator.DISP));
        displays("EXE", "ax²+bx+c=0", "x=", "-1.5");
        assertFalse(calculator().indicators().contains(Indicator.DISP));
        // executing the same formula again keeps the values
        displays("EXE", "ax²+bx+c=0", "a?", "2.");
        displays("EXE EXE", "ax²+bx+c=0", "c?", "3.");
    }

    @Test
    void lookingAtTheFormula() {
        // 4.5
        press("1 FMLA 2 EXE 5 EXE");
        displays("3", "3", "c?", "0.");
        displays("SHIFT ◀", "ax²+bx+c=0", "c?", "0.");
        displays("SHIFT ◀", "3", "c?", "0.");
        displays("EXE EXE", "ax²+bx+c=0", "x=", "-1.");
    }

    @Test
    void shiftingTheFormula() {
        // 4.6
        displays("AC 41 FMLA", "a=(v₂-v₁)/(t₂-", "v₂?", "0.");
        displays("▶ ▶", "(v₂-v₁)/(t₂-t₁", "v₂?", "0.");
        displays("▶ ▶", "₂-v₁)/(t₂-t₁)", "v₂?", "0.");
        displays("▶", "₂-v₁)/(t₂-t₁)", "v₂?", "0.");
        displays("◀ ◀ ◀ ◀", "a=(v₂-v₁)/(t₂-", "v₂?", "0.");
    }

    @Test
    void shiftingTheFormulaOfAnIntermediateResult() {
        press("2 FMLA 1 EXE 1 EXE 5 EXE 1 EXE (-) 1 EXE 1 EXE");
        assertTrue(calculator().indicators().contains(Indicator.DISP));
        displays("▶ ▶", "x+b₁y=c₁ a₂x+b", "d=", "0.");
        displays("◀", "₁x+b₁y=c₁ a₂x+", "d=", "0.");
    }

    @Test
    void enteredValuesCannotBeStored() {
        press("1 FMLA 5 → SHIFT Prog 1 EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        displays("◀", "5→K1", "a?", "0.");
        assertEquals(1, calculator().cursor());
    }

    @Test
    void cancellingAFormula() {
        press("1 FMLA 2 EXE MODE 1");
        assertEquals("", calculator().upper());
        assertEquals("", calculator().label());
        // AC, then FMLA starts the same formula again, without the values (printed page 68)
        displays("1 FMLA 2 EXE AC FMLA", "ax²+bx+c=0", "a?", "0.");
    }

    @Test
    void recallingKeepsTheVariablesOfOtherFormulas() {
        press("7 → ALPHA [Q] EXE 1 FMLA 2 EXE AC FMLA AC");
        displays("ALPHA [Q] EXE", "Q", "Q?", "7.");
    }

    @Test
    void recallingInsteadOfEnteringAValue() {
        press("40 FMLA");
        final var previous = calculator().upper();
        displays("AC 5 FMLA 41 FMLA", "a=(v₂-v₁)/(t₂-", "v₂?", "0.");
        input("1 SHIFT FMLA", previous);
        press("AC 1 FMLA 200 FMLA");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        displays("◀", "200", "a?", "0.");
    }

    @Test
    void cancellingAPausedFormula() {
        press("1 FMLA 2 EXE 5 EXE 3 EXE");
        assertTrue(calculator().indicators().contains(Indicator.DISP));
        displays("MODE 1", "", "", "0.");
        assertFalse(calculator().indicators().contains(Indicator.DISP));
    }

    @Test
    void cancellingAFormulaWithAnError() {
        press("41 FMLA 3 EXE 1 EXE 2 EXE 2 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        // the cursor keys do not help here
        press("◀");
        assertEquals(ErrorType.MATH, calculator().error());
        displays("MODE 1", "", "", "0.");
    }

    @Test
    void correctingAValueWhileTheFormulaIsShown() {
        press("1 FMLA 3 ÷ 0 SHIFT ◀ EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        displays("◀", "3/0", "a?", "0.");
        assertEquals(3, calculator().cursor());
        displays("SHIFT ◀", "ax²+bx+c=0", "a?", "0.");
        displays("DEL", "3/", "a?", "0.");
    }

    @Test
    void unknownFormulaNumber() {
        press("5 EXE 200 FMLA");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        assertNull(calculator().lower());
        input("▶", "200");
        // also after a built-in formula
        press("AC 41 FMLA 3 EXE 1 EXE 2 EXE 1 EXE 200 FMLA");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        input("▶", "200");
    }

    @Test
    void correctingAnEnteredValue() {
        press("1 FMLA 2 ÷ 0 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        displays("◀ DEL 4", "2/4", "a?", "0.");
        displays("EXE", "ax²+bx+c=0", "b?", "0.");
        displays("EXE EXE EXE EXE EXE", "ax²+bx+c=0", "a?", "0.5");
    }

    @Test
    void scientificConstants() {
        // 3-7, printed pages 59 to 61
        calculates("2 EXP (-) 3 × ALPHA ln 1 x² EXE", "1.797510357^14");
        calculates("ALPHA ln 2 × ALPHA ln 1 ÷ 5 EXP (-) 7 EXE", "3.97295518^-19");
        calculates("ALPHA ln 3 × 60 × 80 ÷ 0.7 x² EXE", "6.535836735^-07");
        calculates("ALPHA ln 4 × 200 ÷ 0.03 EXE", "1.068126133^-15");
        shows("÷ ALPHA ln 5 EXE", "1.172536524^15");
        calculates("( 1.00783 - 1.00783 ÷ 1800 ) × ALPHA ln 6 EXE", "1.672637968^-27");
        calculates("18 ÷ ALPHA ln 7 EXE", "2.98901785^-23");
        calculates("3 ÷ 2 × ALPHA ln 8 × 273 EXE", "5.65381089^-21");
        calculates("ALPHA ln 7 × 1 EXP (-) 7 ÷ 760 × 1 EXP (-) 6 ÷ ALPHA ln 9 EXE", "3535202784.");
        calculates("ALPHA ln + × 1.5 x² ÷ 2 EXE", "11.03248125");
        calculates("2.5 × 1.013 EXP 5 × 2.8 EXP (-) 3 ÷ ALPHA ln - ÷ ( 273 + 37 ) × ALPHA ln 7 EXE",
                "1.656755234^23");
        calculates("5 × ALPHA ln × × 700 EXP (-) 4 ÷ 2 EXP (-) 3 EXE", "1.549482868^-09");
        calculates("ALPHA ln ÷ × 3 × 2 ÷ SHIFT EXP ÷ 0.4 EXE", "6.^-06");
        input("AC ALPHA ln 5", "me");
    }
}
