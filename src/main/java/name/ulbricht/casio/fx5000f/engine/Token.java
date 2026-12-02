package name.ulbricht.casio.fx5000f.engine;

/// The fixed steps of the input line, each with its text on the upper display.
public enum Token implements Step {

    /// Digit 0.
    DIGIT_0("0", Kind.DIGIT),
    /// Digit 1.
    DIGIT_1("1", Kind.DIGIT),
    /// Digit 2.
    DIGIT_2("2", Kind.DIGIT),
    /// Digit 3.
    DIGIT_3("3", Kind.DIGIT),
    /// Digit 4.
    DIGIT_4("4", Kind.DIGIT),
    /// Digit 5.
    DIGIT_5("5", Kind.DIGIT),
    /// Digit 6.
    DIGIT_6("6", Kind.DIGIT),
    /// Digit 7.
    DIGIT_7("7", Kind.DIGIT),
    /// Digit 8.
    DIGIT_8("8", Kind.DIGIT),
    /// Digit 9.
    DIGIT_9("9", Kind.DIGIT),
    /// Decimal point.
    POINT(".", Kind.NUMBER_PART),
    /// Exponent of ten of a number (`EXP` key).
    EXP("E", Kind.NUMBER_PART),
    /// Separator of degrees, minutes and seconds (`°'"` key).
    DMS("°", Kind.NUMBER_PART),

    /// Superscript digit 0, entered with the `xⁿ` key.
    SUPERSCRIPT_0("⁰", Kind.SUPERSCRIPT),
    /// Superscript digit 1.
    SUPERSCRIPT_1("¹", Kind.SUPERSCRIPT),
    /// Superscript digit 2.
    SUPERSCRIPT_2("²", Kind.SUPERSCRIPT),
    /// Superscript digit 3.
    SUPERSCRIPT_3("³", Kind.SUPERSCRIPT),
    /// Superscript digit 4.
    SUPERSCRIPT_4("⁴", Kind.SUPERSCRIPT),
    /// Superscript digit 5.
    SUPERSCRIPT_5("⁵", Kind.SUPERSCRIPT),
    /// Superscript digit 6.
    SUPERSCRIPT_6("⁶", Kind.SUPERSCRIPT),
    /// Superscript digit 7.
    SUPERSCRIPT_7("⁷", Kind.SUPERSCRIPT),
    /// Superscript digit 8.
    SUPERSCRIPT_8("⁸", Kind.SUPERSCRIPT),
    /// Superscript digit 9.
    SUPERSCRIPT_9("⁹", Kind.SUPERSCRIPT),

    /// Addition.
    PLUS("+", Kind.BINARY),
    /// Subtraction.
    MINUS("-", Kind.BINARY),
    /// Multiplication.
    TIMES("×", Kind.BINARY),
    /// Division.
    DIVIDE("/", Kind.BINARY),
    /// Power `x^y`.
    POWER("^", Kind.BINARY),
    /// Root `x ˣ√ y`, the x-th root of y.
    ROOT("ˣ√", Kind.BINARY),

    /// Square.
    SQUARE("²", Kind.POSTFIX),
    /// Reciprocal.
    RECIPROCAL("⁻¹", Kind.POSTFIX),
    /// Factorial.
    FACTORIAL("!", Kind.POSTFIX),
    /// The preceding value is in degrees.
    UNIT_DEGREES("°", Kind.POSTFIX),
    /// The preceding value is in radians.
    UNIT_RADIANS("ʳ", Kind.POSTFIX),
    /// The preceding value is in grads.
    UNIT_GRADS("ᵍ", Kind.POSTFIX),

    /// Negative sign `(−)`.
    NEGATE("-", Kind.PREFIX),
    /// Square root.
    SQRT("√", Kind.PREFIX),
    /// Cube root.
    CBRT("³√", Kind.PREFIX),
    /// Common logarithm.
    LOG("log ", Kind.PREFIX),
    /// Natural logarithm.
    LN("ln ", Kind.PREFIX),
    /// Power of ten.
    TEN_POWER("10^", Kind.PREFIX),
    /// Power of e.
    E_POWER("e^", Kind.PREFIX),
    /// Sine.
    SIN("sin ", Kind.PREFIX),
    /// Cosine.
    COS("cos ", Kind.PREFIX),
    /// Tangent.
    TAN("tan ", Kind.PREFIX),
    /// Arc sine.
    ASIN("sin⁻¹ ", Kind.PREFIX),
    /// Arc cosine.
    ACOS("cos⁻¹ ", Kind.PREFIX),
    /// Arc tangent.
    ATAN("tan⁻¹ ", Kind.PREFIX),
    /// Hyperbolic sine.
    SINH("sinh ", Kind.PREFIX),
    /// Hyperbolic cosine.
    COSH("cosh ", Kind.PREFIX),
    /// Hyperbolic tangent.
    TANH("tanh ", Kind.PREFIX),
    /// Inverse hyperbolic sine.
    ASINH("sinh⁻¹ ", Kind.PREFIX),
    /// Inverse hyperbolic cosine.
    ACOSH("cosh⁻¹ ", Kind.PREFIX),
    /// Inverse hyperbolic tangent.
    ATANH("tanh⁻¹ ", Kind.PREFIX),
    /// Absolute value.
    ABS("Abs ", Kind.PREFIX),

