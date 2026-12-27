package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;

import name.ulbricht.casio.fx5000f.math.DecimalMath;
import name.ulbricht.casio.fx5000f.math.Precision;

/// The statistics of the SD and LR modes. The sums are kept in the constant memories, as on the
/// original: K1 Σx², K2 Σx, K3 n, K4 Σy², K5 Σy, K6 Σxy. All results are calculated from them with the
/// formulas of the owner's manual (Appendix C) and rounded to the internal precision; a result that
/// cannot be calculated, such as the mean of no data, throws an [ArithmeticException].
final class Statistics {

    /// Data must be smaller than this in magnitude.
    private static final BigDecimal MAX_DATA = BigDecimal.ONE.movePointRight(50);

    private static final int SUM_X2 = 1;
    private static final int SUM_X = 2;
    private static final int COUNT = 3;
    private static final int SUM_Y2 = 4;
    private static final int SUM_Y = 5;
    private static final int SUM_XY = 6;

    private final BigDecimal[] memories;

    /// Works on the given constant memories.
    ///
    /// @param memories the constant memories K0 to K9
    Statistics(final BigDecimal[] memories) {
        this.memories = memories;
    }

    /// Clears the statistical memories K1 to K6 (`Scl`).
    void clear() {
        for (var i = SUM_X2; i <= SUM_XY; i++) {
            this.memories[i] = BigDecimal.ZERO;
        }
    }

    /// Adds a datum or data pair, or removes it with a negative frequency.
    ///
    /// @param x         the x-datum
    /// @param y         the y-datum, 0 in the SD mode
    /// @param frequency how often the datum occurs; negative to delete it
    /// @throws ArithmeticException if a datum is out of range
    void add(final BigDecimal x, final BigDecimal y, final BigDecimal frequency) {
        if (x.abs().compareTo(MAX_DATA) >= 0 || y.abs().compareTo(MAX_DATA) >= 0) {
            throw new ArithmeticException("datum out of range");
        }
        final var sums = new BigDecimal[] {
            sum(SUM_X2, frequency.multiply(x).multiply(x)), sum(SUM_X, frequency.multiply(x)), sum(COUNT, frequency),
            sum(SUM_Y2, frequency.multiply(y).multiply(y)), sum(SUM_Y, frequency.multiply(y)),
            sum(SUM_XY, frequency.multiply(x).multiply(y)),
        };
        System.arraycopy(sums, 0, this.memories, SUM_X2, sums.length);
    }

    private BigDecimal sum(final int memory, final BigDecimal addend) {
        return Precision.internal(this.memories[memory].add(addend));
    }

    /// Returns a statistical value.
    ///
    /// @param token one of the tokens of the statistical values (`x̄`, `xσn`, …, `r`)
    /// @return the value
    BigDecimal value(final Token token) {
        return Precision.internal(switch (token) {
            case MEAN_X -> divide(sumX(), n());
            case MEAN_Y -> divide(sumY(), n());
            case POPULATION_DEVIATION_X -> deviation(sumX(), sumX2(), n());
            case SAMPLE_DEVIATION_X -> deviation(sumX(), sumX2(), n().subtract(BigDecimal.ONE));
            case POPULATION_DEVIATION_Y -> deviation(sumY(), sumY2(), n());
            case SAMPLE_DEVIATION_Y -> deviation(sumY(), sumY2(), n().subtract(BigDecimal.ONE));
            case REGRESSION_A -> regressionA();
            case REGRESSION_B -> regressionB();
            case CORRELATION -> correlation();
            default -> throw new IllegalArgumentException(token + " is no statistical value");
        });
    }

    /// Returns the estimated value of x for a y, or of y for an x, by the regression formula.
    ///
    /// @param token `x̂` or `ŷ`
    /// @param value the given y or x
    /// @return x̂ = (y - A) / B, or ŷ = A + Bx
    BigDecimal estimate(final Token token, final BigDecimal value) {
        return Precision.internal(switch (token) {
            case ESTIMATE_X -> divide(subtract(value, regressionA()), regressionB());
            case ESTIMATE_Y -> regressionA().add(multiply(regressionB(), value));
            default -> throw new IllegalArgumentException(token + " is no estimate");
        });
    }

    private BigDecimal n() {
        return this.memories[COUNT];
    }

    private BigDecimal sumX() {
        return this.memories[SUM_X];
    }

    private BigDecimal sumX2() {
        return this.memories[SUM_X2];
    }

    private BigDecimal sumY() {
        return this.memories[SUM_Y];
    }

    private BigDecimal sumY2() {
        return this.memories[SUM_Y2];
    }

    private BigDecimal sumXy() {
        return this.memories[SUM_XY];
    }

    /// `Σuv - Σu·Σv/n`, the sum of the products of the deviations from the means.
    private BigDecimal deviations(final BigDecimal sumUv, final BigDecimal sumU, final BigDecimal sumV) {
        return subtract(sumUv, divide(multiply(sumU, sumV), n()));
    }

    /// `B = Sxy / Sxx`; this form of the formula of the manual matches its examples best.
    private BigDecimal regressionB() {
        return divide(deviations(sumXy(), sumX(), sumY()), deviations(sumX2(), sumX(), sumX()));
    }

    /// `A = ȳ - B·x̄`.
    private BigDecimal regressionA() {
        return subtract(divide(sumY(), n()), multiply(regressionB(), divide(sumX(), n())));
    }

    /// `r = Sxy / √(Sxx·Syy)`.
    private BigDecimal correlation() {
        final var xx = deviations(sumX2(), sumX(), sumX());
        final var yy = deviations(sumY2(), sumY(), sumY());
        return divide(deviations(sumXy(), sumX(), sumY()), Precision.internal(DecimalMath.sqrt(multiply(xx, yy))));
    }

    /// `sqrt((Σx² - (Σx)²/n) / divisor)`.
    private BigDecimal deviation(final BigDecimal sum, final BigDecimal sumOfSquares, final BigDecimal divisor) {
        final var squares = subtract(sumOfSquares, divide(multiply(sum, sum), n()));
        // rounding may leave a tiny negative sum for equal data
        final var tolerance = sumOfSquares.movePointLeft(Precision.DISPLAY_DIGITS);
        final var roundingError = squares.signum() < 0 && squares.negate().compareTo(tolerance) <= 0;
        return DecimalMath.sqrt(divide(roundingError ? BigDecimal.ZERO : squares, divisor));
    }

    // Each operation is rounded to the internal precision, as the calculator does.

    private static BigDecimal multiply(final BigDecimal x, final BigDecimal y) {
        return Precision.internal(x.multiply(y));
    }

    private static BigDecimal subtract(final BigDecimal x, final BigDecimal y) {
        return Precision.internal(x.subtract(y));
    }

    private static BigDecimal divide(final BigDecimal dividend, final BigDecimal divisor) {
        if (divisor.signum() == 0) {
            throw new ArithmeticException("division by zero");
        }
        return Precision.internal(dividend.divide(divisor, DecimalMath.WORK));
    }
}
