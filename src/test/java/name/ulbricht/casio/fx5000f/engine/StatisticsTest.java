package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

/// The examples of section 3-6 of the owner's manual, statistical calculations (printed pages 47 to
/// 58). The sums are kept in the constant memories K1 to K6.
class StatisticsTest extends CalculatorTestSupport {

    /// Checks a result of a regression with logarithmic data. The original's logarithm and exponential
    /// function differ from the exact ones in the last internal digits, and the regression amplifies
    /// this: the manual's values are matched to a relative 10⁻⁷ only.
    private void nearly(final String keys, final String expected) {
        press(keys);
        final var shown = new BigDecimal(calculator().lower().mantissa());
        final var target = new BigDecimal(expected);
        final var tolerance = target.abs().movePointLeft(7);
        assertTrue(shown.subtract(target).abs().compareTo(tolerance) <= 0, keys + ": " + shown);
    }

    private void counts(final int n, final String sum) {
        assertEquals(n, constant(3).intValueExact(), "n");
        assertEquals(0, new BigDecimal(sum).compareTo(constant(2)), "Σx");
    }

    @Test
    void inputtingData() {
        // 3-6-1, 3-6-2
        press("MODE × SHIFT AC EXE 10 DT 20 DT DT 30 DT");
        assertTrue(calculator().indicators().contains(Indicator.SD));
        counts(4, "80");
        press("SHIFT AC EXE 10 DT 20 SHIFT ) 6 DT 30 DT");
        counts(8, "160");
    }

    @Test
    void aVariableAsDatumIsNotAskedFor() {
        press("7 → ALPHA [A] EXE MODE × SHIFT AC EXE ALPHA [A] DT");
        counts(1, "7");
    }

    @Test
    void deletingData() {
        // 3-6-3 to 3-6-8
        press("MODE × SHIFT AC EXE 40 DT 20 DT 30 DT 50 DT Cl");
        counts(3, "90");
        press("SHIFT AC EXE 40 DT 20 DT 30 DT 50 DT 20 Cl");
        counts(3, "120");
        press("SHIFT AC EXE 30 DT 50 DT 120 SHIFT ) AC");
        counts(2, "80");
        press("SHIFT AC EXE 30 DT 50 DT 120 SHIFT ) 31 AC");
        counts(2, "80");
        press("SHIFT AC EXE 30 DT 50 DT 120 SHIFT ) 31 DT Cl");
        counts(2, "80");
        press("SHIFT AC EXE 50 DT 120 SHIFT ) 31 DT 40 DT 30 DT 120 SHIFT ) 31 Cl");
        counts(3, "120");
    }

    @Test
    void standardDeviation() {
        // 3-6-9 to 3-6-11
        press("MODE × SHIFT AC EXE 55 DT 54 DT 51 DT 55 DT 53 DT DT");
        shows("54 DT 52 DT", "52.");
        shows("SHIFT 2 EXE", "1.316956719");
        shows("SHIFT 3 EXE", "1.407885953");
        shows("SHIFT 1 EXE", "53.375");
        shows("SHIFT Prog 3 EXE", "8.");
        shows("SHIFT Prog 2 EXE", "427.");
        shows("SHIFT Prog 1 EXE", "22805.");
        shows("SHIFT 3 x² EXE", "1.982142857");
        shows("55 - SHIFT 1 EXE", "1.625");
        shows("54 - SHIFT 1 EXE", "0.625");
        shows("51 - SHIFT 1 EXE", "-2.375");
    }

    @Test
    void groupedData() {
        // 3-6-12
        press("MODE × SHIFT AC EXE");
        shows("110 SHIFT ) 10 DT", "110.");
        shows("130 SHIFT ) 31 DT", "130.");
        shows("150 SHIFT ) 24 DT", "150.");
        shows("170 DT DT", "170.");
        shows("190 DT DT DT", "190.");
        shows("SHIFT Prog 3 EXE", "70.");
        shows("SHIFT 1 EXE", "137.7142857");
        shows("SHIFT 3 EXE", "18.42898069");
    }

