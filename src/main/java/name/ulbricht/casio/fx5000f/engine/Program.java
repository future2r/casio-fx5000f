package name.ulbricht.casio.fx5000f.engine;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/// A formula being carried out: the input line, a user formula or a built-in formula of one or more
/// parts. It runs from stop to stop: at each prompt for a variable, each displayed intermediate result
/// and the end.
///
/// A statement may start with a message in quotation marks, which is shown instead of the formula when
/// the program stops after it. In user formulas of the SD and LR modes, `DT` and `Cl` end a statement.
final class Program {

    /// The number of different variables a formula can have, or a section of it between two separators
    /// that clear the variables. The manual names both 16 and 17.
    private static final int MAX_VARIABLES = 16;

    /// Why a program stopped.
    enum Stop {
        /// The value of a variable is needed.
        PROMPT,
        /// An intermediate result is shown.
        PAUSE,
        /// The program has ended.
        END
    }

    private final List<BuiltInFormula.Part> parts;
    private final boolean builtIn;
    private final boolean cyclic;

    private int part;
    private int statement;
    /// The first step after the last separator that cleared the variables.
    private int section;
    private boolean prepared;
    private final List<String> pending = new ArrayList<>();
    private final Set<String> known = new HashSet<>();
    private List<Step> display = List.of();
    private boolean message;
    private Processor.Outcome outcome;

    private Program(final List<BuiltInFormula.Part> parts, final boolean builtIn, final boolean cyclic) {
        this.parts = parts;
        this.builtIn = builtIn;
        this.cyclic = cyclic;
    }

    /// Creates the program of an input line or a user formula.
    static Program of(final List<Step> steps) {
        return new Program(List.of(new BuiltInFormula.Part(steps, List.of(), steps)), false, false);
    }

    /// Creates the program of a built-in formula.
    static Program of(final BuiltInFormula formula) {
        return new Program(formula.parts(), true, formula.cyclic());
    }

    /// Returns the same program before its first statement.
    Program restarted() {
        return new Program(this.parts, this.builtIn, this.cyclic);
    }

    /// Tells whether this is a built-in formula.
    boolean builtIn() {
        return this.builtIn;
    }

    /// Returns the formula to show for the statement carried out last, or its message.
    List<Step> display() {
        return this.display;
    }

    /// Tells whether [#display()] is a message.
    boolean message() {
        return this.message;
    }

    /// Returns the result of the statement carried out last.
    Processor.Outcome outcome() {
        return this.outcome;
    }

    /// Returns the variable whose value is needed.
    String variable() {
        return this.pending.getFirst();
    }

    /// Notes that the value of the variable asked for is known.
    void answered() {
        this.known.add(this.pending.removeFirst());
    }

    /// Carries out the program up to the next stop.
    ///
    /// @param processor carries out the statements
    /// @return the reason of the stop
    /// @throws CalculationException if a statement fails
    Stop run(final Processor processor) throws CalculationException {
        Stop stop = null;
        while (stop == null) {
            final var current = this.parts.get(this.part);
            final var steps = current.program();
            this.display = current.display();
            this.message = false;
            final var to = statementEnd(steps, this.statement);
            final var start = messageEnd(steps, this.statement, to);
            if (!this.prepared) {
                prepare(current, start, to);
            }
            if (!this.pending.isEmpty()) {
                return Stop.PROMPT;
            }
            carryOut(processor, steps, start, to);
            stop = advance(steps, to);
        }
        return stop;
    }

    /// Carries out the current statement.
    ///
    /// @param start index of the first step after its message
    private void carryOut(final Processor processor, final List<Step> steps, final int start, final int to)
            throws CalculationException {
        final var hasMessage = start > this.statement;
        this.outcome = hasMessage && start == to ? processor.redisplay(this.statement)
                : processor.statement(steps, start, to);
        if (hasMessage) {
            this.display = List.copyOf(steps.subList(this.statement + 1, start - 1));
            this.message = true;
        }
        if (this.outcome.variable() != null) {
            this.known.add(this.outcome.variable());
        }
        this.prepared = false;
    }

    /// Moves on to the next statement.
    ///
    /// @param end index after the last step of the current statement
    /// @return the reason to stop before the next statement, or `null` to carry it out at once
    private Stop advance(final List<Step> steps, final int end) {
        if (end == steps.size()) {
            return advancePart();
        }
        final var separator = steps.get(end);
        if (!isSeparator(separator)) {
            // DT and Cl need no separator after them
            this.statement = end;
            return null;
        }
        this.statement = end + 1;
        if (separator != Token.COLON) {
            this.known.clear();
            this.section = this.statement;
        }
        return separator == Token.CONTINUE ? null : Stop.PAUSE;
    }

    /// Moves on to the next part of a built-in formula.
    private Stop advancePart() {
        final var last = this.part + 1 == this.parts.size();
        if (last && !this.cyclic) {
            return Stop.END;
        }
        this.part = last ? 0 : this.part + 1;
        this.statement = 0;
        return Stop.PAUSE;
    }

    /// Finds the variables to ask for before a statement.
    private void prepare(final BuiltInFormula.Part current, final int from, final int to)
            throws CalculationException {
        this.prepared = true;
        this.pending.clear();
        if (this.builtIn) {
            if (this.statement == 0) {
                this.pending.addAll(current.inputs());
            }
            return;
        }
        final var excess = Variables.excess(current.program(), this.section, to, MAX_VARIABLES);
        if (excess >= 0) {
            throw new CalculationException(ErrorType.MEMORY, excess);
        }
        Variables.read(current.program(), from, to).stream()
                .filter(name -> !this.known.contains(name)).forEach(this.pending::add);
    }

    /// Returns the index of the separator that ends a statement, the index after the `DT` or `Cl` that
    /// ends it, or the end of the program. Within quotation marks, separators are characters.
    private static int statementEnd(final List<Step> steps, final int from) {
        var quoted = false;
        for (var i = from; i < steps.size(); i++) {
            final var step = steps.get(i);
            if (step == Token.QUOTE) {
                quoted = !quoted;
            } else if (!quoted && isSeparator(step)) {
                return i;
            } else if (!quoted && step instanceof final Token token && token.kind() == Token.Kind.DATA_INPUT) {
                return i + 1;
            }
        }
        return steps.size();
    }

    private static boolean isSeparator(final Step step) {
        return step instanceof final Token token && token.kind() == Token.Kind.SEPARATOR;
    }

    /// Returns the index after the message at the beginning of a statement; `from` if there is none.
    private static int messageEnd(final List<Step> steps, final int from, final int to) throws CalculationException {
        if (from == to || steps.get(from) != Token.QUOTE) {
            return from;
        }
        final var length = steps.subList(from + 1, to).indexOf(Token.QUOTE);
        if (length < 0) {
            throw new CalculationException(ErrorType.SYNTAX, to);
        }
        return from + length + 2;
    }
}
