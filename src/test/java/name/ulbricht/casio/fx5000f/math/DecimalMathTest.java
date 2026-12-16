package name.ulbricht.casio.fx5000f.math;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.function.UnaryOperator;

import org.junit.jupiter.api.Test;

/// The elementary functions, compared with reference values to 25 significant digits.
class DecimalMathTest {

    private static final MathContext DIGITS = new MathContext(25);

    private static void check(final String expected, final UnaryOperator<BigDecimal> function, final String x) {
        assertEquals(new BigDecimal(expected).round(DIGITS).stripTrailingZeros(),
                function.apply(new BigDecimal(x)).round(DIGITS).stripTrailingZeros(), () -> "f(" + x + ")");
    }

    @Test
    void exponentialAndLogarithms() {
        check("2.71828182845904523536028747135", DecimalMath::exp, "1");
        check("4.53999297624848515355915155605E-5", DecimalMath::exp, "-10");
        check("2.68811714181613544841262555158E+43", DecimalMath::exp, "100");
        check("0.693147180559945309417232121458", DecimalMath::ln, "2");
        check("230.258509299404568401799145468", DecimalMath::ln, "1E100");
        check("-6.90775527898213705205397436405", DecimalMath::ln, "0.001");
        check("0.301029995663981195213738894724", DecimalMath::log10, "2");
        check("-5", DecimalMath::log10, "0.00001");
        assertThrows(ArithmeticException.class, () -> DecimalMath.ln(BigDecimal.ZERO));
    }

    @Test
    void trigonometry() {
        check("0.841470984807896506652502321630", DecimalMath::sin, "1");
        assertTrue(DecimalMath.sin(DecimalMath.PI).abs().compareTo(new BigDecimal("1E-38")) < 0, "sin pi");
        check("0.540302305868139717400936607443", DecimalMath::cos, "1");
        check("-0.839071529076452452258863947825", DecimalMath::cos, "10");
        check("1.55740772465490223050697480745", DecimalMath::tan, "1");
        check("0.785398163397448309615660845820", DecimalMath::atan, "1");
        check("1.47112767430373459185287557176", DecimalMath::atan, "10");
        check("0.523598775598298873077107230547", DecimalMath::asin, "0.5");
        check("2.09439510239319549230842892219", DecimalMath::acos, "-0.5");
        check("3.14159265358979323846264338328", DecimalMath::acos, "-1");
        check("1.57079632679489661923132169164", DecimalMath::acos, "0");
        check("0", DecimalMath::acos, "1");
        assertThrows(ArithmeticException.class, () -> DecimalMath.asin(new BigDecimal("1.0000001")));
    }

    @Test
    void hyperbolicFunctions() {
        check("1.17520119364380145688238185060", DecimalMath::sinh, "1");
        check("1.54308063481524377847790562075", DecimalMath::cosh, "1");
        check("0.761594155955764888119458282605", DecimalMath::tanh, "1");
        check("0.881373587019543025232609324979", DecimalMath::asinh, "1");
        check("1.31695789692481670862504634730", DecimalMath::acosh, "2");
        check("0.549306144334054845697622618461", DecimalMath::atanh, "0.5");
    }

    @Test
    void tinyArguments() {
        check("1E-70", DecimalMath::sin, "1E-70");
        check("1E-70", DecimalMath::sinh, "1E-70");
        check("-1.23456789E-53", DecimalMath::asinh, "-1.23456789E-53");
        check("1E-70", DecimalMath::asinh, "1E-70");
        check("-1E-70", DecimalMath::atanh, "-1E-70");
        // on both sides of the change to the series
        check("9.99999999999999999999999833333E-13", DecimalMath::asinh, "1E-12");
        check("1.00000000000000000000000033333E-12", DecimalMath::atanh, "1E-12");
        check("8.99999999999999999999999878500E-13", DecimalMath::asinh, "9E-13");
        check("9.00000000000000000000000243000E-13", DecimalMath::atanh, "9E-13");
        assertEquals(0, DecimalMath.asinh(BigDecimal.ZERO).signum());
        assertEquals(0, DecimalMath.atanh(BigDecimal.ZERO).signum());
    }

    @Test
    void powersAndRoots() {
        assertEquals(0, new BigDecimal("1024").compareTo(DecimalMath.pow(BigDecimal.TWO, BigDecimal.TEN)));
        assertEquals(0, new BigDecimal("-8").compareTo(
                DecimalMath.pow(BigDecimal.TWO.negate(), BigDecimal.valueOf(3))));
        assertEquals(new BigDecimal("2.66514414269022518865029724987").round(DIGITS),
                DecimalMath.pow(BigDecimal.TWO, new BigDecimal("1.414213562373095048801688724")).round(DIGITS));
        assertEquals(0, BigDecimal.TWO.compareTo(
                DecimalMath.root(BigDecimal.valueOf(3), BigDecimal.valueOf(8)).round(DIGITS)));
        assertThrows(ArithmeticException.class, () -> DecimalMath.root(BigDecimal.ZERO, BigDecimal.TWO));
        assertThrows(ArithmeticException.class, () -> DecimalMath.pow(BigDecimal.TWO.negate(), new BigDecimal("0.5")));
        assertThrows(ArithmeticException.class, () -> DecimalMath.root(BigDecimal.TWO, BigDecimal.ONE.negate()));
        assertEquals(new BigDecimal("1.71122452428141311372468338881E+98").round(DIGITS),
                DecimalMath.factorial(BigDecimal.valueOf(69)).round(DIGITS));
        assertThrows(ArithmeticException.class, () -> DecimalMath.factorial(BigDecimal.valueOf(70)));
    }
}
