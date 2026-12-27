package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/// The examples of section 3-5 of the owner's manual, number systems (printed pages 41 to 46).
class BaseNTest extends CalculatorTestSupport {

    @BeforeEach
    void baseNMode() {
        press("MODE -");
    }

    /// Presses keys and checks the displayed value and the number system indicator.
    private void shows(final String keys, final String expected, final Indicator system) {
        shows(keys, expected);
        assertTrue(calculator().indicators().contains(system), keys);
    }

    @Test
    void convertingToTheStandardSystem() {
        // 3-5-1 to 3-5-4
        shows("Dec EXE", "0.", Indicator.DECIMAL);
        shows("SHIFT Hex 2 A EXE", "42.", Indicator.DECIMAL);
        shows("SHIFT Oct 274 EXE", "188.", Indicator.DECIMAL);
        shows("Hex EXE", "bC.", Indicator.HEXADECIMAL);
        shows("SHIFT Dec 123 EXE", "7b.", Indicator.HEXADECIMAL);
        shows("SHIFT Bin 1010 EXE", "A.", Indicator.HEXADECIMAL);
        shows("Oct EXE SHIFT Hex 15 EXE", "25.", Indicator.OCTAL);
        shows("SHIFT Bin 1100 EXE", "14.", Indicator.OCTAL);
        shows("Bin EXE SHIFT Dec 36 EXE", "100100.", Indicator.BINARY);
        shows("SHIFT Hex 2 C EXE", "101100.", Indicator.BINARY);
    }

    @Test
    void convertingFromTheStandardSystem() {
        // 3-5-5
        shows("Dec EXE 22 EXE", "22.", Indicator.DECIMAL);
        shows("Bin EXE", "10110.", Indicator.BINARY);
        shows("Oct EXE", "26.", Indicator.OCTAL);
        shows("Hex EXE", "16.", Indicator.HEXADECIMAL);
    }

    @Test
    void negativeValues() {
        // 3-5-6 to 3-5-8
        shows("Bin EXE Neg 110010 EXE", "1111001110.", Indicator.BINARY);
        shows("Oct EXE Neg 72 EXE", "7777777706.", Indicator.OCTAL);
        shows("Hex EXE Neg 3 A EXE", "FFFFFFC6.", Indicator.HEXADECIMAL);
        shows("Dec EXE", "-58.", Indicator.DECIMAL);
    }

    @Test
    void arithmetic() {
        // 3-5-9 to 3-5-14
        shows("Bin EXE 10111 + 11010 EXE", "110001.");
        shows("Hex EXE B 4 7 - D F EXE", "A68.");
        shows("SHIFT Oct 123 × A B C EXE", "37AF4.");
        shows("Dec EXE", "228084.");
        shows("SHIFT Hex 1 F 2 D - 100 EXE", "7881.");
        shows("Hex EXE", "1EC9.");
        shows("Dec EXE SHIFT Oct 7654 ÷ 12 EXE", "334.");
        shows("Oct EXE", "516.");
        shows("SHIFT Dec 1234 + SHIFT Hex 1 E F ÷ 24 EXE", "2352.");
        shows("Dec EXE", "1258.");
    }

    @Test
    void logicalOperations() {
        // 3-5-15 to 3-5-22
        shows("Hex EXE 19 and 1 A EXE", "18.");
        shows("Bin EXE 1110 and SHIFT Oct 36 EXE", "1110.");
        shows("Oct EXE 23 or 61 EXE", "63.");
        shows("Hex EXE 120 or SHIFT Bin 1101 EXE", "12d.");
        shows("Bin EXE 1010 and ( SHIFT Hex A or SHIFT Hex 7 ) EXE", "1010.");
        shows("Hex EXE 5 SHIFT Not 3 EXE", "6.");
        shows("Oct EXE Not 1234 EXE", "7777776543.");
        shows("Hex EXE Not 2 F F F E D EXE", "FFd00012.");
    }

    @Test
    void continuingWithTheResult() {
        shows("Hex EXE F F EXE", "FF.");
        input("+", "FF.+");
        shows("1 EXE", "100.");
        shows("AC 19 EXE and 1 A EXE", "18.");
        shows("or 1 EXE", "19.");
        shows("SHIFT ENG 1 EXE", "18.");
        // Neg and Not start a new calculation
        shows("Neg 1 EXE", "FFFFFFFF.");
        shows("Not 0 EXE", "FFFFFFFF.");
    }

