package name.ulbricht.casio.fx5000f.engine;

import java.util.List;

/// A formula in a user formula memory.
///
/// @param mode  the calculation mode it is written for and carried out in
/// @param steps the steps; an empty list is a free memory
public record UserFormula(CalculationMode mode, List<Step> steps) {

    /// The contents of a free memory.
    public static final UserFormula FREE = new UserFormula(CalculationMode.COMP, List.of());

    /// Copies the steps.
    public UserFormula {
        steps = List.copyOf(steps);
    }

    /// Tells whether the memory is free.
    ///
    /// @return `true` if there are no steps
    public boolean isFree() {
        return this.steps.isEmpty();
    }

    /// Returns the number of steps.
    ///
    /// @return the number of steps
    public int size() {
        return this.steps.size();
    }
}