    @Test
    void inputtingAndDeletingPairs() {
        // 3-6-14 to 3-6-16
        press("MODE ÷ SHIFT AC EXE 10 SHIFT ( 20 DT 20 SHIFT ( 30 SHIFT ) 5 DT 40 SHIFT ( 50 DT");
        counts(7, "150");
        press("SHIFT AC EXE 10 SHIFT ( 40 DT 20 SHIFT ( 20 DT 30 SHIFT ( 30 DT 40 SHIFT ( 50 AC");
        counts(3, "60");
        press("SHIFT AC EXE 10 SHIFT ( 40 DT 20 SHIFT ( 20 DT 30 SHIFT ( 30 DT 40 SHIFT ( 50 DT Cl");
        counts(3, "60");
    }

    @Test
    void dataCannotBeStored() {
        press("MODE × SHIFT AC EXE 5 → SHIFT Prog 7 DT");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        press("AC ALPHA [A] SHIFT (-) 5 DT");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        counts(0, "0");
    }

    @Test
    void deviationOfImpossibleData() {
        // 30 was never entered: Σx² becomes negative
        press("MODE × SHIFT AC EXE 10 DT 20 DT 30 Cl SHIFT 2 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        // a tiny negative rounding error in the sums of equal data is no error
        calculates("SHIFT AC EXE 1.234567891 SHIFT ) 7 DT SHIFT 2 EXE", "0.");
        calculates("SHIFT AC EXE 33333.33333 DT DT DT SHIFT 3 EXE", "0.");
    }

    @Test
    void noData() {
        press("MODE × SHIFT AC EXE SHIFT 1 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("AC 5 DT SHIFT 3 EXE");
        assertEquals(ErrorType.MATH, calculator().error());
        press("AC 1 SHIFT ( 2 DT");
        assertEquals(ErrorType.SYNTAX, calculator().error());
    }

    @Test
    void correctingAnErrorInTheData() {
        press("MODE × SHIFT AC EXE 1 + DT");
        assertEquals(ErrorType.SYNTAX, calculator().error());
        input("▶", "1+");
        press("2 DT");
        counts(1, "3");
    }

    @Test
    void lastDatumIsForgotten() {
        press("MODE × SHIFT AC EXE 5 DT SHIFT AC EXE AC Cl DT");
        counts(0, "0");
        press("5 DT MODE ÷ DT");
        counts(1, "5");
    }

    @Test
    void dataAfterABuiltInFormula() {
        press("MODE × SHIFT AC EXE 1 DT 41 FMLA 3 EXE 1 EXE 2 EXE 1 EXE DT");
        counts(2, "2");
        displays("FMLA", "", "", "1.");
    }

    @Test
    void repeatingWithoutADatumChangesNothing() {
        press("MODE × SHIFT AC EXE 42 FMLA");
        final var next = calculator().upper();
        press("AC 41 FMLA 3 EXE 1 EXE 2 EXE 1 EXE");
        final var label = calculator().label();
        press("DT Cl");
        assertEquals(label, calculator().label());
        // FMLA still moves to the next formula
        input("FMLA", next);
    }

    @Test
    void engineeringDisplayOfARepeatedDatum() {
        press("MODE × SHIFT AC EXE 1234 DT");
        shows("ENG", "1.234^03");
        shows("DT", "1234.");
        shows("ENG", "1.234^03");
    }

    @Test
    void shiftedKeys() {
        // the root moves to SHIFT; Abs and ∛ cannot be used (Appendix A and printed page 74)
        shows("MODE × 3 SHIFT ˣ√ 8 EXE", "2.");
        input("AC SHIFT x² 5", "5");
    }

    @Test
    void linearRegression() {
        // 3-6-13 to 3-6-18
        press("MODE ÷ SHIFT AC EXE 10 SHIFT ( 20 DT 20 SHIFT ( 30 DT DT 40 SHIFT ( 50 DT");
        assertTrue(calculator().indicators().contains(Indicator.LR));
        counts(4, "90");
        press("SHIFT AC EXE 10 SHIFT ( 40 DT 20 SHIFT ( 20 DT 30 SHIFT ( 30 DT 40 SHIFT ( 50 DT 20 SHIFT ( 20 Cl");
        counts(3, "80");
        press("SHIFT AC EXE");
        shows("10 SHIFT ( 1003 DT", "10.");
        shows("15 SHIFT ( 1005 DT", "15.");
        shows("20 SHIFT ( 1010 DT", "20.");
        shows("25 SHIFT ( 1011 DT", "25.");
        shows("30 SHIFT ( 1014 DT", "30.");
        shows("SHIFT 7 EXE", "997.4");
        shows("SHIFT 8 EXE", "0.56");
        shows("SHIFT 9 EXE", "0.982607368");
        shows("18 SHIFT ÷ EXE", "1007.48");
        shows("1000 SHIFT × EXE", "4.642857143");
        shows("SHIFT 9 x² EXE", "0.965517241");
        shows("( SHIFT Prog 6 - SHIFT Prog 3 × SHIFT 1 × SHIFT 4 ) ÷ ( SHIFT Prog 3 - 1 ) EXE", "35.");
    }

    @Test
    void logarithmicRegression() {
        // 3-6-19
        press("MODE ÷ SHIFT AC EXE");
        shows("ln 29 SHIFT ( 1.6 DT", "3.36729583");
        shows("ln 50 SHIFT ( 23.5 DT", "3.912023005");
        shows("ln 74 SHIFT ( 38.0 DT", "4.304065093");
        shows("ln 103 SHIFT ( 46.4 DT", "4.634728988");
        shows("ln 118 SHIFT ( 48.9 DT", "4.770684624");
        nearly("SHIFT 7 EXE", "-111.1283976");
        nearly("SHIFT 8 EXE", "34.02014749");
        nearly("SHIFT 9 EXE", "0.994013946");
        nearly("ln 80 SHIFT ÷ EXE", "37.94879482");
        nearly("73 SHIFT × EXE SHIFT ln SHIFT EXE EXE", "224.1541314");
    }

    @Test
    void exponentialRegression() {
        // 3-6-20
        press("MODE ÷ SHIFT AC EXE");
        shows("6.9 SHIFT ( ln 21.4 DT", "6.9");
        shows("12.9 SHIFT ( ln 15.7 DT", "12.9");
        shows("19.8 SHIFT ( ln 12.1 DT", "19.8");
        shows("26.7 SHIFT ( ln 8.5 DT", "26.7");
        shows("35.1 SHIFT ( ln 5.2 DT", "35.1");
        nearly("SHIFT ln SHIFT 7 EXE", "30.49758742");
        nearly("SHIFT 8 EXE", "-0.049203708");
        nearly("SHIFT 9 EXE", "-0.997247351");
        nearly("16 SHIFT ÷ EXE SHIFT ln SHIFT EXE EXE", "13.87915739");
        nearly("ln 20 SHIFT × EXE", "8.574868046");
    }

    @Test
    void powerRegression() {
        // 3-6-21
        press("MODE ÷ SHIFT AC EXE");
        shows("ln 28 SHIFT ( ln 2410 DT", "3.33220451");
        shows("ln 30 SHIFT ( ln 3033 DT", "3.401197382");
        shows("ln 33 SHIFT ( ln 3895 DT", "3.496507561");
        shows("ln 35 SHIFT ( ln 4491 DT", "3.555348061");
        shows("ln 38 SHIFT ( ln 5717 DT", "3.63758616");
        nearly("SHIFT ln SHIFT 7 EXE", "0.238801082");
        nearly("SHIFT 8 EXE", "2.771866148");
        nearly("SHIFT 9 EXE", "0.998906256");
        nearly("ln 40 SHIFT ÷ EXE SHIFT ln SHIFT EXE EXE", "6587.674743");
        nearly("ln 1000 SHIFT × EXE SHIFT ln SHIFT EXE EXE", "20.26225659");
    }
}
