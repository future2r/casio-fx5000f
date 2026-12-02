package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

/// What the calculator keeps while switched off: the settings, the constant memories and the answer
/// memory.
///
/// @param angleUnit the unit of angular measurement
/// @param format    the display format
/// @param constants the ten constant memories K0 to K9
/// @param answer    the answer memory
public record Memory(AngleUnit angleUnit, DisplayFormat format, List<BigDecimal> constants, BigDecimal answer) {

    /// The number of constant memories.
    public static final int CONSTANTS = 10;

    /// The memory of a new calculator: degrees, normal format, all memories 0.
    public static final Memory CLEARED = new Memory(AngleUnit.DEGREES, DisplayFormat.NORM,
            Collections.nCopies(CONSTANTS, BigDecimal.ZERO), BigDecimal.ZERO);

    /// Checks the values and copies the list of constants.
    ///
    /// @throws IllegalArgumentException if there are not ten constants
    public Memory {
        constants = List.copyOf(constants);
        if (constants.size() != CONSTANTS) {
            throw new IllegalArgumentException("Expected " + CONSTANTS + " constants: " + constants);
        }
    }
}