    @Test
    void omittedMultiplication() {
        press("Dec EXE");
        shows("2 ( 3 + 4 ) EXE", "14.");
        shows("( 1 + 2 ) ( 3 + 4 ) EXE", "21.");
        shows("2 SHIFT EXE EXE", "42.");
        shows("5 → SHIFT Prog 1 EXE", "5.");
        shows("2 SHIFT Prog 1 EXE", "10.");
        shows("2 SHIFT Hex A EXE", "20.");
        shows("2 Neg 3 EXE", "-6.");
        // before × and ÷; in front of a memory or a parenthesis also before Not, otherwise after it
        shows("60 ÷ 2 ( 3 ) EXE", "10.");
        shows("60 ÷ 2 Neg 3 EXE", "-10.");
        shows("Not 2 ( 3 ) EXE", "-7.");
        shows("Not 2 Neg 3 EXE", "9.");
        press("2147483647 ( 2 ) EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("AC ( 1 ) 2 EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
    }

    @Test
    void variables() {
        press("Hex EXE");
        displays("ALPHA [X] SHIFT (-) ALPHA [A] or 2 ALPHA [B] EXE", "X=A or 2B", "A?", "0.");
        displays("1 0 EXE", "X=A or 2B", "B?", "0.");
        displays("SHIFT Dec 10 EXE", "X=A or 2B", "X=", "14.");
        displays("AC ALPHA [X] → ALPHA [Y] EXE EXE", "X→Y", "Y=", "14.");
        assertEquals(new BigDecimal(20), calculator().memory().variables().get("Y"));
        // a value cannot be a calculation that stores its result
        press("AC ALPHA [X] EXE 1 → ALPHA [Y] EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
    }

    @Test
    void variablesWithDecimalPlacesOrTooManyDigits() {
        press("MODE + 2.9 → ALPHA [A] EXE 600 → ALPHA [B] EXE MODE - Dec EXE");
        displays("ALPHA [A] × 10 EXE", "A×10", "A?", "2.");
        shows("EXE", "20.");
        // 600 does not fit into 10 binary digits, but can be used
        press("Bin EXE");
        displays("ALPHA [B] ÷ 1010 EXE", "B/1010", "B?", "null");
        shows("EXE", "111100.");
    }

    @Test
    void stacks() {
        press("Dec EXE");
        // the numeric stack holds 8 values
        shows("1 or 1 and 1 + 1 × ( 1 or 1 and 1 + 1 ) EXE", "1.");
        press("AC 1 or 1 and 1 + 1 × ( 1 or 1 and 1 + 1 × 1 ) EXE");
        assertEquals(ErrorType.STACK, calculator().error());
        shows("AC " + "( ".repeat(20) + "1 EXE", "1.");
        press("AC " + "( ".repeat(21) + "1 EXE");
        assertEquals(ErrorType.STACK, calculator().error());
        press("◀");
        assertEquals(20, calculator().cursor());
        // operations that are carried out leave the stacks
        shows("AC 1 " + "+ ( 1 ) ".repeat(15) + "EXE", "16.");
        shows("AC 1 " + "Neg 1 ".repeat(25) + "EXE", "-1.");
    }

    @Test
    void errorPositions() {
        // the step after the failing operation, as in the COMP mode (printed page 34)
        press("Dec EXE");
        errorAt("1 ÷ 0 + 1", 3);
        errorAt("1 ÷ ( 1 - 1 ) + 1", 7);
        errorAt("2147483647 + 1 and 1", 12);
        errorAt("2147483647 ( 2 ) + 1", 13);
    }

    private void errorAt(final String keys, final int position) {
        press("AC " + keys + " EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("◀");
        assertEquals(position, calculator().cursor());
    }

    @Test
    void formulaAfterAValueThatCannotBeShown() {
        press("MODE 2 EXE Hex : 1 5 MODE 1 MODE + 1 ÷ 3 EXE");
        displays("Prog 0 EXE", "Hex:15", "", "0.");
        displays("EXE", "Hex:15", "", "15.");
    }

    @Test
    void limits() {
        press("Bin EXE 111111111 + 1 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("AC Dec EXE 2147483647 + 1 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("AC 1 ÷ 0 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("AC 3000000000 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
    }

    @Test
    void digitsOfTheNumberSystem() {
        press("Bin EXE 102 EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        // the decimal point is ignored; the function keys enter hexadecimal digits
        shows("AC Dec EXE 7 . 5 EXE", "75.");
        press("AC 7 sin EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        shows("AC Hex EXE 7 sin EXE", "7d.");
    }

    @Test
    void errorsChangeNoMemory() {
        press("Bin EXE 101 EXE SHIFT Dec 600 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        shows("AC SHIFT EXE EXE", "101.");
        press("SHIFT Dec 600 → SHIFT Prog 1 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        assertEquals(0, constant(1).signum());
    }

    @Test
    void intermediateResultsFit32Bits() {
        press("Hex EXE Neg 80000000 - 1 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("AC 80000000 ÷ F F F F F F F F - 1 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        shows("AC Neg 7 F F F F F F F EXE", "80000001.");
    }

    @Test
    void commandsOfFormulasWrittenForAnotherMode() {
        press("MODE + MODE 2 EXE MODE 5 MODE 2 MODE - MODE 1 Prog 0 EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        assertEquals(AngleUnit.DEGREES, calculator().memory().angleUnit());
        press("AC Dec EXE MODE 2 ▶ EXE Hex MODE 2 MODE + MODE 1 Prog 1 EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        assertEquals(Radix.DECIMAL, calculator().memory().radix());
    }

    @Test
    void numberSystemIsKept() {
        press("Hex EXE MODE + MODE -");
        assertEquals(Radix.HEXADECIMAL, calculator().memory().radix());
        assertEquals(CalculationMode.BASE_N, calculator().memory().mode());
        assertFalse(calculator().indicators().contains(Indicator.DEGREES));
    }
}
