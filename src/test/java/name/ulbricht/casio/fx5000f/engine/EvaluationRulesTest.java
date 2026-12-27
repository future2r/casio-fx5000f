package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/// The rules of Appendix C of the owner's manual: order of operations, stacks, value sizes and input
/// ranges, and the error messages of Appendix B.
class EvaluationRulesTest extends CalculatorTestSupport {

    private void fails(final String keys, final ErrorType type) {
        press("AC " + keys);
        assertEquals(type, calculator().error(), keys);
        assertEquals(type.message(), calculator().upper());
    }

    @Test
    void orderOfOperations() {
        // 2+3×(log sin 2π² rad + 6.8) = 22.07101691, in any angle unit
        calculates("2 + 3 × ( log sin 2 SHIFT EXP x² SHIFT MODE 5 + 6.8 ) EXE", "22.07101691");
        press("MODE 5 EXE");
        calculates("2 + 3 × ( log sin 2 SHIFT EXP x² + 6.8 ) EXE", "22.07101691");
        // functions before their argument take powers and omitted multiplications as argument
        calculates("(-) 2 x² EXE", "-4.");
        calculates("√ 2 SHIFT xⁿ 4 EXE", "4.");
        calculates("2 SHIFT xⁿ 3 SHIFT xⁿ 2 EXE", "64.");
        calculates("2 ( 3 ) x² EXE", "18.");
    }

    @Test
    void maximumValueSizes() {
        calculates("123456789 × 9638 EXE", "1.189876532^12");
        calculates("9999999999 EXE", "9999999999.");
        calculates("9999999999 + 1 EXE", "1.^10");
        calculates("0.01 EXE", "0.01");
        calculates("0.009 EXE", "9.^-03");
        calculates("1 EXP (-) 99 ÷ 10 EXE", "0.");
        fails("1 EXP 99 × 10 EXE", ErrorType.MATH);
    }

    @Test
    void mantissasHaveTenDigits() {
        calculates("12345678901 - 12345678900 EXE", "0.");
        calculates("0.0123456789019 - 0.012345678901 EXE", "0.");
        calculates("123456789012 EXE", "1.23456789^11");
    }

    @Test
    void displayNeverRoundsUpTo10To100() {
        calculates("9.999999999 EXP 99 + 9 EXP 89 EXE", "9.999999999^99");
        shows("ENG", "9.999999999^99");
        shows("SHIFT 0 EXE", "9.999999999^99");
        press("AC 9.999999999 EXP 99 + 9 EXP 89 EXE");
        shows("- 0 EXE", "9.999999999^99");
        press("AC MODE 8 1 EXE");
        calculates("9.6 EXP 99 EXE", "9.^99");
        shows("SHIFT 0 EXE", "9.^99");
    }

    @Test
    void fixedPlacesFitTheDisplay() {
        press("MODE 7 1 EXE");
        calculates("9999999999 + 0.9 EXE", "1.0^10");
        calculates("999999999 + 0.96 EXE", "1000000000.");
        press("AC MODE 7 9 EXE");
        calculates("99.99999999 + 0.000000006 EXE", "100.0000000");
        calculates("9.999999999 + 0.0000000006 EXE", "10.00000000");
        calculates("0.5 EXE", "0.500000000");
        // rounded once only: 12.345678949 has 8 decimal places on the display
        calculates("12.34567894 + 0.0000000049 EXE", "12.34567894");
    }

    @Test
    void stacks() {
        calculates("2 × ( ( 3 + 4 × ( 5 + 4 ) ÷ 3 ) ÷ 5 ) + 8 EXE", "14.");
        // eight values may wait, the ninth does not fit
        calculates("1 + 2 × ( 1 + 2 × ( 1 + 2 × ( 1 + 2 EXE", "31.");
        fails("1 + 2 × ( 1 + 2 × ( 1 + 2 × ( 1 + 2 × ( 1 EXE", ErrorType.STACK);
        fails("( ( ( ( ( ( ( ( ( ( ( ( ( ( ( ( ( ( ( ( ( 1 EXE", ErrorType.STACK);
    }

    @Test
    void syntaxErrors() {
        fails("2 + EXE", ErrorType.SYNTAX);
        fails("2 ) EXE", ErrorType.SYNTAX);
        fails("1 . 2 . 3 EXE", ErrorType.SYNTAX);
        fails("SHIFT EXP 2 EXE", ErrorType.SYNTAX);
        fails("2 → 3 EXE", ErrorType.SYNTAX);
        fails("× 2 EXE", ErrorType.SYNTAX);
        fails("1 EXP 123 EXE", ErrorType.SYNTAX);
    }

    @Test
    void inputRangesOfFunctions() {
        fails("70 SHIFT x⁻¹ EXE", ErrorType.MATH);
        fails("2.5 SHIFT x⁻¹ EXE", ErrorType.MATH);
        fails("0 x⁻¹ EXE", ErrorType.MATH);
        fails("√ (-) 1 EXE", ErrorType.MATH);
        fails("log 0 EXE", ErrorType.MATH);
        fails("SHIFT ln 231 EXE", ErrorType.MATH);
        fails("SHIFT log 100 EXE", ErrorType.MATH);
        fails("SHIFT sin 1.1 EXE", ErrorType.MATH);
        fails("hyp SHIFT tan 1 EXE", ErrorType.MATH);
        fails("hyp SHIFT sin 5 EXP 99 EXE", ErrorType.MATH);
        fails("hyp SHIFT cos 5 EXP 99 EXE", ErrorType.MATH);
        calculates("hyp SHIFT sin 4.9 EXP 99 EXE", "230.2383066");
        calculates("sin 1 EXP (-) 50 EXE", "1.745329252^-52");
        calculates("SHIFT ln (-) 300 EXE", "0.");
    }

    @Test
    void inputRangesOfPowersAndRoots() {
        fails("0 SHIFT xⁿ 0 EXE", ErrorType.MATH);
        fails("( (-) 2 ) SHIFT xⁿ 0.5 EXE", ErrorType.MATH);
        calculates("(-) 2 SHIFT xⁿ 2 EXE", "-4.");
        calculates("( (-) 8 ) SHIFT xⁿ ( 1 ÷ 3 ) EXE", "-2.");
        calculates("3 ˣ√ (-) 8 EXE", "-2.");
        fails("2 ˣ√ (-) 8 EXE", ErrorType.MATH);
        calculates("SHIFT ˣ√ (-) 8 EXE", "-2.");
        calculates("SHIFT ˣ√ 0 EXE", "0.");
        calculates("2 ˣ√ 0 EXE", "0.");
        fails("( (-) 2 ) ˣ√ 0 EXE", ErrorType.MATH);
    }

    @Test
    void tangentPolesInRadians() {
        press("MODE 5 EXE");
        fails("tan ( SHIFT EXP ÷ 2 ) EXE", ErrorType.MATH);
        fails("tan ( (-) 3 SHIFT EXP ÷ 2 ) EXE", ErrorType.MATH);
        fails("tan 90 SHIFT MODE 4 EXE", ErrorType.MATH);
        calculates("tan 1.570796326 EXE", "1258025227.");
        calculates("tan 0 EXE", "0.");
    }

    @Test
    void correctingLeavesANumberOnTheLowerDisplay() {
        displays("14 ÷ 0 EXE ◀ DEL DEL DEL DEL", "", "", "0.");
    }

    @Test
    void errorPosition() {
        press("2 × ( 3 - 3 ) x⁻¹ + 1 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("◀");
        assertEquals("2×(3-3)".length(), calculator().cursor());
    }
}
