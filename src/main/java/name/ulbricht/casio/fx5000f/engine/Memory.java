package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/// What the calculator keeps while switched off: the settings, the constant memories, the answer
/// memory, the variables and the user formulas.
///
/// @param angleUnit the unit of angular measurement
/// @param format    the display format
/// @param mode      the calculation mode
/// @param radix     the standard number system of the Base-n mode
/// @param constants the ten constant memories K0 to K9
/// @param answer    the answer memory
/// @param variables the values of the variables, by name
/// @param formulas  the twelve user formula memories P0 to PB; an empty list is a free memory
public record Memory(AngleUnit angleUnit, DisplayFormat format, CalculationMode mode, Radix radix,
        List<BigDecimal> constants, BigDecimal answer, Map<String, BigDecimal> variables, List<List<Step>> formulas) {

    /// The number of constant memories.
    public static final int CONSTANTS = 10;

    /// The number of user formula memories.
    public static final int FORMULAS = 12;

    /// The number of formula steps of all user formulas together.
    public static final int FORMULA_STEPS = 675;

    /// The memory of a new calculator: degrees, normal format, COMP mode, decimal, all memories 0 or
    /// empty.
    public static final Memory CLEARED = new Memory(AngleUnit.DEGREES, DisplayFormat.NORM, CalculationMode.COMP,
            Radix.DECIMAL, Collections.nCopies(CONSTANTS, BigDecimal.ZERO), BigDecimal.ZERO, Map.of(),
            Collections.nCopies(FORMULAS, List.of()));

    /// Checks the values and copies the collections.
    ///
    /// @throws IllegalArgumentException if there are not ten constants or twelve formula memories, or
    ///                                  the formulas have more steps than the memory holds
    public Memory {
        constants = List.copyOf(constants);
        variables = Map.copyOf(variables);
        formulas = formulas.stream().<List<Step>>map(List::copyOf).toList();
        if (constants.size() != CONSTANTS) {
            throw new IllegalArgumentException("Expected " + CONSTANTS + " constants: " + constants);
        }
        if (formulas.size() != FORMULAS) {
            throw new IllegalArgumentException("Expected " + FORMULAS + " formula memories: " + formulas.size());
        }
        if (formulas.stream().mapToInt(List::size).sum() > FORMULA_STEPS) {
            throw new IllegalArgumentException("User formulas exceed " + FORMULA_STEPS + " steps");
        }
    }
}
