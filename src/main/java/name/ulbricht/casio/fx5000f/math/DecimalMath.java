package name.ulbricht.casio.fx5000f.math;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;

/// Elementary functions on [BigDecimal] with a fixed working precision far above the calculator's
/// internal precision, so that the results can be rounded to it reliably.
///
/// Every function throws an [ArithmeticException] for an argument outside its domain; the caller
/// turns it into the calculator's math error.
public final class DecimalMath {

    /// The working precision: 40 significant digits.
    public static final MathContext WORK = new MathContext(40, RoundingMode.HALF_EVEN);

    /// Precision of intermediate values, with guard digits against the losses of argument reduction.
    private static final MathContext GUARD = new MathContext(60, RoundingMode.HALF_EVEN);

    /// π to 100 digits.
    private static final BigDecimal PI_100 = new BigDecimal("3.14159265358979323846264338327950288419716939937510"
            + "58209749445923078164062862089986280348253421170679");

    /// π, rounded to the working precision.
    public static final BigDecimal PI = PI_100.round(WORK);

    private static final BigDecimal TWO = BigDecimal.valueOf(2);
    private static final BigDecimal HALF = new BigDecimal("0.5");
    private static final BigDecimal EPSILON = BigDecimal.ONE.movePointLeft(GUARD.getPrecision() + 2);
    private static final BigDecimal LN10 = lnSeries(BigDecimal.TEN.sqrt(GUARD)).multiply(TWO, GUARD);

    private DecimalMath() {
    }

    /// Returns `e^x`.
    ///
    /// @param x the exponent
    /// @return the power of e
    public static BigDecimal exp(final BigDecimal x) {
        if (x.signum() == 0) {
            return BigDecimal.ONE;
        }
        // Halve the argument until it is small, sum the series, square the result as often
        var halvings = 0;
        var y = x;
        while (y.abs().compareTo(HALF) > 0) {
            y = y.divide(TWO, GUARD);
            halvings++;
        }
        var sum = BigDecimal.ONE;
        var term = BigDecimal.ONE;
        for (var n = 1; term.abs().compareTo(EPSILON) > 0; n++) {
            term = term.multiply(y, GUARD).divide(BigDecimal.valueOf(n), GUARD);
            sum = sum.add(term, GUARD);
        }
        for (var i = 0; i < halvings; i++) {
            sum = sum.multiply(sum, GUARD);
        }
        return sum.round(WORK);
    }

    /// Returns the natural logarithm.
    ///
    /// @param x a positive number
    /// @return `ln x`
    /// @throws ArithmeticException if `x <= 0`
    public static BigDecimal ln(final BigDecimal x) {
        if (x.signum() <= 0) {
            throw new ArithmeticException("ln of " + x);
        }
        // x = m · 10^e with 1 <= m < 10
        final var exponent = x.precision() - x.scale() - 1;
        final var mantissa = x.movePointLeft(exponent);
        return lnSeries(mantissa).add(LN10.multiply(BigDecimal.valueOf(exponent), GUARD), GUARD).round(WORK);
    }

    /// Returns the common logarithm.
    ///
    /// @param x a positive number
    /// @return `log x`
    /// @throws ArithmeticException if `x <= 0`
    public static BigDecimal log10(final BigDecimal x) {
        if (x.signum() > 0 && x.unscaledValue().abs().equals(BigInteger.ONE)) {
            // exact for powers of ten
            return BigDecimal.valueOf(-x.scale());
        }
        return ln(x).divide(LN10, WORK);
    }

