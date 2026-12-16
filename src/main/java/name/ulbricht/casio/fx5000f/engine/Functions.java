package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

import name.ulbricht.casio.fx5000f.math.DecimalMath;
import name.ulbricht.casio.fx5000f.math.Precision;

/// The calculator's operations and functions with the input ranges of the owner's manual
/// (Appendix C). Arguments and results are internal values; every result is rounded to the internal
/// precision. An argument out of range throws an [ArithmeticException].
final class Functions {

    /// Largest argument of `eˣ`, `sinh` and `cosh`: ln 10¹⁰⁰.
    private static final BigDecimal MAX_EXP = new BigDecimal("230.2585092");

    /// Largest argument of the trigonometric functions, in degrees.
    private static final BigDecimal MAX_TRIG_DEGREES = new BigDecimal("9E9");

    private static final BigDecimal HALF_PI = DecimalMath.PI.divide(BigDecimal.TWO, DecimalMath.WORK);

    /// Exponent of ten from which powers overflow.
    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);

    /// Smallest argument out of the range of `sinh⁻¹` and `cosh⁻¹`.
    private static final BigDecimal INVERSE_HYPERBOLIC_LIMIT = new BigDecimal("5E99");

    /// Precision for testing whether a reciprocal is a whole number.
    private static final MathContext RECIPROCAL = new MathContext(10, RoundingMode.HALF_UP);

    private Functions() {
    }

    /// Applies a binary operator.
    static BigDecimal binary(final Token operator, final BigDecimal x, final BigDecimal y) {
        return Precision.internal(switch (operator) {
            case PLUS -> x.add(y);
            case MINUS -> x.subtract(y);
            case TIMES -> x.multiply(y);
            case DIVIDE -> {
                if (y.signum() == 0) {
                    throw new ArithmeticException("division by zero");
                }
                yield x.divide(y, DecimalMath.WORK);
            }
            case POWER -> power(x, y);
            case ROOT -> root(x, y);
            default -> throw new IllegalArgumentException(operator + " is no binary operator");
        });
    }

    /// Applies a function written before or after its argument.
    static BigDecimal unary(final Token function, final BigDecimal x, final AngleUnit unit) {
        return Precision.internal(switch (function) {
            case NEGATE -> x.negate();
            case ABS -> x.abs();
            case SQRT -> DecimalMath.sqrt(x);
            case CBRT -> root(BigDecimal.valueOf(3), x);
            case SQUARE -> x.multiply(x);
            case RECIPROCAL -> {
                if (x.signum() == 0) {
                    throw new ArithmeticException("1/0");
                }
                yield BigDecimal.ONE.divide(x, DecimalMath.WORK);
            }
            case FACTORIAL -> DecimalMath.factorial(x);
            case LOG -> DecimalMath.log10(x);
            case LN -> DecimalMath.ln(x);
            case TEN_POWER -> power(BigDecimal.TEN, x);
            case E_POWER -> exp(x);
            case SIN -> sin(x, unit);
            case COS -> cos(x, unit);
            case TAN -> tan(x, unit);
            case ASIN -> AngleUnit.RADIANS.convert(DecimalMath.asin(x), unit);
            case ACOS -> AngleUnit.RADIANS.convert(DecimalMath.acos(x), unit);
            case ATAN -> AngleUnit.RADIANS.convert(DecimalMath.atan(x), unit);
            case SINH -> DecimalMath.sinh(checkHyperbolic(x));
            case COSH -> DecimalMath.cosh(checkHyperbolic(x));
            case TANH -> DecimalMath.tanh(x);
            case ASINH -> DecimalMath.asinh(checkInverseHyperbolic(x));
            case ACOSH -> DecimalMath.acosh(checkInverseHyperbolic(x));
            case ATANH -> DecimalMath.atanh(x);
            case UNIT_DEGREES -> AngleUnit.DEGREES.convert(x, unit);
            case UNIT_RADIANS -> AngleUnit.RADIANS.convert(x, unit);
            case UNIT_GRADS -> AngleUnit.GRADS.convert(x, unit);
            default -> throw new IllegalArgumentException(function + " is no function");
        });
    }

    /// Returns `x^n` for a whole exponent entered with superscript digits.
    static BigDecimal integerPower(final BigDecimal x, final BigDecimal n) {
        return Precision.internal(power(x, n));
    }

    /// `x^y`: for a negative base, `y` must be whole or the reciprocal of an odd number.
    private static BigDecimal power(final BigDecimal x, final BigDecimal y) {
        if (x.signum() == 0) {
            if (y.signum() > 0) {
                return BigDecimal.ZERO;
            }
            throw new ArithmeticException("0 ^ " + y);
        }
        if (x.signum() < 0 && !DecimalMath.isInteger(y)) {
            final var reciprocal = BigDecimal.ONE.divide(y, RECIPROCAL);
            if (isOdd(reciprocal)) {
                return power(x.negate(), y).negate();
            }
            throw new ArithmeticException(x + " ^ " + y);
        }
        if (underflows(y.multiply(DecimalMath.log10(x.abs())))) {
            return BigDecimal.ZERO;
        }
        return DecimalMath.pow(x, y);
    }

    /// `x ˣ√ y`, the x-th root of y: for a negative radicand, `x` must be odd or the reciprocal of a
    /// whole number.
    private static BigDecimal root(final BigDecimal x, final BigDecimal y) {
        if (x.signum() == 0) {
            throw new ArithmeticException("0th root");
        }
        final var reciprocal = BigDecimal.ONE.divide(x, DecimalMath.WORK);
        if (y.signum() == 0) {
            if (x.signum() > 0) {
                return BigDecimal.ZERO;
            }
            throw new ArithmeticException("root of 0");
        }
        if (y.signum() < 0) {
            if (isOdd(x)) {
                return root(x, y.negate()).negate();
            }
            final var whole = reciprocal.round(RECIPROCAL);
            if (DecimalMath.isInteger(whole)) {
                return power(y, whole);
            }
            throw new ArithmeticException(x + " root of " + y);
        }
        if (underflows(reciprocal.multiply(DecimalMath.log10(y)))) {
            return BigDecimal.ZERO;
        }
        return DecimalMath.root(x, y);
    }

    private static BigDecimal exp(final BigDecimal x) {
        if (x.compareTo(MAX_EXP) > 0) {
            throw new ArithmeticException("e ^ " + x);
        }
        if (x.compareTo(MAX_EXP.negate()) < 0) {
            return BigDecimal.ZERO;
        }
        return DecimalMath.exp(x);
    }

    private static BigDecimal checkHyperbolic(final BigDecimal x) {
        if (x.abs().compareTo(MAX_EXP) > 0) {
            throw new ArithmeticException("hyperbolic function of " + x);
        }
        return x;
    }

    private static BigDecimal checkInverseHyperbolic(final BigDecimal x) {
        if (x.abs().compareTo(INVERSE_HYPERBOLIC_LIMIT) >= 0) {
            throw new ArithmeticException("inverse hyperbolic function of " + x);
        }
        return x;
    }

    /// Checks the decimal exponent of a power: from 100 on, the power overflows; below -100 it is 0.
    private static boolean underflows(final BigDecimal exponent) {
        if (exponent.compareTo(HUNDRED) >= 0) {
            throw new ArithmeticException("power overflows");
        }
        return exponent.compareTo(HUNDRED.negate()) < 0;
    }

    private static boolean isOdd(final BigDecimal x) {
        return DecimalMath.isInteger(x) && x.toBigInteger().testBit(0);
    }

    private static BigDecimal sin(final BigDecimal x, final AngleUnit unit) {
        final var quarter = quarter(x, unit);
        if (quarter >= 0) {
            return BigDecimal.valueOf(new int[] {0, 1, 0, -1}[quarter]);
        }
        return DecimalMath.sin(unit.convert(reduce(x, unit), AngleUnit.RADIANS));
    }

    private static BigDecimal cos(final BigDecimal x, final AngleUnit unit) {
        final var quarter = quarter(x, unit);
        if (quarter >= 0) {
            return BigDecimal.valueOf(new int[] {1, 0, -1, 0}[quarter]);
        }
        return DecimalMath.cos(unit.convert(reduce(x, unit), AngleUnit.RADIANS));
    }

    private static BigDecimal tan(final BigDecimal x, final AngleUnit unit) {
        final var quarter = quarter(x, unit);
        if (quarter >= 0) {
            if (quarter % 2 == 1) {
                throw new ArithmeticException("tan of " + x);
            }
            return BigDecimal.ZERO;
        }
        if (unit == AngleUnit.RADIANS && isPole(x)) {
            throw new ArithmeticException("tan of " + x);
        }
        return DecimalMath.tan(unit.convert(reduce(x, unit), AngleUnit.RADIANS));
    }

    /// Tells whether an angle in radians is an odd multiple of π/2, but for the rounding of internal values.
    private static boolean isPole(final BigDecimal x) {
        final var quarters = x.divide(HALF_PI, DecimalMath.WORK).setScale(0, RoundingMode.HALF_UP);
        final var tolerance = x.abs().movePointLeft(Precision.INTERNAL_DIGITS - 1);
        return isOdd(quarters) && x.subtract(quarters.multiply(HALF_PI)).abs().compareTo(tolerance) < 0;
    }

    /// Checks the range of a trigonometric argument and reduces it to one turn.
    private static BigDecimal reduce(final BigDecimal x, final AngleUnit unit) {
        if (unit.convert(x.abs(), AngleUnit.DEGREES).compareTo(MAX_TRIG_DEGREES) >= 0) {
            throw new ArithmeticException("trigonometric function of " + x);
        }
        return unit == AngleUnit.RADIANS ? x : x.remainder(unit.turn());
    }

    /// Returns the number of quarter turns (0 to 3) if an angle in degrees or grads is an exact
    /// multiple of a quarter turn, else -1.
    private static int quarter(final BigDecimal x, final AngleUnit unit) {
        if (unit == AngleUnit.RADIANS) {
            return -1;
        }
        final var reduced = reduce(x, unit);
        final var quarters = reduced.divide(unit.turn().divide(BigDecimal.valueOf(4)), DecimalMath.WORK);
        if (!DecimalMath.isInteger(quarters)) {
            return -1;
        }
        return Math.floorMod(quarters.intValueExact(), 4);
    }
}
