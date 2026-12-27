package name.ulbricht.casio.fx5000f.engine;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/// Finds the variables in the steps of a calculation: their names, those it reads and the one its result
/// is assigned to with `name=…` or `…→name`.
final class Variables {

    /// Calculates the part of a statement without the variable the result is assigned to.
    @FunctionalInterface
    interface Expression {

        /// Evaluates the steps of a range.
        Evaluator.Result evaluate(int from, int to) throws CalculationException;
    }

    private Variables() {
    }

    /// Returns the name of the variable starting at a letter: the letter and its indices.
    static String name(final List<Step> steps, final int start) {
        return InputLine.text(steps.subList(start, nameEnd(steps, start, steps.size())));
    }

    /// Returns the index after the name of the variable starting at a letter: index digits and index
    /// letters belong to the name.
    static int nameEnd(final List<Step> steps, final int start, final int to) {
        var end = start + 1;
        while (end < to && isIndex(steps.get(end))) {
            end++;
        }
        return end;
    }

    private static boolean isIndex(final Step step) {
        return switch (step) {
            case final Token token -> token.kind() == Token.Kind.INDEX;
            case final Letter letter -> letter.symbol().length() == 1
                    && Characters.isIndex(letter.symbol().charAt(0));
            case Literal _ -> false;
        };
    }

    /// Evaluates a calculation that may assign its result to a variable.
    ///
    /// @param steps      the input line
    /// @param from       index of the first step of the calculation
    /// @param to         index after the last step of the calculation
    /// @param expression evaluates the calculation without the variable
    /// @return the result with the variable
    /// @throws CalculationException if the calculation fails or names two variables for its result
    static Evaluator.Result assign(final List<Step> steps, final int from, final int to, final Expression expression)
            throws CalculationException {
        final var start = expressionStart(steps, from, to);
        final var assignedBefore = start != from;
        final var store = storeToVariable(steps, start, to);
        if (store < 0) {
            final var result = expression.evaluate(start, to);
            return assignedBefore ? result.assignedTo(name(steps, from)) : result;
        }
        if (assignedBefore) {
            // a calculation has only one variable for its result
            throw new CalculationException(ErrorType.SYNTAX, store);
        }
        final var result = expression.evaluate(start, store);
        if (result.isStored()) {
            // nor is it stored in a constant memory as well
            throw new CalculationException(ErrorType.SYNTAX, store);
        }
        return result.assignedTo(name(steps, store + 1));
    }

    /// Returns the index of the expression of a calculation: after `name=` if it starts with an
    /// assignment, else `from`.
    private static int expressionStart(final List<Step> steps, final int from, final int to) {
        if (from < to && steps.get(from) instanceof Letter) {
            final var end = nameEnd(steps, from, to);
            if (end < to && steps.get(end) == Token.EQUALS) {
                return end + 1;
            }
        }
        return from;
    }

    /// Returns the index of a `→` that stores the result in a variable at the end of a calculation,
    /// or -1.
    private static int storeToVariable(final List<Step> steps, final int from, final int to) {
        for (var i = from; i < to - 1; i++) {
            if (steps.get(i) == Token.STORE && steps.get(i + 1) instanceof Letter && nameEnd(steps, i + 1, to) == to) {
                return i;
            }
        }
        return -1;
    }

    /// Returns the variables a calculation reads, in the order of their first appearance; the
    /// variable an assignment writes is not included unless the expression reads it.
    ///
    /// @param steps the input line
    /// @param from  index of the first step of the calculation
    /// @param to    index after the last step of the calculation
    /// @return the names of the variables
    static List<String> read(final List<Step> steps, final int from, final int to) {
        final var names = new ArrayList<String>();
        var i = expressionStart(steps, from, to);
        final var store = storeToVariable(steps, i, to);
        final var end = store < 0 ? to : store;
        while (i < end) {
            if (steps.get(i) instanceof Letter) {
                final var name = name(steps, i);
                if (!names.contains(name)) {
                    names.add(name);
                }
                i = nameEnd(steps, i, to);
            } else {
                i++;
            }
        }
        return names;
    }

    /// Returns the index of the first variable that exceeds a number of different variables, whether read
    /// or assigned, or -1. Letters within quotation marks are no variables.
    static int excess(final List<Step> steps, final int from, final int to, final int limit) {
        final var names = new HashSet<String>();
        var quoted = false;
        var i = from;
        while (i < to) {
            if (!quoted && steps.get(i) instanceof Letter) {
                names.add(name(steps, i));
                if (names.size() > limit) {
                    return i;
                }
                i = nameEnd(steps, i, to);
            } else {
                quoted ^= steps.get(i) == Token.QUOTE;
                i++;
            }
        }
        return -1;
    }
}
