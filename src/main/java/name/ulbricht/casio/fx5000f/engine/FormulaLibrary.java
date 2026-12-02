package name.ulbricht.casio.fx5000f.engine;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/// The 128 built-in formulas, read from the resource `formulas.txt`.
///
/// The resource holds one block per formula: a title line `# <number> <title>` (`#*` for a formula
/// whose parts are executed in a cycle), then per part a line `@ <display>`, optionally a line
/// `? <variables>` with the prompted variables separated by spaces, and optionally a line
/// `= <program>` if the program differs from the display. Formulas are written as described in
/// [ProgramParser].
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
            return parse(reader.lines().toList());
        } catch (final IOException e) {
            throw new UncheckedIOException("Cannot read formulas.txt", e);
        }
    }

    /// Parses the lines of the formula resource.
    static List<BuiltInFormula> parse(final List<String> lines) {
        final var formulas = new ArrayList<BuiltInFormula>();
        String title = null;
        var number = 0;
        var cyclic = false;
        List<BuiltInFormula.Part> parts = null;
        String display = null;
        String inputs = "";
        String program = null;
        for (final var line : lines) {
            if (line.isBlank()) {
                continue;
            }
            final var content = line.substring(Math.min(2, line.length())).strip();
            switch (line.charAt(0)) {
                case '#' -> {
                    if (parts != null) {
                        parts.add(part(display, inputs, program));
                        formulas.add(new BuiltInFormula(number, title, parts, cyclic));
                    }
                    cyclic = line.startsWith("#*");
                    final var header = line.substring(cyclic ? 2 : 1).strip();
                    final var space = header.indexOf(' ');
                    number = Integer.parseInt(header.substring(0, space));
                    title = header.substring(space + 1);
                    parts = new ArrayList<>();
                    display = null;
                }
                case '@' -> {
                    if (display != null) {
                        parts.add(part(display, inputs, program));
                    }
                    display = content;
                    inputs = "";
                    program = null;
                }
                case '?' -> inputs = content;
                case '=' -> program = content;
                default -> throw new IllegalArgumentException("Unexpected line in formulas.txt: " + line);
            }
        }
        if (parts != null) {
            parts.add(part(display, inputs, program));
            formulas.add(new BuiltInFormula(number, title, parts, cyclic));
        }
        for (var i = 0; i < formulas.size(); i++) {
            if (formulas.get(i).number() != i + 1) {
                throw new IllegalStateException("Formula " + (i + 1) + " missing or out of order");
            }
        }
        return List.copyOf(formulas);
    }

    private static BuiltInFormula.Part part(final String display, final String inputs, final String program) {
        final var shown = ProgramParser.parse(display);
        final var names = inputs.isBlank() ? List.<String>of() : Arrays.asList(inputs.split(" "));
        return new BuiltInFormula.Part(shown, names, program == null ? shown : ProgramParser.parse(program));
    }
}
