package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;

import name.ulbricht.casio.fx5000f.math.DecimalMath;

/// Units of angular measurement.
public enum AngleUnit {

    /// Degrees: a full turn is 360.
    DEGREES(BigDecimal.valueOf(360)),
    /// Radians: a full turn is 2π.
    RADIANS(DecimalMath.PI.multiply(BigDecimal.TWO)),
    /// Grads: a full turn is 400.
    GRADS(BigDecimal.valueOf(400));

    /// The size of a full turn in this unit.
    private final BigDecimal turn;

    AngleUnit(final BigDecimal turn) {
        this.turn = turn;
    }

    /// Returns the size of a full turn in this unit.
    ///
    /// @return 360, 2π or 400
    public BigDecimal turn() {
        return this.turn;
    }

    /// Converts an angle from this unit into another.
    ///
    /// @param angle the angle in this unit
    /// @param unit  the target unit
    /// @return the angle in the target unit, with working precision
    public BigDecimal convert(final BigDecimal angle, final AngleUnit unit) {
        if (unit == this) {
            return angle;
        }
        return angle.multiply(unit.turn, DecimalMath.WORK).divide(this.turn, DecimalMath.WORK);
    }
}
