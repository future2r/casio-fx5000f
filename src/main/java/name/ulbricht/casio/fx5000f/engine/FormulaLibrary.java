package name.ulbricht.casio.fx5000f.engine;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/// The 128 built-in formulas, read from the resource `formulas.txt`.
///
/// The resource holds one block per formula: a title line `# <number> <title>` (`#*` for a formula
/// whose parts are executed in a cycle; the title is for the reader only), then per part a line
/// `@ <display>`, optionally a line `? <variables>` with the prompted variables separated by spaces,
/// and optionally a line `= <program>` if the program differs from the display. Formulas are written as
/// described in [ProgramParser].
public final class FormulaLibrary {

    /// The number of built-in formulas.
    public static final int SIZE = 128;

    private static final List<BuiltInFormula> FORMULAS = load();

    private FormulaLibrary() {
    }

    /// Returns a built-in formula.
    ///
    /// @param number 1 to 128
    /// @return the formula
    /// @throws IndexOutOfBoundsException if there is no formula with this number
    public static BuiltInFormula formula(final int number) {
        return FORMULAS.get(number - 1);
    }

    /// Returns all built-in formulas.
    ///
    /// @return the formulas, ordered by number
    public static List<BuiltInFormula> formulas() {
        return FORMULAS;
    }

    private static List<BuiltInFormula> load() {
        try (var in = FormulaLibrary.class.getResourceAsStream("formulas.txt")) {
            if (in == null) {
                throw new IllegalStateException("Missing resource formulas.txt");
            }
            final var reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
            return read(reader.lines().toList());
        } catch (final IOException e) {
            throw new UncheckedIOException("Cannot read formulas.txt", e);
        }
    }

    /// Reads the formulas from the lines of the resource.
    private static List<BuiltInFormula> read(final List<String> lines) {
        final var reader = new ResourceReader();
        lines.stream().filter(line -> !line.isBlank()).forEach(reader::line);
        reader.endFormula();
        final var formulas = List.copyOf(reader.formulas);
        for (var i = 0; i < formulas.size(); i++) {
            if (formulas.get(i).number() != i + 1) {
                throw new IllegalStateException("Formula " + (i + 1) + " missing or out of order");
            }
        }
        return formulas;
    }

    /// Collects the formulas line by line. The last part and the last formula are complete only when the
    /// next one begins.
    private static final class ResourceReader {

        private final List<BuiltInFormula> formulas = new ArrayList<>();

        private int number;
        private boolean cyclic;
        private final List<BuiltInFormula.Part> parts = new ArrayList<>();

        /// The display of the current part, or `null` before the first part of a formula.
        private String display;
        private String inputs;
        /// The program of the current part, or `null` if it is the display.
        private String program;

        void line(final String line) {
            final var content = line.substring(Math.min(2, line.length())).strip();
            switch (line.charAt(0)) {
                case '#' -> {
                    endFormula();
                    beginFormula(line);
                }
                case '@' -> {
                    endPart();
                    beginPart(content);
                }
                case '?' -> this.inputs = content;
                case '=' -> this.program = content;
                default -> throw new IllegalArgumentException("Unexpected line in formulas.txt: " + line);
            }
        }

        private void beginFormula(final String title) {
            this.cyclic = title.startsWith("#*");
            final var header = title.substring(this.cyclic ? 2 : 1).strip();
            this.number = Integer.parseInt(header.substring(0, header.indexOf(' ')));
        }

        void endFormula() {
            if (this.number > 0) {
                endPart();
                this.formulas.add(new BuiltInFormula(this.number, this.parts, this.cyclic));
                this.parts.clear();
            }
        }

        private void beginPart(final String text) {
            this.display = text;
            this.inputs = "";
            this.program = null;
        }

        private void endPart() {
            if (this.display != null) {
                final var shown = ProgramParser.parse(this.display);
                final var names = this.inputs.isBlank() ? List.<String>of() : List.of(this.inputs.split(" "));
                this.parts.add(new BuiltInFormula.Part(shown, names,
                        this.program == null ? shown : ProgramParser.parse(this.program)));
                this.display = null;
            }
        }
    }
}
