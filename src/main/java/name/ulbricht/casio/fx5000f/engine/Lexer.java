package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import name.ulbricht.casio.fx5000f.math.DecimalMath;
import name.ulbricht.casio.fx5000f.math.Precision;

/// Combines the steps of a calculation into numbers, operands and operators for the [Evaluator].
/// Memories, variables and other operands are replaced by their values.
final class Lexer {

    /// How a lexeme takes part in a calculation.
    enum Kind {
        /// A number written with digits, or a displayed value taken over.
        NUMBER,
        /// A value such as π, a memory or a variable.
        OPERAND,
        /// An opening parenthesis.
        OPEN,
        /// A closing parenthesis.
        CLOSE,
        /// A binary operator.
        BINARY,
        /// A function written before its argument.
        PREFIX,
        /// A function written after its argument.
        POSTFIX,
        /// A whole exponent written with superscript digits.
        POWER,
        /// The end of a calculation whose result is stored in a constant memory.
        STORE,
        /// The end of a calculation.
        END
    }

    /// An element of a calculation.
    ///
    /// @param kind     how it takes part in the calculation
    /// @param token    the operator, function or parenthesis, else `null`
    /// @param value    the value of a number or operand, the exponent of a power or the number of the memory
    ///                 to store in, else `null`
    /// @param position the index of its first step
    record Lexeme(Kind kind, Token token, BigDecimal value, int position) {
    }

    private final List<Step> steps;
    private final int to;
    private final Evaluator.Context context;
    private int position;

    private Lexer(final List<Step> steps, final int from, final int to, final Evaluator.Context context) {
        this.steps = steps;
        this.position = from;
        this.to = to;
        this.context = context;
    }

    /// Reads a calculation.
    ///
    /// @param steps   the input line
    /// @param from    index of the first step of the calculation
    /// @param to      index after the last step of the calculation
    /// @param context the memories and variables
    /// @return the lexemes; the last one is a [Kind#STORE] or [Kind#END]
    /// @throws CalculationException if a step cannot be part of a calculation, or a value cannot be read
    static List<Lexeme> read(final List<Step> steps, final int from, final int to, final Evaluator.Context context)
            throws CalculationException {
        return new Lexer(steps, from, to, context).run();
    }

    private List<Lexeme> run() throws CalculationException {
        final var lexemes = new ArrayList<Lexeme>();
        while (this.position < this.to) {
            final var lexeme = next();
            lexemes.add(lexeme);
            if (lexeme.kind() == Kind.STORE) {
                return lexemes;
            }
        }
        lexemes.add(new Lexeme(Kind.END, null, null, this.to));
        return lexemes;
    }

    private Lexeme next() throws CalculationException {
        return switch (this.steps.get(this.position)) {
            case Letter _ -> variable();
            case final Literal literal -> new Lexeme(Kind.NUMBER, null, literal.value(), this.position++);
            case final Token token -> token(token);
        };
    }

    private Lexeme token(final Token token) throws CalculationException {
        return switch (token.kind()) {
            case DIGIT, NUMBER_PART -> number();
            case SUPERSCRIPT -> power();
            case OPERAND -> operand(token);
            case STORE -> new Lexeme(Kind.STORE, token,
                    BigDecimal.valueOf(storeIndex(this.steps, this.position, this.to)), this.position);
            case BINARY -> operator(Kind.BINARY, token);
            case POSTFIX -> operator(Kind.POSTFIX, token);
            case PREFIX -> operator(Kind.PREFIX, token);
            case OPEN -> operator(Kind.OPEN, token);
            case CLOSE -> operator(Kind.CLOSE, token);
            default -> throw new CalculationException(ErrorType.SYNTAX, this.position);
        };
    }

    private Lexeme operator(final Kind kind, final Token token) {
        return new Lexeme(kind, token, null, this.position++);
    }

    private Lexeme variable() {
        final var start = this.position;
        this.position = Variables.nameEnd(this.steps, start, this.to);
        return new Lexeme(Kind.OPERAND, null, this.context.variable(Variables.name(this.steps, start)), start);
    }

    private Lexeme number() throws CalculationException {
        final var start = this.position;
        final var reader = new NumberReader(this.steps, start, this.to);
        final var value = reader.read();
        this.position = reader.end();
        return new Lexeme(Kind.NUMBER, null, value, start);
    }

    private Lexeme power() {
        final var start = this.position;
        var exponent = BigDecimal.ZERO;
        while (this.position < this.to && this.steps.get(this.position) instanceof final Token token
                && token.kind() == Token.Kind.SUPERSCRIPT) {
            exponent = exponent.movePointRight(1).add(BigDecimal.valueOf(token.digit()));
            this.position++;
        }
        return new Lexeme(Kind.POWER, null, exponent, start);
    }

    private Lexeme operand(final Token token) throws CalculationException {
        final var start = this.position++;
        final var value = switch (token) {
            case PI -> Precision.internal(DecimalMath.PI);
            case ANS -> this.context.answer();
            case RANDOM -> this.context.random();
            case CONSTANT_MEMORY -> this.context.constant(memoryIndex(this.steps, this.position++, this.to));
            default -> token.constant() != null ? token.constant() : statistic(token, start);
        };
        return new Lexeme(Kind.OPERAND, token, value, start);
    }

    private BigDecimal statistic(final Token token, final int start) throws CalculationException {
        try {
            return this.context.statistic(token);
        } catch (ArithmeticException _) {
            throw new CalculationException(ErrorType.MATH, start);
        }
    }

    /// Reads the number of the constant memory after a `→`, which must be the end of the calculation.
    static int storeIndex(final List<Step> steps, final int store, final int to) throws CalculationException {
        if (store + 1 >= to || steps.get(store + 1) != Token.CONSTANT_MEMORY) {
            throw new CalculationException(ErrorType.SYNTAX, Math.min(store + 1, to));
        }
        final var index = memoryIndex(steps, store + 2, to);
        if (store + 3 < to) {
            throw new CalculationException(ErrorType.SYNTAX, store + 3);
        }
        return index;
    }

    /// Reads the number of a memory, the digit after `K`.
    static int memoryIndex(final List<Step> steps, final int i, final int to) throws CalculationException {
        if (i < to && steps.get(i) instanceof final Token token && token.kind() == Token.Kind.DIGIT) {
            return token.digit();
        }
        throw new CalculationException(ErrorType.SYNTAX, Math.min(i, to));
    }
}
