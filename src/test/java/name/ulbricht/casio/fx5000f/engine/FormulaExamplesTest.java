package name.ulbricht.casio.fx5000f.engine;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Stream;

import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

/// The worked examples of all 128 built-in formulas from chapter 6 of the owner's manual, read from
/// `formula-examples.txt`: per formula a line `# <number>`, then one line per display of the manual,
/// `keys | upper line | label | lower line | Disp`. A `-` in the display columns means that the manual
/// shows no display for this step.
class FormulaExamplesTest {

    /// The example of a formula.
    private record Example(String number, List<Line> lines) {
    }

    /// One step of an example.
    private record Line(String keys, String upper, String label, String lower, boolean disp) {

        static Line parse(final String text) {
            final var columns = (text + " ").split("\\|", -1);
            return new Line(columns[0].strip(), columns[1].strip(), columns[2].strip(), columns[3].strip(),
                    columns.length > 4 && columns[4].strip().equals("Disp"));
        }
    }

    @TestFactory
    Stream<DynamicTest> manualExamples() throws IOException {
        return readExamples().stream()
                .map(example -> DynamicTest.dynamicTest("Formula " + example.number(), () -> run(example.lines())));
    }

    private static List<Example> readExamples() throws IOException {
        final var examples = new ArrayList<Example>();
        try (var in = FormulaExamplesTest.class.getResourceAsStream("formula-examples.txt")) {
            assertNotNull(in, "formula-examples.txt");
            final var reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
            for (final var text : reader.lines().toList()) {
                if (text.startsWith("#")) {
                    examples.add(new Example(text.substring(1).strip(), new ArrayList<>()));
                } else if (!text.isBlank()) {
                    examples.getLast().lines().add(Line.parse(text));
                }
            }
        }
        return examples;
    }

    private static void run(final List<Line> lines) {
        final var calculator = new Calculator(new Random(1));
        for (final var line : lines) {
            Keys.press(calculator, line.keys());
            if (line.upper().equals("-")) {
                continue;
            }
            final var printed = ProgramParser.normalize(line.upper());
            final var expectedUpper = printed.endsWith("_") ? printed.substring(0, printed.length() - 1) : printed;
            final var lower = String.valueOf(calculator.lower());
            assertAll(line.keys(),
                () -> assertEquals(expectedUpper, CalculatorTestSupport.visibleUpper(calculator), "upper"),
                () -> assertEquals(line.label(), calculator.label().strip(), "label"),
                () -> assertEquals(nearly(line.lower(), lower) ? lower : line.lower(), lower, "lower"),
                () -> assertEquals(line.disp(), calculator.indicators().contains(Indicator.DISP), "Disp"));
        }
    }

    /// Tells whether two displayed numbers differ by at most one in their last digit, the precision
    /// the owner's manual states for results ("±1 at the 10th digit").
    private static boolean nearly(final String expected, final String actual) {
        final var a = expected.split("\\^");
        final var b = actual.split("\\^");
        if (a.length != b.length || (a.length == 2 && !a[1].equals(b[1]))) {
            return false;
        }
        try {
            final var x = new BigDecimal(a[0].replaceAll("\\.$", ""));
            final var y = new BigDecimal(b[0].replaceAll("\\.$", ""));
            final var unit = BigDecimal.ONE.movePointLeft(x.scale());
            return x.scale() == y.scale() && x.subtract(y).abs().compareTo(unit) <= 0;
        } catch (final NumberFormatException e) {
            return false;
        }
    }
}
