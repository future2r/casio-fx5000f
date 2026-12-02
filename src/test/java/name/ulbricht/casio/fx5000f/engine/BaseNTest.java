package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
    }

    @Test
    void limits() {
        press("Bin EXE 111111111 + 1 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("AC Dec EXE 2147483647 + 1 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("AC 1 ÷ 0 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("AC Bin EXE 102 EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        // the decimal point is ignored; the function keys enter hexadecimal digits
        shows("AC Dec EXE 7 . 5 EXE", "75.");
        press("AC 7 sin EXE");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        shows("AC Hex EXE 7 sin EXE", "7d.");
    }

    @Test
    void numberSystemIsKept() {
        press("Hex EXE MODE + MODE -");
        assertEquals(Radix.HEXADECIMAL, calculator().memory().radix());
        assertEquals(CalculationMode.BASE_N, calculator().memory().mode());
        assertTrue(!calculator().indicators().contains(Indicator.DEGREES));
    }
}