    /// Opening parenthesis.
    OPEN("(", Kind.OPEN),
    /// Closing parenthesis.
    CLOSE(")", Kind.CLOSE),

    /// π.
    PI("π", Kind.OPERAND),
    /// The answer memory.
    ANS("Ans", Kind.OPERAND),
    /// A pseudorandom number from 0.000 to 0.999.
    RANDOM("Ran#", Kind.OPERAND),
    /// A constant memory; followed by its number 0 to 9.
    CONSTANT_MEMORY("K", Kind.OPERAND),

    /// Stores the result of the preceding calculation in the memory that follows.
    STORE("→", Kind.STORE),

    /// Ends a calculation, shows its result and waits for `EXE`.
    COLON(":", Kind.SEPARATOR),
    /// Ends a calculation, shows its result, waits for `EXE` and clears the variables.
    DISPLAY("◢", Kind.SEPARATOR),
    /// Ends a calculation without showing its result and clears the variables.
    CONTINUE("⌟", Kind.SEPARATOR),

    /// Command: degrees as unit of angular measurement.
    DEG("Deg", Kind.COMMAND),
    /// Command: radians as unit of angular measurement.
    RAD("Rad", Kind.COMMAND),
    /// Command: grads as unit of angular measurement.
    GRA("Gra", Kind.COMMAND),
    /// Command: fixed number of decimal places; followed by a digit.
    FIX("Fix ", Kind.COMMAND),
    /// Command: fixed number of significant digits; followed by a digit (0 means 10).
    SCI("Sci ", Kind.COMMAND),
    /// Command: cancels Fix and Sci.
    NORM("Norm", Kind.COMMAND),
    /// Command: rounds the displayed value to the displayed digits.
    RND("Rnd", Kind.COMMAND),
    /// Command: clears all constant memories.
    MCL("Mcl", Kind.COMMAND);

    /// How a token takes part in a calculation.
    public enum Kind {
        /// A digit of a number.
        DIGIT,
        /// Decimal point, exponent or sexagesimal separator within a number.
        NUMBER_PART,
        /// A digit of a superscript exponent.
        SUPERSCRIPT,
        /// A binary operator.
        BINARY,
        /// A function written after its argument.
        POSTFIX,
        /// A function written before its argument.
        PREFIX,
        /// Opening parenthesis.
        OPEN,
        /// Closing parenthesis.
        CLOSE,
        /// A value such as π or a memory.
        OPERAND,
        /// The store arrow.
        STORE,
        /// Separator between calculations.
        SEPARATOR,
        /// A command that changes a setting or a memory.
        COMMAND
    }

    private final String text;
    private final Kind kind;

    Token(final String text, final Kind kind) {
        this.text = text;
        this.kind = kind;
    }

    @Override
    public String text() {
        return this.text;
    }

    /// Returns how the token takes part in a calculation.
    ///
    /// @return the kind
    public Kind kind() {
        return this.kind;
    }

    /// Returns the digit of a digit or superscript token.
    ///
    /// @return the digit 0 to 9
    /// @throws IllegalStateException if the token is no digit
    public int digit() {
        return switch (this.kind) {
            case DIGIT -> ordinal() - DIGIT_0.ordinal();
            case SUPERSCRIPT -> ordinal() - SUPERSCRIPT_0.ordinal();
            default -> throw new IllegalStateException(name() + " is no digit");
        };
    }

    /// Returns the digit token for a digit.
    ///
    /// @param digit 0 to 9
    /// @return the token
    public static Token digit(final int digit) {
        return values()[DIGIT_0.ordinal() + digit];
    }

    /// Returns the superscript token for a digit.
    ///
    /// @param digit 0 to 9
    /// @return the token
    public static Token superscript(final int digit) {
        return values()[SUPERSCRIPT_0.ordinal() + digit];
    }
}