    /// The logarithm of a number between 0.5 and 10, with guard precision.
    private static BigDecimal lnSeries(final BigDecimal x) {
        // Bring x close to 1 by taking square roots, then ln x = 2 atanh((x - 1) / (x + 1))
        var y = x;
        var roots = 0;
        while (y.subtract(BigDecimal.ONE).abs().compareTo(new BigDecimal("0.01")) > 0) {
            y = y.sqrt(GUARD);
            roots++;
        }
        final var z = y.subtract(BigDecimal.ONE).divide(y.add(BigDecimal.ONE), GUARD);
        final var z2 = z.multiply(z, GUARD);
        var power = z;
        var sum = z;
        for (var n = 3; power.abs().compareTo(EPSILON) > 0; n += 2) {
            power = power.multiply(z2, GUARD);
            sum = sum.add(power.divide(BigDecimal.valueOf(n), GUARD), GUARD);
        }
        return sum.multiply(TWO.pow(roots + 1), GUARD);
    }

    /// Returns `x^y`.
    ///
    /// A negative base is allowed with an integer exponent only; odd roots of negative numbers are
    /// taken with [#root(BigDecimal, BigDecimal)].
    ///
    /// @param x the base
    /// @param y the exponent
    /// @return the power
    /// @throws ArithmeticException if the power is not defined
    public static BigDecimal pow(final BigDecimal x, final BigDecimal y) {
        if (x.signum() == 0) {
            if (y.signum() > 0) {
                return BigDecimal.ZERO;
            }
            throw new ArithmeticException("0 ^ " + y);
        }
        if (isInteger(y) && y.abs().compareTo(BigDecimal.valueOf(1000)) <= 0) {
            final var n = y.intValueExact();
            return n >= 0 ? x.pow(n, GUARD).round(WORK) : BigDecimal.ONE.divide(x.pow(-n, GUARD), WORK);
        }
        if (x.signum() > 0) {
            return exp(y.multiply(ln(x), GUARD));
        }
        if (isInteger(y)) {
            final var magnitude = exp(y.multiply(ln(x.negate()), GUARD));
            return y.toBigInteger().testBit(0) ? magnitude.negate() : magnitude;
        }
        throw new ArithmeticException(x + " ^ " + y);
    }

    /// Returns the `n`-th root of `x` (`x^(1/n)`); odd roots of negative numbers are negative.
    ///
    /// @param n the degree of the root, not 0
    /// @param x the radicand
    /// @return the root
    /// @throws ArithmeticException if the root is not defined
    public static BigDecimal root(final BigDecimal n, final BigDecimal x) {
        if (n.signum() == 0) {
            throw new ArithmeticException("0th root");
        }
        if (x.signum() < 0) {
            if (isInteger(n) && n.toBigInteger().testBit(0)) {
                return root(n, x.negate()).negate();
            }
            throw new ArithmeticException("root of " + x);
        }
        if (x.signum() == 0) {
            if (n.signum() > 0) {
                return BigDecimal.ZERO;
            }
            throw new ArithmeticException("root of 0");
        }
        return exp(ln(x).divide(n, GUARD));
    }

    /// Returns the square root.
    ///
    /// @param x a number that is not negative
    /// @return `√x`
    /// @throws ArithmeticException if `x < 0`
    public static BigDecimal sqrt(final BigDecimal x) {
        if (x.signum() < 0) {
            throw new ArithmeticException("sqrt of " + x);
        }
        return x.sqrt(WORK);
    }

    /// Returns the sine of an angle in radians.
    ///
    /// @param x the angle in radians
    /// @return `sin x`
    public static BigDecimal sin(final BigDecimal x) {
        // Reduce to [-π, π]
        final var twoPi = PI_100.multiply(TWO);
        var y = x.remainder(twoPi, GUARD);
        if (y.compareTo(PI_100) > 0) {
            y = y.subtract(twoPi, GUARD);
        } else if (y.compareTo(PI_100.negate()) < 0) {
            y = y.add(twoPi, GUARD);
        }
        // Reduce to [-π/2, π/2]: sin(π - y) = sin y
        final var halfPi = PI_100.divide(TWO, GUARD);
        if (y.compareTo(halfPi) > 0) {
            y = PI_100.subtract(y, GUARD);
        } else if (y.compareTo(halfPi.negate()) < 0) {
            y = PI_100.negate().subtract(y, GUARD);
        }
        final var y2 = y.multiply(y, GUARD);
        var term = y;
        var sum = y;
        for (var n = 2; term.abs().compareTo(EPSILON) > 0; n += 2) {
            term = term.multiply(y2, GUARD).divide(BigDecimal.valueOf((long) n * (n + 1)), GUARD).negate();
            sum = sum.add(term, GUARD);
        }
        return clean(sum).round(WORK);
    }

