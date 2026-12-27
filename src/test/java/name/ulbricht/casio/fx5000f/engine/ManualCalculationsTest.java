package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

/// The examples of chapter 3 of the owner's manual, sections 3-1 to 3-3 (printed pages 22 to 35).
class ManualCalculationsTest extends CalculatorTestSupport {

    @Test
    void decimalPlaces() {
        // 3-1-1
        shows("100 ÷ 6 EXE", "16.66666667");
        shows("MODE 7 4 EXE", "16.6667");
        assertTrue(calculator().indicators().contains(Indicator.FIX));
        shows("MODE 9 EXE", "16.66666667");
    }

    @Test
    void decimalPlacesKeepTheStoredValue() {
        // 3-1-2
        shows("200 ÷ 7 × 14 EXE", "400.");
        shows("MODE 7 3 EXE", "400.000");
        shows("200 ÷ 7 EXE", "28.571");
        input("×", "28.57142857×");
        shows("14 EXE", "400.000");
        shows("MODE 9 EXE", "400.");
    }

    @Test
    void roundingTheIntermediateResult() {
        // 3-1-3
        shows("200 ÷ 7 × 14 EXE", "400.");
        shows("MODE 7 3 EXE", "400.000");
        shows("200 ÷ 7 EXE", "28.571");
        shows("SHIFT 0 EXE", "28.571");
        input("×", "28.571×");
        shows("14 EXE", "399.994");
        shows("MODE 9 EXE", "399.994");
    }

    @Test
    void significantDigits() {
        // 3-1-4
        shows("100 ÷ 6 EXE", "16.66666667");
        shows("MODE 8 5 EXE", "1.6667^01");
        assertTrue(calculator().indicators().contains(Indicator.SCI));
        shows("MODE 9 EXE", "16.66666667");
    }

    @Test
    void shiftingTheDecimalPlace() {
        // 3-1-5, 3-1-6
        shows("123 × 456 EXE", "56088.");
        shows("ENG", "56.088^03");
        calculates("78 × 0.96 EXE", "74.88");
        shows("SHIFT ENG", "0.07488^03");
    }

    @Test
    void arithmetic() {
        // 3-2-1 to 3-2-9
        calculates("23 + 4.5 - 53 EXE", "-25.5");
        calculates("56 × (-) 12 ÷ (-) 2.5 EXE", "268.8");
        calculates("12369 × 7532 × 74103 EXE", "6.903680613^12");
        calculates("4.5 EXP 75 × (-) 2.3 EXP (-) 79 EXE", "-1.035^-03");
        calculates("1 EXP 5 ÷ 7 EXE", "14285.71429");
        calculates("1 EXP 5 ÷ 7 - 14285 EXE", "0.7142857");
        calculates("3 + 5 × 6 EXE", "33.");
        calculates("7 × 8 - 4 × 5 EXE", "36.");
        calculates("1 + 2 - 3 × 4 ÷ 5 + 6 EXE", "6.6");
    }

    @Test
    void parentheses() {
        // 3-2-10 to 3-2-17
        calculates("100 - ( 2 + 3 ) × 4 EXE", "80.");
        calculates("2 + 3 × ( 4 + 5 EXE", "29.");
        calculates("( 7 - 2 ) ( 8 + 5 EXE", "65.");
        calculates("10 - ( 2 + 7 ( 3 + 6 EXE", "-55.");
        calculates("( 2 × 3 + 4 ) ÷ 5 EXE", "2.");
        calculates("( 5 × 6 + 6 × 8 ) ÷ ( 15 × 4 + 12 × 3 ) EXE", "0.8125");
        calculates("1.2 EXP 19 - ( 2.5 EXP 20 × 3 ÷ 100 ) EXE", "4.5^18");
        calculates("6 ÷ ( 4 × 5 ) EXE", "0.3");
        calculates("6 ÷ 4 ÷ 5 EXE", "0.3");
    }

