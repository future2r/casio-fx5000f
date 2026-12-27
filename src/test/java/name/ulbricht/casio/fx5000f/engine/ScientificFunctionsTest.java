package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/// The examples of section 3-4 of the owner's manual, scientific functions (printed pages 36 to 40).
class ScientificFunctionsTest extends CalculatorTestSupport {

    @Test
    void angleUnits() {
        shows("MODE 4 EXE", "0.");
        assertTrue(calculator().indicators().contains(Indicator.DEGREES));
        shows("MODE 5 EXE", "0.");
        assertTrue(calculator().indicators().contains(Indicator.RADIANS));
        shows("MODE 6 EXE", "0.");
        assertTrue(calculator().indicators().contains(Indicator.GRADS));
        assertEquals(AngleUnit.GRADS, calculator().memory().angleUnit());
    }

    @Test
    void unitOfASpecificValue() {
        // 3-4-1 to 3-4-7
        press("MODE 4 EXE");
        calculates("4.25 SHIFT MODE 5 EXE", "243.5070629");
        press("MODE 5 EXE");
        calculates("1.23 SHIFT MODE 6 EXE", "0.019320794");
        press("MODE 6 EXE");
        calculates("7.89 SHIFT MODE 4 EXE", "8.766666667");
        press("MODE 4 EXE");
        calculates("47.3 + 82.5 SHIFT MODE 5 EXE", "4774.20181");
        calculates("12.4 + 8.3 SHIFT MODE 5 - 1.8 SHIFT MODE 6 EXE", "486.33497");
        press("MODE 5 EXE");
        calculates("24 °'\" 6 °'\" 31 °'\" SHIFT MODE 4 + 85.34 EXE", "85.76077464");
        press("MODE 6 EXE");
        calculates("36.9 SHIFT MODE 4 + 41.2 SHIFT MODE 5 EXE", "2663.873462");
    }

    @Test
    void trigonometricFunctions() {
        // 3-4-8 to 3-4-12
        press("MODE 4 EXE");
        calculates("sin 63 °'\" 52 °'\" 41 °'\" EXE", "0.897859012");
        press("MODE 5 EXE");
        calculates("cos ( SHIFT EXP ÷ 3 ) EXE", "0.5");
        press("MODE 6 EXE");
        calculates("tan (-) 35 EXE", "-0.612800788");
        press("MODE 4 EXE");
        calculates("2 × sin 45 × cos 65 EXE", "0.597672477");
        calculates("2 sin 45 cos 65 EXE", "0.597672477");
        calculates("SHIFT sin 0.5 EXE", "30.");
        calculates("SHIFT sin .5 EXE", "30.");
    }

    @Test
    void inverseTrigonometricFunctions() {
        // 3-4-13 to 3-4-16
        press("MODE 5 EXE");
        calculates("SHIFT cos ( √ 2 ÷ 2 ) EXE", "0.785398163");
        shows("÷ SHIFT EXP EXE", "0.249999999");
        press("MODE 4 EXE");
        calculates("SHIFT tan 0.741 EXE", "36.53844577");
        shows("SHIFT °'\"", "36°32°18.4");
        calculates("2.5 × ( SHIFT sin 0.8 - SHIFT cos 0.9 ) EXE SHIFT °'\"", "68°13°13.53");
        calculates("sin 18 × cos 0.25 SHIFT MODE 5 EXE", "0.299410404");
        press("MODE 5 EXE");
        calculates("sin 18 SHIFT MODE 4 × cos 0.25 EXE", "0.299410404");
    }

    @Test
    void exactAngles() {
        press("MODE 4 EXE");
        calculates("sin 180 EXE", "0.");
        calculates("cos 90 EXE", "0.");
        calculates("sin (-) 270 EXE", "1.");
        calculates("sin 30 EXE", "0.5");
        calculates("SHIFT cos 1 EXE", "0.");
        calculates("SHIFT cos (-) 1 EXE", "180.");
        calculates("SHIFT sin 1 EXE", "90.");
    }

