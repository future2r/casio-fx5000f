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
    void inputRanges() {
        fails("70 SHIFT x⁻¹ EXE", ErrorType.MATH);
        fails("2.5 SHIFT x⁻¹ EXE", ErrorType.MATH);
        fails("0 x⁻¹ EXE", ErrorType.MATH);
        fails("√ (-) 1 EXE", ErrorType.MATH);
        fails("log 0 EXE", ErrorType.MATH);
        fails("SHIFT ln 231 EXE", ErrorType.MATH);
        fails("SHIFT log 100 EXE", ErrorType.MATH);
        fails("SHIFT sin 1.1 EXE", ErrorType.MATH);
        fails("hyp SHIFT tan 1 EXE", ErrorType.MATH);
        fails("0 SHIFT xⁿ 0 EXE", ErrorType.MATH);
        fails("( (-) 2 ) SHIFT xⁿ 0.5 EXE", ErrorType.MATH);
        calculates("(-) 2 SHIFT xⁿ 2 EXE", "-4.");
        calculates("( (-) 8 ) SHIFT xⁿ ( 1 ÷ 3 ) EXE", "-2.");
        calculates("3 ˣ√ (-) 8 EXE", "-2.");
        fails("2 ˣ√ (-) 8 EXE", ErrorType.MATH);
        calculates("SHIFT ln (-) 300 EXE", "0.");
    }

    @Test
    void errorPosition() {
        press("2 × ( 3 - 3 ) x⁻¹ + 1 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("◀");
        assertEquals("2×(3-3)".length(), calculator().cursor());
    }
}