    /// Returns the cosine of an angle in radians.
    ///
    /// @param x the angle in radians
    /// @return `cos x`
    public static BigDecimal cos(final BigDecimal x) {
        return sin(PI_100.divide(TWO, GUARD).subtract(x.abs(), GUARD));
    }

    /// Returns the tangent of an angle in radians.
    ///
    /// @param x the angle in radians
    /// @return `tan x`
    /// @throws ArithmeticException if the cosine of `x` is 0
    public static BigDecimal tan(final BigDecimal x) {
        final var cos = cos(x);
        if (cos.signum() == 0) {
            throw new ArithmeticException("tan at pole");
        }
        return sin(x).divide(cos, WORK);
    }

    /// Returns the arc tangent in radians.
    ///
    /// @param x any number
    /// @return `atan x` in `(-π/2, π/2)`
    public static BigDecimal atan(final BigDecimal x) {
        if (x.signum() < 0) {
            return atan(x.negate()).negate();
        }
        if (x.compareTo(BigDecimal.ONE) > 0) {
            return PI_100.divide(TWO, GUARD).subtract(atanSeries(BigDecimal.ONE.divide(x, GUARD)), GUARD).round(WORK);
        }
        return atanSeries(x).round(WORK);
    }

    /// The arc tangent of a number between 0 and 1, with guard precision.
    private static BigDecimal atanSeries(final BigDecimal x) {
        // atan x = 2 atan(x / (1 + √(1 + x²))), applied until x is small
        var y = x;
        var doublings = 0;
        while (y.compareTo(new BigDecimal("0.05")) > 0) {
            y = y.divide(BigDecimal.ONE.add(BigDecimal.ONE.add(y.multiply(y, GUARD)).sqrt(GUARD)), GUARD);
            doublings++;
        }
        final var y2 = y.multiply(y, GUARD);
        var power = y;
        var sum = y;
        for (var n = 3; power.abs().compareTo(EPSILON) > 0; n += 2) {
            power = power.multiply(y2, GUARD).negate();
            sum = sum.add(power.divide(BigDecimal.valueOf(n), GUARD), GUARD);
        }
        return sum.multiply(TWO.pow(doublings), GUARD);
    }

    /// Returns the arc sine in radians.
    ///
    /// @param x a number between -1 and 1
    /// @return `asin x` in `[-π/2, π/2]`
    /// @throws ArithmeticException if `|x| > 1`
    public static BigDecimal asin(final BigDecimal x) {
        final var compare = x.abs().compareTo(BigDecimal.ONE);
        if (compare > 0) {
            throw new ArithmeticException("asin of " + x);
        }
        if (compare == 0) {
            final var halfPi = PI_100.divide(TWO, WORK);
            return x.signum() > 0 ? halfPi : halfPi.negate();
        }
        final var cos = BigDecimal.ONE.subtract(x.multiply(x, GUARD), GUARD).sqrt(GUARD);
        return atan(x.divide(cos, GUARD));
    }

    /// Returns the arc cosine in radians.
    ///
    /// @param x a number between -1 and 1
    /// @return `acos x` in `[0, π]`
    /// @throws ArithmeticException if `|x| > 1`
    public static BigDecimal acos(final BigDecimal x) {
        return PI_100.divide(TWO, GUARD).subtract(asin(x), GUARD).round(WORK);
    }