    @Test
    void continuingWithTheDisplayedResult() {
        // 3-3-1
        shows("3 × 4 EXE", "12.");
        input("÷ 3.14", "12./3.14");
        shows("EXE", "3.821656051");
        // 3-3-2: the continued calculation uses the displayed value
        calculates("1 ÷ 3 × 3 EXE", "1.");
        calculates("1 ÷ 3 EXE", "0.333333333");
        shows("× 3 EXE", "0.999999999");
    }

    @Test
    void answerMemory() {
        // 3-3-3
        shows("123 + 456 EXE", "579.");
        input("789 - SHIFT EXE", "789-Ans");
        shows("EXE", "210.");
        // 3-3-4
        calculates("2 SHIFT EXE EXE", "420.");
        calculates("SHIFT EXE ( 5 + 3 ) EXE", "3360.");
    }

    @Test
    void storingDoesNotChangeTheAnswerMemory() {
        // 3-3-5
        shows("78 + 56 EXE", "134.");
        shows("SHIFT EXE EXE", "134.");
        input("123 → SHIFT Prog 0", "123→K0");
        shows("EXE", "123.");
        shows("SHIFT EXE EXE", "134.");
    }

    @Test
    void constantMemories() {
        // 3-3-6 to 3-3-12
        input("123 → SHIFT Prog 0", "123→K0");
        shows("EXE", "123.");
        input("2 + 2 → SHIFT Prog 5", "2+2→K5");
        shows("EXE", "4.");
        input("SHIFT Prog 0", "K0");
        shows("EXE", "123.");
        input("SHIFT Prog 0 - 30 → SHIFT Prog 1", "K0-30→K1");
        shows("EXE", "93.");
        input("SHIFT Prog 0 - SHIFT Prog 1", "K0-K1");
        shows("EXE", "30.");
        calculates("2 SHIFT Prog 0 EXE", "246.");
        calculates("SHIFT Prog 1 ( SHIFT Prog 0 + SHIFT Prog 5 ) EXE", "11811.");
        input("SHIFT Prog 0 + 23 → SHIFT Prog 0", "K0+23→K0");
        shows("EXE", "146.");
        assertEquals(new BigDecimal("146"), constant(0));
    }

    @Test
    void clearingConstantMemories() {
        // 3-3-13, 3-3-14; AC does not clear them
        press("123 → SHIFT Prog 0 EXE 5 → SHIFT Prog 9 EXE AC");
        assertEquals(new BigDecimal("123"), constant(0));
        shows("0 → SHIFT Prog 0 EXE", "0.");
        assertEquals(0, constant(0).signum());
        input("SHIFT DEL", "Mcl");
        shows("EXE", "0.");
        assertEquals(0, constant(9).signum());
    }

    @Test
    void recallingTheCalculation() {
        // 3-3-15
        shows("4.12 × 3.58 + 6.4 EXE", "21.1496");
        input("◀", "4.12×3.58+6.4");
        assertEquals(13, calculator().cursor());
        press("◀ ◀ ◀ ◀");
        assertEquals(9, calculator().cursor());
        input("- 7.1", "4.12×3.58-7.1");
        shows("EXE", "7.6496");
        input("▶", "4.12×3.58-7.1");
        assertEquals(0, calculator().cursor());
    }

    @Test
    void correctingAnError() {
        // 3-3-16
        press("14 ÷ 0 × 2.3 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        assertEquals("Ma ERROR", calculator().upper());
        input("▶", "14/0×2.3");
        assertEquals(4, calculator().cursor());
        input("◀ SHIFT ▶ 1", "14/10×2.3");
        shows("EXE", "3.22");
    }

    @Test
    void chainedCalculations() {
        // 3-3-17
        shows("123 → SHIFT Prog 0 : 6.9 × SHIFT Prog 0 SHIFT : SHIFT Prog 0 ÷ 3.2 EXE", "123.");
        assertTrue(calculator().indicators().contains(Indicator.DISP));
        shows("EXE", "848.7");
        assertTrue(calculator().indicators().contains(Indicator.DISP));
        shows("EXE", "38.4375");
        assertFalse(calculator().indicators().contains(Indicator.DISP));
        // ⌟ does not stop
        calculates("2 → SHIFT Prog 1 SHIFT → SHIFT Prog 1 × 3 EXE", "6.");
    }
}
