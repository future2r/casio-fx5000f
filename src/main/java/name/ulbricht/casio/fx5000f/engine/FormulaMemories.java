package name.ulbricht.casio.fx5000f.engine;

import java.util.ArrayList;
import java.util.List;

/// The twelve user formula memories P0 to PB, which share 675 steps, and the one selected in the WRT
/// and PCL modes.
final class FormulaMemories {

    /// The names of the memories, as shown in the WRT and PCL modes.
    private static final String NAMES = "0123456789AB";

    private final List<UserFormula> formulas = new ArrayList<>(Memory.CLEARED.formulas());
    private int selection;

    /// The calculation mode for a formula that is written into a free memory.
    private CalculationMode newMode = CalculationMode.COMP;

    /// Returns the index of the memory with a name, or -1 if there is none.
    static int index(final String name) {
        return name.length() == 1 ? NAMES.indexOf(name.charAt(0)) : -1;
    }

    /// Returns the name of a memory, such as `P0`.
    static String name(final int index) {
        return "P" + NAMES.charAt(index);
    }

    /// Returns the contents of a memory.
    UserFormula get(final int index) {
        return this.formulas.get(index);
    }

    /// Returns the contents of the selected memory.
    UserFormula selected() {
        return this.formulas.get(this.selection);
    }

    /// Returns the index of the selected memory.
    int selection() {
        return this.selection;
    }

    /// Selects a memory; beyond the first or last memory, that one is selected.
    void select(final int index) {
        this.selection = Math.clamp(index, 0, Memory.FORMULAS - 1);
    }

    /// Returns the calculation mode of the selected memory; for a free memory the one its formula will
    /// have.
    CalculationMode mode() {
        return selected().isFree() ? this.newMode : selected().mode();
    }

    /// Sets the calculation mode of the selected memory; for a free memory the one of new formulas.
    void mode(final CalculationMode mode) {
        if (selected().isFree()) {
            this.newMode = mode;
        } else {
            this.formulas.set(this.selection, new UserFormula(mode, selected().steps()));
        }
    }

    /// Sets the calculation mode of new formulas.
    void newMode(final CalculationMode mode) {
        this.newMode = mode;
    }

    /// Stores a formula in the selected memory.
    void store(final List<Step> steps) {
        this.formulas.set(this.selection, formula(steps));
    }

    private UserFormula formula(final List<Step> steps) {
        return steps.isEmpty() ? UserFormula.FREE : new UserFormula(mode(), steps);
    }

    /// Deletes the formula of the selected memory.
    void delete() {
        this.formulas.set(this.selection, UserFormula.FREE);
    }

    /// Deletes all formulas.
    void deleteAll() {
        this.formulas.replaceAll(_ -> UserFormula.FREE);
    }

    /// Returns the number of free steps.
    int freeSteps() {
        return Memory.FORMULA_STEPS - this.formulas.stream().mapToInt(UserFormula::size).sum();
    }

    /// Returns the number of free steps while the formula of the selected memory is being written.
    ///
    /// @param used the number of steps written so far
    int freeSteps(final int used) {
        return freeSteps() + selected().size() - used;
    }

    /// Returns the list of the memories: `P`, a blank and the names, a used memory shown as `_`.
    String list() {
        final var text = new StringBuilder("P ");
        for (var i = 0; i < Memory.FORMULAS; i++) {
            text.append(get(i).isFree() ? NAMES.charAt(i) : '_');
        }
        return text.toString();
    }

    /// Returns all formulas.
    List<UserFormula> all() {
        return List.copyOf(this.formulas);
    }

    /// Returns all formulas while the one of the selected memory is being written.
    ///
    /// @param steps the steps written so far
    List<UserFormula> all(final List<Step> steps) {
        final var all = new ArrayList<>(this.formulas);
        all.set(this.selection, formula(steps));
        return all;
    }

    /// Replaces all formulas.
    void restore(final List<UserFormula> stored) {
        this.formulas.clear();
        this.formulas.addAll(stored);
    }
}