    /// Returns the hyperbolic sine.
    ///
    /// @param x any number
    /// @return `sinh x`
    public static BigDecimal sinh(final BigDecimal x) {
        if (x.abs().compareTo(new BigDecimal("0.001")) < 0) {
            // series, avoids the cancellation of e^x - e^-x
            final var x3 = x.pow(3, GUARD);
            return x.add(x3.divide(BigDecimal.valueOf(6), GUARD), GUARD)
                    .add(x3.multiply(x.pow(2, GUARD), GUARD).divide(BigDecimal.valueOf(120), GUARD), GUARD)
                    .round(WORK);
        }
        final var e = exp(x);
        return e.subtract(BigDecimal.ONE.divide(e, GUARD), GUARD).divide(TWO, WORK);
    }

    /// Returns the hyperbolic cosine.
    ///
    /// @param x any number
    /// @return `cosh x`
    public static BigDecimal cosh(final BigDecimal x) {
        final var e = exp(x);
        return e.add(BigDecimal.ONE.divide(e, GUARD), GUARD).divide(TWO, WORK);
    }

    /// Returns the hyperbolic tangent.
    ///
    /// @param x any number
    /// @return `tanh x`
    public static BigDecimal tanh(final BigDecimal x) {
        if (x.abs().compareTo(BigDecimal.valueOf(60)) > 0) {
            return BigDecimal.valueOf(x.signum());
        }
        return sinh(x).divide(cosh(x), WORK);
    }

    /// Returns the inverse hyperbolic sine.
    ///
    /// @param x any number
    /// @return `asinh x`
    public static BigDecimal asinh(final BigDecimal x) {
        if (x.signum() < 0) {
            return asinh(x.negate()).negate();
        }
        if (x.signum() == 0) {
            return BigDecimal.ZERO;
        }
        return ln(x.add(x.multiply(x, GUARD).add(BigDecimal.ONE, GUARD).sqrt(GUARD), GUARD));
    }

    /// Returns the inverse hyperbolic cosine.
    ///
    /// @param x a number of at least 1
    /// @return `acosh x`, not negative
    /// @throws ArithmeticException if `x < 1`
    public static BigDecimal acosh(final BigDecimal x) {
        if (x.compareTo(BigDecimal.ONE) < 0) {
            throw new ArithmeticException("acosh of " + x);
        }
        return ln(x.add(x.multiply(x, GUARD).subtract(BigDecimal.ONE, GUARD).sqrt(GUARD), GUARD));
    }

    /// Returns the inverse hyperbolic tangent.
    ///
    /// @param x a number between -1 and 1 (exclusive)
    /// @return `atanh x`
    /// @throws ArithmeticException if `|x| >= 1`
    public static BigDecimal atanh(final BigDecimal x) {
        if (x.abs().compareTo(BigDecimal.ONE) >= 0) {
            throw new ArithmeticException("atanh of " + x);
        }
        if (x.signum() == 0) {
            return BigDecimal.ZERO;
        }
        final var quotient = BigDecimal.ONE.add(x).divide(BigDecimal.ONE.subtract(x), GUARD);
        return ln(quotient).divide(TWO, WORK);
    }

    /// Returns the factorial of a whole number.
    ///
    /// @param x a whole number between 0 and 69
    /// @return `x!`
    /// @throws ArithmeticException if `x` is negative, not whole or larger than 69
    public static BigDecimal factorial(final BigDecimal x) {
        if (!isInteger(x) || x.signum() < 0 || x.compareTo(BigDecimal.valueOf(69)) > 0) {
            throw new ArithmeticException("factorial of " + x);
        }
        var result = BigInteger.ONE;
        for (var i = 2; i <= x.intValueExact(); i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return new BigDecimal(result).round(WORK);
    }

    /// Tells whether a number is whole.
    ///
    /// @param x the number
    /// @return `true` if `x` has no fractional part
    public static boolean isInteger(final BigDecimal x) {
        return x.signum() == 0 || x.stripTrailingZeros().scale() <= 0;
    }

    /// Sets values that are only rounding noise around 0 to exactly 0.
    private static BigDecimal clean(final BigDecimal x) {
        return x.abs().compareTo(BigDecimal.ONE.movePointLeft(WORK.getPrecision() + 5)) < 0 ? BigDecimal.ZERO : x;
    }
}
