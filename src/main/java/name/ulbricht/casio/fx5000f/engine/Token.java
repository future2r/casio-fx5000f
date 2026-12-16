package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;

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

    /// Index digit 0 of a variable name, entered with `ALPHA log`.
    INDEX_0("₀", Kind.INDEX),
    /// Index digit 1.
    INDEX_1("₁", Kind.INDEX),
    /// Index digit 2.
    INDEX_2("₂", Kind.INDEX),
    /// Index digit 3.
    INDEX_3("₃", Kind.INDEX),
    /// Index digit 4.
    INDEX_4("₄", Kind.INDEX),
    /// Index digit 5.
    INDEX_5("₅", Kind.INDEX),
    /// Index digit 6.
    INDEX_6("₆", Kind.INDEX),
    /// Index digit 7.
    INDEX_7("₇", Kind.INDEX),
    /// Index digit 8.
    INDEX_8("₈", Kind.INDEX),
    /// Index digit 9.
    INDEX_9("₉", Kind.INDEX),

    /// Addition.
    PLUS("+", Kind.BINARY),
    /// Subtraction.
    MINUS("-", Kind.BINARY),
    /// Multiplication.
    TIMES("×", Kind.BINARY),
    /// Division.
    DIVIDE("/", Kind.BINARY),
    /// Power `x^y`.
    POWER("xʸ", Kind.BINARY),
    /// Root `x ˣ√ y`, the x-th root of y.
    ROOT("ˣ√", Kind.BINARY),

    /// Square.
    SQUARE("²", Kind.POSTFIX),
    /// Reciprocal; its display character U+E000 is the superscript -1 of the dot matrix font.
    RECIPROCAL("", Kind.POSTFIX),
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
    E_POWER("", Kind.PREFIX),
    /// Sine.
    SIN("sin ", Kind.PREFIX),
    /// Cosine.
    COS("cos ", Kind.PREFIX),
    /// Tangent.
    TAN("tan ", Kind.PREFIX),
    /// Arc sine.
    ASIN("sin ", Kind.PREFIX),
    /// Arc cosine.
    ACOS("cos ", Kind.PREFIX),
    /// Arc tangent.
    ATAN("tan ", Kind.PREFIX),
    /// Hyperbolic sine.
    SINH("sinh ", Kind.PREFIX),
    /// Hyperbolic cosine.
    COSH("cosh ", Kind.PREFIX),
    /// Hyperbolic tangent.
    TANH("tanh ", Kind.PREFIX),
    /// Inverse hyperbolic sine.
    ASINH("sinh ", Kind.PREFIX),
    /// Inverse hyperbolic cosine.
    ACOSH("cosh ", Kind.PREFIX),
    /// Inverse hyperbolic tangent.
    ATANH("tanh ", Kind.PREFIX),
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

    /// A blank, entered with `ALPHA FMLA`; it only separates parts of a formula's display.
    SPACE(" ", Kind.SPACE),

    /// Assigns the result of the calculation that follows to the variable before it.
    EQUALS("=", Kind.EQUALS),

    /// Scientific constant: speed of light in vacuum, m/s.
    LIGHT_SPEED("c", "299792458"),
    /// Scientific constant: Planck's constant, J·s.
    PLANCK("h", "6.626176E-34"),
    /// Scientific constant: gravitational constant, N·m²/kg².
    GRAVITATION("G", "6.672E-11"),
    /// Scientific constant: elementary charge, C.
    ELEMENTARY_CHARGE("e", "1.6021892E-19"),
    /// Scientific constant: electron rest mass, kg.
    ELECTRON_MASS("me", "9.109534E-31"),
    /// Scientific constant: atomic mass unit, kg.
    ATOMIC_MASS("u", "1.6605655E-27"),
    /// Scientific constant: Avogadro constant, 1/mol.
    AVOGADRO("Nᴀ", "6.022045E23"),
    /// Scientific constant: Boltzmann constant, J/K.
    BOLTZMANN("k", "1.380662E-23"),
    /// Scientific constant: molar volume of ideal gas at s.t.p., m³/mol.
    MOLAR_VOLUME("Vm", "0.02241383"),
    /// Scientific constant: acceleration of free fall, m/s².
    FREE_FALL("g", "9.80665"),
    /// Scientific constant: molar gas constant, J/(mol·K).
    GAS_CONSTANT("R", "8.31441"),
    /// Scientific constant: permittivity of vacuum, F/m.
    PERMITTIVITY("ε₀", "8.854187818E-12"),
    /// Scientific constant: permeability of vacuum, H/m: 4π×10⁻⁷ with the internal 12 digits (the
    /// manual's table shows 10).
    PERMEABILITY("μ₀", "1.25663706144E-6"),

    /// Statistics: mean of the x-data; U+E002 is x with a bar in the dot matrix font.
    MEAN_X("", Kind.OPERAND),
    /// Statistics: population standard deviation of the x-data.
    POPULATION_DEVIATION_X("xσₙ", Kind.OPERAND),
    /// Statistics: sample standard deviation of the x-data.
    SAMPLE_DEVIATION_X("xσₙ₋₁", Kind.OPERAND),
    /// Statistics: mean of the y-data.
    MEAN_Y("ȳ", Kind.OPERAND),
    /// Statistics: population standard deviation of the y-data.
    POPULATION_DEVIATION_Y("yσₙ", Kind.OPERAND),
    /// Statistics: sample standard deviation of the y-data.
    SAMPLE_DEVIATION_Y("yσₙ₋₁", Kind.OPERAND),
    /// Statistics: constant term A of the regression formula.
    REGRESSION_A("A", Kind.OPERAND),
    /// Statistics: regression coefficient B.
    REGRESSION_B("B", Kind.OPERAND),
    /// Statistics: correlation coefficient r.
    CORRELATION("r", Kind.OPERAND),
    /// Statistics: estimated x for the preceding y; U+E003 is x with a hat in the dot matrix font.
    ESTIMATE_X("", Kind.POSTFIX),
    /// Statistics: estimated y for the preceding x.
    ESTIMATE_Y("ŷ", Kind.POSTFIX),
    /// Statistics: separates the x- and y-datum of a data pair.
    COMMA(",", Kind.DATA),
    /// Statistics: separates a datum from the number of times it occurs.
    SEMICOLON(";", Kind.DATA),

    /// Base-n: hexadecimal digit A.
    HEX_A("A", Kind.HEX_DIGIT),
    /// Base-n: hexadecimal digit B.
    HEX_B("B", Kind.HEX_DIGIT),
    /// Base-n: hexadecimal digit C.
    HEX_C("C", Kind.HEX_DIGIT),
    /// Base-n: hexadecimal digit D.
    HEX_D("D", Kind.HEX_DIGIT),
    /// Base-n: hexadecimal digit E.
    HEX_E("E", Kind.HEX_DIGIT),
    /// Base-n: hexadecimal digit F.
    HEX_F("F", Kind.HEX_DIGIT),
    /// Base-n: the following value is binary.
    BINARY_VALUE("b", Kind.RADIX),
    /// Base-n: the following value is octal.
    OCTAL_VALUE("o", Kind.RADIX),
    /// Base-n: the following value is decimal.
    DECIMAL_VALUE("d", Kind.RADIX),
    /// Base-n: the following value is hexadecimal.
    HEXADECIMAL_VALUE("h", Kind.RADIX),
    /// Base-n: negative value as two's complement.
    NEG("Neg ", Kind.BASE_N),
    /// Base-n: bitwise negation.
    NOT("Not ", Kind.BASE_N),
    /// Base-n: bitwise AND.
    AND(" and ", Kind.BASE_N),
    /// Base-n: bitwise OR.
    OR(" or ", Kind.BASE_N),
    /// Base-n: bitwise exclusive OR.
    XOR(" xor ", Kind.BASE_N),

    /// Statistics, in user formulas: enters the datum before it (`DT` key).
    DATA_INPUT("DT", Kind.DATA_INPUT),
    /// Statistics, in user formulas: deletes the datum before it (`Cl` key).
    DATA_DELETE("Cl", Kind.DATA_INPUT),

    /// Quotation mark: encloses a message.
    QUOTE("\"", Kind.TEXT),
    /// Opening bracket, for messages.
    OPEN_BRACKET("[", Kind.TEXT),
    /// Closing bracket, for messages.
    CLOSE_BRACKET("]", Kind.TEXT),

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
    /// Command: clears the statistical memories K1 to K6.
    SCL("Scl", Kind.COMMAND),
    /// Command, Base-n: binary number system.
    BIN("Bin", Kind.COMMAND),
    /// Command, Base-n: octal number system.
    OCT("Oct", Kind.COMMAND),
    /// Command, Base-n: decimal number system.
    DEC("Dec", Kind.COMMAND),
    /// Command, Base-n: hexadecimal number system.
    HEX("Hex", Kind.COMMAND),
    /// Command: carries out the user formula whose memory name (0 to 9, A, B) follows.
    PROG("Prog ", Kind.COMMAND),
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
        /// An index digit of a variable name.
        INDEX,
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
        /// The equals sign of an assignment.
        EQUALS,
        /// A blank.
        SPACE,
        /// Separator of statistical data.
        DATA,
        /// Enters or deletes the statistical datum before it and ends the statement.
        DATA_INPUT,
        /// A character for messages.
        TEXT,
        /// A hexadecimal digit A to F.
        HEX_DIGIT,
        /// The number system of the following value in the Base-n mode.
        RADIX,
        /// An operator of the Base-n mode.
        BASE_N,
        /// The store arrow.
        STORE,
        /// Separator between calculations.
        SEPARATOR,
        /// A command that changes a setting or a memory.
        COMMAND
    }

    private final String text;
    private final Kind kind;
    private final BigDecimal value;

    Token(final String text, final Kind kind) {
        this.text = text;
        this.kind = kind;
        this.value = null;
    }

    /// Creates a scientific constant.
    Token(final String text, final String value) {
        this.text = text;
        this.kind = Kind.OPERAND;
        this.value = new BigDecimal(value);
    }

    /// Returns the value of a scientific constant.
    ///
    /// @return the value, or `null` if the token is no scientific constant
    public BigDecimal constant() {
        return this.value;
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

    /// Returns the digit of a digit, superscript or index token.
    ///
    /// @return the digit 0 to 9
    /// @throws IllegalStateException if the token is no digit
    public int digit() {
        return switch (this.kind) {
            case DIGIT -> ordinal() - DIGIT_0.ordinal();
            case SUPERSCRIPT -> ordinal() - SUPERSCRIPT_0.ordinal();
            case INDEX -> ordinal() - INDEX_0.ordinal();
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

    /// Returns the index token for a digit.
    ///
    /// @param digit 0 to 9
    /// @return the token
    public static Token index(final int digit) {
        return values()[INDEX_0.ordinal() + digit];
    }

    /// Returns the superscript token for a digit.
    ///
    /// @param digit 0 to 9
    /// @return the token
    public static Token superscript(final int digit) {
        return values()[SUPERSCRIPT_0.ordinal() + digit];
    }
}
