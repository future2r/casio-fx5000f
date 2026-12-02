package name.ulbricht.casio.fx5000f.engine;

import java.util.List;

/// One of the 128 built-in formulas.
///
/// A formula consists of one or more parts. Each part shows its formula on the upper display,
/// prompts for its variables in a fixed order and then carries out its program, a series of
/// assignments separated by `:` whose results are shown one after another.
///
/// @param number the number, 1 to 128
/// @param title  the title from the owner's manual
/// @param parts  the parts, executed in turn
/// @param cyclic whether the first part follows the last one
public record BuiltInFormula(int number, String title, List<Part> parts, boolean cyclic) {

    /// A part of a formula.
    ///
    /// @param display the formula shown on the upper display
    /// @param inputs  the variables prompted at the start of the part, in order
    /// @param program the assignments carried out
    public record Part(List<Step> display, List<String> inputs, List<Step> program) {

        /// Copies the lists.
        public Part {
            display = List.copyOf(display);
            inputs = List.copyOf(inputs);
            program = List.copyOf(program);
        }
    }

    /// Copies the list of parts.
    ///
    /// @throws IllegalArgumentException if there is no part
    public BuiltInFormula {
        parts = List.copyOf(parts);
        if (parts.isEmpty()) {
            throw new IllegalArgumentException("Formula " + number + " has no part");
        }
    }
}