    @Test
    void tangentPoles() {
        press("MODE 4 EXE tan 90 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("AC MODE 6 EXE AC tan 300 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
    }

    @Test
    void largestAngles() {
        press("MODE 6 EXE");
        // limits: 9×10⁹ degrees, which is 10¹⁰ grads
        calculates("sin 9 EXP 9 EXE", "0.");
        calculates("sin 9.999999999 EXP 9 EXE", "-0.015707317");
        press("AC sin 1 EXP 10 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("AC MODE 4 EXE AC sin 9 EXP 9 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
    }

    @Test
    void logarithmsAndPowers() {
        // 3-4-17 to 3-4-29
        calculates("log 1.23 EXE", "0.089905111");
        calculates("ln 90 EXE", "4.49980967");
        calculates("log 456 ÷ ln 456 EXE", "0.434294481");
        calculates("SHIFT log 1.23 EXE", "16.98243652");
        calculates("SHIFT ln 4.5 EXE", "90.0171313");
        calculates("SHIFT log 4 × SHIFT ln (-) 4 + 1.2 × SHIFT log 2.3 EXE", "422.5878667");
        calculates("3 xⁿ 6 EXE", "729.");
        calculates("2 xⁿ 1 xⁿ 1 EXE", "2048.");
        calculates("1.001 xⁿ 1 xⁿ 2 xⁿ 3 xⁿ 4 EXE", "3.432824566");
        calculates("( (-) 1 ) xⁿ 1 xⁿ 2 xⁿ 3 xⁿ 4 xⁿ 5 xⁿ 6 xⁿ 7 xⁿ 8 xⁿ 9 xⁿ 1 xⁿ 1 EXE", "-1.");
        calculates("5.6 SHIFT xⁿ 2.3 EXE", "52.58143837");
        calculates("7 ˣ√ 123 EXE", "1.988647795");
        calculates("( 78 - 23 ) SHIFT xⁿ (-) 12 EXE", "1.305111829^-21");
        calculates("2 + 3 × 3 ˣ√ 64 - 4 EXE", "10.");
        calculates("2 × 3.4 SHIFT xⁿ ( 5 + 6.7 ) EXE", "3306232.001");
    }

    @Test
    void hyperbolicFunctions() {
        // 3-4-30 to 3-4-38
        calculates("hyp sin 3.6 EXE", "18.28545536");
        calculates("hyp cos 1.23 EXE", "1.856761057");
        calculates("hyp tan 2.5 EXE", "0.986614298");
        calculates("hyp cos 1.5 - hyp sin 1.5 EXE", "0.22313016");
        shows("ln SHIFT EXE EXE", "-1.5");
        calculates("hyp SHIFT sin 30 EXE", "4.094622224");
        calculates("hyp SHIFT cos ( 20 ÷ 15 ) EXE", "0.795365461");
        calculates("hyp SHIFT tan 0.88 ÷ 4 EXE", "0.343941914");
        calculates("hyp SHIFT sin 2 × hyp SHIFT cos 1.5 EXE", "1.389388923");
        calculates("hyp SHIFT sin ( 2 ÷ 3 ) + hyp SHIFT tan ( 4 ÷ 5 ) EXE", "1.723757406");
    }

    @Test
    void shiftBeforeHyp() {
        // Appendix A, printed page 219
        input("SHIFT hyp sin SHIFT hyp cos SHIFT hyp tan", "sinh⁻¹ cosh⁻¹ tanh⁻¹ ".replace("⁻¹", ""));
        input("AC SHIFT hyp hyp sin hyp sin sin", "sin sinh sin ");
        input("AC SHIFT hyp 1 sin", "1sin ");
    }

    @Test
    void prefixKeysAreValidForTheNextKeyOnly() {
        input("xⁿ ALPHA [A] 2", "A2");
        input("AC hyp ALPHA [A] sin", "Asin ");
        input("AC MODE 2 EXE xⁿ AC 2", "2");
        press("hyp");
        assertTrue(calculator().indicators().contains(Indicator.HYP));
        press("5");
        assertFalse(calculator().indicators().contains(Indicator.HYP));
    }

    @Test
    void minutesWithoutALeadingZero() {
        calculates("1 °'\" .5 °'\" EXE", "1.008333333");
    }

    @Test
    void sexagesimalDisplay() {
        // at most 8 digits, the higher ones have priority (Appendix C)
        calculates("123.5 EXE SHIFT °'\"", "123°30°0");
        calculates("1234.51 EXE SHIFT °'\"", "1234°30°36");
        calculates("123456.51 EXE SHIFT °'\"", "123456°30°");
        calculates("2777777.777 EXE SHIFT °'\"", "2777777°");
        press("AC 2777777.778 EXE SHIFT °'\"");
        assertEquals(ErrorType.MATH, calculator().error());
        calculates("(-) 1 EXP (-) 9 EXE SHIFT °'\"", "0°0°0");
        calculates("(-) 0.5 EXE SHIFT °'\"", "-0°30°0");
        calculates("1 - 1 EXP (-) 9 EXE SHIFT °'\"", "1°0°0");
    }

    @Test
    void otherFunctions() {
        // 3-4-39 to 3-4-48
        calculates("√ 2 + √ 5 EXE", "3.65028154");
        calculates("2 x² + 3 x² + 4 x² + 5 x² EXE", "54.");
        calculates("( 3 x⁻¹ - 4 x⁻¹ ) x⁻¹ EXE", "12.");
        calculates("8 SHIFT x⁻¹ EXE", "40320.");
        calculates("SHIFT ˣ√ ( 36 × 42 × 49 ) EXE", "42.");
        calculates("√ ( 13 x² - 5 x² ) + √ ( 3 x² + 4 x² ) EXE", "17.");
        press("MODE 4 EXE");
        calculates("√ ( 1 - ( sin 40 ) x² ) EXE", "0.766044443");
        shows("SHIFT cos SHIFT EXE EXE", "40.");
        calculates("2 SHIFT x⁻¹ x⁻¹ + 4 SHIFT x⁻¹ x⁻¹ + 6 SHIFT x⁻¹ x⁻¹ + 8 SHIFT x⁻¹ x⁻¹ EXE", "0.543080357");
        calculates("SHIFT x² log ( 3 ÷ 4 ) EXE", "0.124938736");
    }

    @Test
    void randomNumbers() {
        // 3-4-44: three decimal places from 0.000 to 0.999
        for (var i = 0; i < 20; i++) {
            press("AC SHIFT . EXE");
            final var shown = calculator().lower().mantissa();
            assertTrue(shown.matches("0\\.\\d{0,3}|0\\."), shown);
        }
    }
}
