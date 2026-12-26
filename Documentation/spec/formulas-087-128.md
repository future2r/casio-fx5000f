# CASIO fx-1000F/fx-5000F Formula Library, formulas 87-128

Conventions: `D` = the small boxed "D" indicator (angle unit degree) printed above the right end of the
lower line (above the last digit of the number). `Disp` = the boxed "Disp" indicator printed in the middle
of the box between the two lines. `→` = arrow at the right end of the upper line (formula continues to the
right). `◀` = small triangle at the left end of the lower line. In the dot-matrix font the letter V looks
like a U with a pointed bottom; it is written V here. Function keywords that the display prints as a bold single
token (e.g. log, cos⁻¹, the e of e^x, the power key xʸ) are written in braces: `{log}`, `{cos⁻¹}`, `{e}`, `{xʸ}`.
The dot-matrix variable x looks like a Greek χ; it is written x. The multiplication sign is printed like a capital
X; it is written ×. Index digits after a variable letter (R1, Z0, V2 ...) are printed as small digits; they are
written as ordinary digits. A slashed zero is written 0.

## 87. Composite Reactance in LC Series Circuit (printed p. 168)
- Formula: X = 2πfL − 1/(2πfC)   (= ωL − 1/(ωC) = X_L − X_c)   (f, L, C > 0)
- Variables: f is frequency, L is inductance, C is electric capacity
- Purpose: This equation is used to determine the reactance of an LC series circuit of frequency f when the inductance and electric capacity are known.
- Example: Determine the reactance for an LC series circuit with inductance of L = 0.2 H and electric capacity of C = 70μF (70×10^-6 F), for a frequency of f = 50Hz.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 87 [FMLA]` | `X=2πfL-1/2πfC` | `f? \| 0.` | D above number; the final C appears underlined (probably cursor/underscore at last column). (Recall composite reactance in LC series circuit.) |
| `50 [EXE]` | `X=2πfL-1/2πfC` | `L? \| 0.` | D above number; final C underlined. (Enter value for f.) |
| `0.2 [EXE]` | `X=2πfL-1/2πfC` | `C? \| 0.` | D above number; final C underlined. (Enter value for L.) |
| `70 [EXP] [(-)] 6 [EXE]` | `X=2πfL-1/2πfC` | `X= \| 17.35901219` | D above number; final C underlined. (Enter value for C.) |

- Remarks: none.

## 88. Impedance in LRC Series Circuit (printed p. 169)
- Formula: Z = sqrt(R^2 + (2πfL − 1/(2πfC))^2)   (= sqrt(R^2 + (ωL − 1/(ωC))))   (R, f, L, C > 0)   [the parenthesized alternative is printed without the exponent 2 on (ωL − 1/(ωC)), transcribed as printed]
- Variables: R is resistance, f is frequency, L is inductance, C is electric capacity
- Purpose: This equation is used to determine the impedance of an LRC series circuit of frequency f when the resistance, inductance, and electric capacity are known.
- Example: Determine the impedance for an LRC series circuit with resistance of R = 2 ohms, inductance of L = 0.08H, and electric capacity of C = 30μF (30×10^-6 F), for a frequency of f = 60Hz.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 88 [FMLA]` | `Z=√(R²+(2πfL-1` | `R? \| 0.` | D above number; → at right end of upper line. (Recall impedance in LRC series circuit.) |
| `2 [EXE]` | `Z=√(R²+(2πfL-1` | `f? \| 0.` | D; →. (Enter value for R.) |
| `60 [EXE]` | `Z=√(R²+(2πfL-1` | `L? \| 0.` | D; →. (Enter value for f.) |
| `0.08 [EXE]` | `Z=√(R²+(2πfL-1` | `C? \| 0.` | D; →. (Enter value for L.) |
| `30 [EXP] [(-)] 6 [EXE]` | `Z=√(R²+(2πfL-1` | `Z= \| 58.29444204` | D; →. (Enter value for C.) |

- Remarks: none.

## 89. Impedance in LRC Parallel Circuit (printed p. 170)
- Formula: Z = 1 / sqrt((1/R)^2 + (2πfC − 1/(2πfL))^2)   (R, f, C, L > 0)
- Variables: R is resistance, f is frequency, L is inductance, C is electric capacity
- Purpose: This equation is used to determine the impedance of an LRC parallel circuit of frequency f when the resistance, inductance, and electric capacity are known.
- Example: Determine the impedance for an LRC parallel circuit with resistance of R = 7 ohms, inductance of L = 0.05H, and electric capacity of C = 9μF (9×10^-6 F), for a frequency of f = 60Hz.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 89 [FMLA]` | `Z=1/√((1/R)²+(` | `R? \| 0.` | D above number; → at right end of upper line. (Recall impedance in LRC parallel circuit.) |
| `7 [EXE]` | `Z=1/√((1/R)²+(` | `f? \| 0.` | D; →. (Enter value for R.) |
| `60 [EXE]` | `Z=1/√((1/R)²+(` | `C? \| 0.` | D; →. (Enter value for f.) |
| `9 [EXP] [(-)] 6 [EXE]` | `Z=1/√((1/R)²+(` | `L? \| 0.` | D; →. (Enter value for C.) |
| `0.05 [EXE]` | `Z=1/√((1/R)²+(` | `Z= \| 6.611918534` | D; →. (Enter value for L.) |

- Remarks: Prompt order is R, f, C, L.

## 90. Series Resonance Circuit (printed p. 171)
- Formula: Z_R = R,  Z_x = 2πfL − 1/(2πfC)   (R, f, L, C, Z > 0)
- Variables: R is resistance, f is frequency, L is inductance, C is electrostatic capacity, Z is impedance
- Purpose: This equation is used to determine the impedance and the impedance of a series resonance circuit when the resistance, inductance, electrostatic capacity and frequency are known.
- Example: Determine impedance Z_R and Z_x for resistance R = 1 ohm, electrostatic capacity C = 15μF (15×10^-6 F), coil inductance L = 30mH (30×10^-3 H), and frequency f = 350Hz.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 90 [FMLA]` | `ZR=R` | `R? \| 0.` | D above number. (Recall series resonance circuit.) |
| `1 [EXE]` | `ZR=R` | `ZR= \| 1.` | Disp in middle; D above number; ◀ at left of lower line. (Enter value for R.) |
| `[EXE]` | `Zx=2πfL-1/2πfC` | `f? \| 0.` | D above number; → at right end of upper line. (no explanation text) |
| `350 [EXE]` | `Zx=2πfL-1/2πfC` | `L? \| 0.` | D; →. (Enter value for f.) |
| `30 [EXP] [(-)] 3 [EXE]` | `Zx=2πfL-1/2πfC` | `C? \| 0.` | D; →. (Enter value for L.) |
| `15 [EXP] [(-)] 6 [EXE]` | `Zx=2πfL-1/2πfC` | `Zx= \| 35.65821847` | D; →. (Enter value for C.) |

- Remarks: Two formulas in sequence: after the first result (Z_R) press EXE to go on to Z_x. In the display "ZR" has a capital R, "Zx" a lowercase x.

## 91. Parallel Resonance Circuit (printed p. 172)
- Formula: Y_R = 1/R,  Y_x = 2πfC − 1/(2πfL)   (R, f, C, L > 0)
- Variables: R is resistance, f is frequency, C is electrostatic capacity, L is inductance, Y is admittance
- Purpose: This equation is used to determine the admittance (inverse of impedance) and the admittance of a parallel resonance circuit when the resistance, frequency, electrostatic capacity, and inductance are known.
- Example: Determine admittance Y_R and Y_x for resistance R = 200 ohms, inductance L = 50mH (50×10^-3 H), electrostatic capacity C = 1μF (1×10^-6 F), and frequency f = 1kHz (1×10^3 Hz).
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 91 [FMLA]` | `YR=1/R` | `R? \| 0.` | D above number. (Recall parallel resonance circuit.) |
| `200 [EXE]` | `YR=1/R` | `YR= \| 5.^-03` | Disp in middle; D above number; ◀ at left of lower line. (Enter value for R.) |
| `[EXE]` | `Yx=2πfC-1/2πfL` | `f? \| 0.` | D; → at right end of upper line. (no explanation text) |
| `1 [EXP] 3 [EXE]` | `Yx=2πfC-1/2πfL` | `C? \| 0.` | D; →. (Enter value for f.) |
| `1 [EXP] [(-)] 6 [EXE]` | `Yx=2πfC-1/2πfL` | `L? \| 0.` | D; →. (Enter value for C.) |
| `50 [EXP] [(-)] 3 [EXE]` | `Yx=2πfC-1/2πfL` | `Yx= \| 3.100086445^-03` | D; →. (Enter value for L.) |

- Remarks: Two formulas in sequence: after Y_R press EXE to go on to Y_x. Prompt order for Y_x is f, C, L.

## 92. Power Factor (printed p. 173)
- Formula: cos φ = R/Z   (= P/(EI))   (R > 0)
- Variables: R is resistance, Z is impedance
- Purpose: This equation is used to determine the power factor and lag angle* for an AC circuit when its resistance and impedance are known. (* lag angle: expresses phase delay of electric current in relation to electromotive force.)
- Example: Determine the lag angle for an AC circuit with a resistance of R = 12 ohms and impedance of Z = 16 ohms.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | | (Degree) |
| `[AC] 92 [FMLA]` | `φ={cos⁻¹} (R/Z)` | `R? \| 0.` | D above number. "cos" is printed as a bold single-token keyword (looks like "COS" in bold), followed by superscript "-1", then two blanks before "(R/Z)" (written as one space here). (Recall power factor.) |
| `12 [EXE]` | `φ={cos⁻¹} (R/Z)` | `Z? \| 0.` | D. (Enter value for R.) |
| `16 [EXE]` | `φ={cos⁻¹} (R/Z)` | `φ= \| 41.40962211` | D. (Enter value for Z.) |

- Remarks: The stored formula computes the angle φ = cos⁻¹(R/Z); the example is done in Degree mode (MODE 4).

## 93. Joule's Law (1) (printed p. 174)
- Formula: P = R·I^2   (R > 0)
- Variables: R is resistance, I is current
- Purpose: This equation is used to determine the Joule heat generated by a conductor when the resistance of the conductor and the current are known.
- Example: Determine the Joule heat generated when an electric current of I = 20 amperes flows through a copper wire of resistance R = 1.7×10^-4 ohms.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 93 [FMLA]` | `P=RI²` | `R? \| 0.` | D above number. (Recall Joule's law (1).) |
| `1.7 [EXP] [(-)] 4 [EXE]` | `P=RI²` | `I? \| 0.` | D. (Enter value for R.) |
| `20 [EXE]` | `P=RI²` | `P= \| 0.068` | D. (Enter value for I.) |

- Remarks: none.

## 94. Joule's Law (2) (printed p. 175)
- Formula: P = V^2/R   (R > 0)
- Variables: V is electric potential difference, R is resistance
- Purpose: This equation is used to determine the Joule heat generated by a conductor when its resistance and electric potential difference are known.
- Example: Determine the Joule heat generated when an electric potential difference of V = 100V is applied to a copper wire of resistance R = 1.1×10^-2 ohms.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 94 [FMLA]` | `P=V²/R` | `V? \| 0.` | D above number. (Recall Joule's law (2).) |
| `100 [EXE]` | `P=V²/R` | `R? \| 0.` | D. (Enter value for V.) |
| `1.1 [EXP] [(-)] 2 [EXE]` | `P=V²/R` | `P= \| 909090.9091` | D. (Enter value for R.) |

- Remarks: none.

## 95. Induced Electromotive Force (printed p. 176)
- Formula: V_e = v·B·ℓ   (v, B, ℓ > 0)
- Variables: v is motive velocity of conductor, B is magnetic flux density, ℓ is length of conductor
- Purpose: This equation is used to determine induced electromotive force when the velocity, magnetic flux of the magnetic field and conductor length are known when the conductor is moved within a magnetic field.
- Example: Determine the electric potential difference generated at both ends of a conductor of length ℓ = 1m when the conductor is moved through a magnetic field of B = 0.2×10^-4 N/(Am) at a speed of v = 12m/s.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 95 [FMLA]` | `Ve=vB1[?]` | `v[?]? \| 0.` | D above number. [?] prompt letter: lowercase v intended; the glyph is rounded at the bottom like the capital V of "Ve", so it may be a capital V. (Recall induced electromotive force.) |
| `12 [EXE]` | `Ve=vB1[?]` | `B? \| 0.` | D. (Enter value for v.) |
| `0.2 [EXP] [(-)] 4 [EXE]` | `Ve=vB1[?]` | `1[?]? \| 0.` | D. (Enter value for B.) |
| `1 [EXE]` | `Ve=vB1[?]` | `Ve= \| 2.4^-04` | D. (Enter value for ℓ.) |

- Remarks: The last character of the formula and the third prompt is printed as a glyph identical to the digit "1" (vertical stroke with flag and base serif); it stands for the variable ℓ (probably the calculator's lowercase "l" glyph).

## 96. Voltage Gain (printed p. 177)
- Formula: A_v[dB] = 20 log_10(V_2/V_1)  [dB]   (V_2/V_1 > 0)
- Variables: V_1 is input voltage, V_2 is output voltage
- Purpose: This equation is used to determine the voltage gain of an amplifier circuit when the input voltage and output voltage are known.
- Example: Determine the voltage gain for an input voltage of V_1 = 15V and an output voltage of V_2 = 36V.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 96 [FMLA]` | `Av=20{log} (V2/V` | `V2? \| 0.` | D above number; → at right end of upper line. "log" is printed as a bold single-token keyword; the 0 of "20" is slashed. The "2" in "V2" (and "1" in "V1") is a small digit (lowercase height, on the baseline), i.e. part of the variable name. Prompt starts at the first column (no indent). (Recall voltage gain.) |
| `36 [EXE]` | `Av=20{log} (V2/V` | `V1? \| 0.` | D; →. (Enter value for V_2.) |
| `15 [EXE]` | `Av=20{log} (V2/V` | `Av= \| 7.604224834` | D; →. (Enter value for V_1.) |

- Remarks: Prompt order is V2, then V1.

## 97. Current Gain (printed p. 178)
- Formula: A_i[dB] = 20 log_10(I_2/I_1)  [dB]   (I_2/I_1 > 0)
- Variables: I_1 is input current, I_2 is output current
- Purpose: This equation is used to determine the current gain of an amplifier circuit when the input current and output current are known.
- Example: Determine the current gain for an input current of I_1 = 15mA and an output current of I_2 = 60mA.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 97 [FMLA]` | `Ai=20{log} (I2/I` | `I2? \| 0.` | D above number; → at right end of upper line. "log" bold token; small index digits as in 96. (Recall current gain.) |
| `60 [EXE]` | `Ai=20{log} (I2/I` | `I1? \| 0.` | D; →. (Enter value for I_2.) |
| `15 [EXE]` | `Ai=20{log} (I2/I` | `Ai= \| 12.04119983` | D; →. (Enter value for I_1.) |

- Remarks: The example enters the currents in mA directly (60 and 15).

## 98. Power Gain (printed p. 179)
- Formula: A_p[dB] = 10 log_10(P_2/P_1)  [dB]   (P_2/P_1 > 0)
- Variables: P_1 is input power, P_2 is output power
- Purpose: This equation is used to determine the power gain of an amplifier circuit when the input power and output power are known.
- Example: Determine the power gain for an input power of P_1 = 40mW (40×10^-3 W) and an output power of P_2 = 5W.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 98 [FMLA]` | `AP=10{log} (P2/P` | `P2? \| 0.` | D above number; → at right end of upper line. The "p" index of A is printed as a capital P; "log" bold token; 0 of "10" slashed; small index digits. (Recall power gain.) |
| `5 [EXE]` | `AP=10{log} (P2/P` | `P1? \| 0.` | D; →. (Enter value for P_2.) |
| `40 [EXP] [(-)] [3] [EXE]` | `AP=10{log} (P2/P` | `AP= \| 20.96910013` | D; →. (Enter value for P_1.) |

- Remarks: The column header is misprinted "Opeartion" on this page.

## 99. Δ→Y Conversion (printed p. 180)
- Formula: R_4 = R_1·R_2/(R_1 + R_2 + R_3),  R_5 = R_2·R_3/(R_1 + R_2 + R_3),  R_6 = R_3·R_1/(R_1 + R_2 + R_3)   (R_1, R_2, R_3 > 0)
- Variables: (no variable text printed under the formula; R_1, R_2, R_3 are the Δ-connection resistances, R_4, R_5, R_6 the Y-connection resistances, per the example)
- Purpose: This equation is used to convert from a Δ connection to a Y connection.
- Example: Determine the R_4, R_5, R_6 values for a Y connection based upon a Δ connection of R_1 = 35 ohms, R_2 = 90 ohms, R_3 = 50 ohms.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 99 [FMLA]` | `R4=R1R2/(R1+R2` | `R1? \| 0.` | D above number; → at right end of upper line. Index digits small. (Recall Δ → Y conversion.) |
| `35 [EXE]` | `R4=R1R2/(R1+R2` | `R2? \| 0.` | D; →. (Enter value for R_1.) |
| `90 [EXE]` | `R4=R1R2/(R1+R2` | `R3? \| 0.` | D; →. (Enter value for R_2.) |
| `50 [EXE]` | `R4=R1R2/(R1+R2` | `R4= \| 18.` | Disp in middle; D; →; ◀ at left of lower line. (Enter value for R_3.) |
| `[EXE]` | `R5=R2R3/(R1+R2` | `R5= \| 25.71428571` | Disp; D; →; ◀. (no explanation text) |
| `[EXE]` | `R6=R3R1/(R1+R2` | `R6= \| 10.` | D; →; no Disp, no ◀. (no explanation text) |

- Remarks: Three results; press EXE after each to show the next. Title in the box: "Δ → Y conversion".

## 100. Y→Δ Conversion (printed p. 181)
- Formula: R_1 = (R_4·R_5 + R_5·R_6 + R_6·R_4)/R_5,  R_2 = (R_4·R_5 + R_5·R_6 + R_6·R_4)/R_6,  R_3 = (R_4·R_5 + R_5·R_6 + R_6·R_4)/R_4   (R_4, R_5, R_6 > 0)
- Variables: (no variable text printed; R_4, R_5, R_6 are the Y-connection resistances, R_1, R_2, R_3 the Δ-connection resistances)
- Purpose: This equation is used to convert from a Y connection to a Δ connection.
- Example: Determine the R_1, R_2, R_3 values for a Δ connection based upon a Y connection of R_4 = 20 ohms, R_5 = 30 ohms, R_6 = 50 ohms.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 100 [FMLA]` | `R1=(R4R5+R5R6+` | `R4? \| 0.` | D above number; → at right end of upper line. (Recall Y → Δ conversion.) |
| `20 [EXE]` | `R1=(R4R5+R5R6+` | `R5? \| 0.` | D; →. (Enter value for R_4.) |
| `30 [EXE]` | `R1=(R4R5+R5R6+` | `R6? \| 0.` | D; →. (Enter value for R_5.) |
| `50 [EXE]` | `R1=(R4R5+R5R6+` | `R1= \| 103.3333333` | Disp; D; →; ◀. (Enter value for R_6.) |
| `[EXE]` | `R2=(R4R5+R5R6+` | `R2= \| 62.` | Disp; D; →; ◀. (no explanation text) |
| `[EXE]` | `R3=(R4R5+R5R6+` | `R3= \| 155.` | D; →; no Disp, no ◀. (no explanation text) |

- Remarks: Three results; press EXE after each to show the next.

## 101. Minimum Loss Matching (printed p. 182)
- Formula: R_1 = Z_0·sqrt(1 − Z_1/Z_0),  R_2 = Z_1/sqrt(1 − Z_1/Z_0),  L_min = 20 log(sqrt(Z_0/Z_1) + sqrt(Z_0/Z_1 − 1))  [dB]   (Z_0 ≧ Z_1 > 0). The box also shows a circuit diagram: series resistor R1 on the top line, shunt resistor R2 to the bottom line, "Z0 →" from the left, "← Z1" from the right.
- Variables: Z is impedance
- Purpose: This equation is used to determine R_1 and R_2 to match Z_0 and Z_1 with minimum loss.
- Example: Determine the R_1, R_2 and L_min when Z_0 = 500 ohms and Z_1 = 200 ohms.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 101 [FMLA]` | `R1=Z0√(1-Z1/Z0` | `Z0? \| 0.` | D above number; → at right end of upper line. The decimal point after the 0 is printed with an unusual gap ("0 ."). (Recall minimum loss matching.) |
| `500 [EXE]` | `R1=Z0√(1-Z1/Z0` | `Z1? \| 0.` | D; →. (Enter value for Z_0.) |
| `200 [EXE]` | `R1=Z0√(1-Z1[?]/Z0` | `R1= \| 387.2983346` | Disp; D; →; ◀. [?] the second "Z1" looks like "Zi" here (print defect; certainly Z1 as in the other boxes). (Enter value for Z_1.) |
| `[EXE]` | `R2=Z1/√(1-Z1/Z` | `R2= \| 258.1988897` | Disp; D; →; ◀. (no explanation text) |
| `[EXE]` | `Lm=20{log} (√(Z0` | `Lm= \| 8.961393328` | D; →; no Disp, no ◀. "log" bold token; 0 of "20" slashed. (no explanation text) |

- Remarks: Three results (R1, R2, Lm); press EXE after each to show the next. "log" here is the common logarithm (log_10).

## 102. Change in Terminal Voltage of R in RC Series Circuit (printed p. 183)
- Formula: V_R = V·e^(−t/(CR))
- Variables: C is electrostatic capacity, R is resistance, t is time
- Purpose: This equation is used to determine voltage of terminal V_R in an RC series circuit at time t when the resistance and condenser capacity are known.
- Example: Determine the voltage at terminal R in an RC circuit at time t = 10 when R = 1M ohm (1×10^6 ohms), C = 8μF (8×10^-6 F), and V = 90V. (When t = 0, voltage of terminal V_R = 0)
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 102 [FMLA]` | `VR=V{e}(-t/CR)` | `V? \| 0.` | D above number. The R of "VR" is a small capital (index); {e} is the bold e of the e^x function. (Recall change in terminal voltage of R in RC series circuit.) |
| `90 [EXE]` | `VR=V{e}(-t/CR)` | `t? \| 0.` | D. (Enter value for V.) |
| `10 [EXE]` | `VR=V{e}(-t/CR)` | `C? \| 0.` | D. (Enter value for t.) |
| `8 [EXP] [(-)] 6 [EXE]` | `VR=V{e}(-t/CR)` | `R? \| 0.` | D. (Enter value for C.) |
| `1 [EXP] 6 [EXE]` | `VR=V{e}(-t/CR)` | `VR= \| 25.78543172` | D. (Enter value for R.) |

- Remarks: Prompt order V, t, C, R. No → (formula fits the display).

## 103. Probability Function of Binomial Distribution (printed p. 184)
- Formula: P_x = nC_x · P^x · (1 − P)^(n−x)   (0 ≦ P ≦ 1;  x = 0, 1, ……, n;  n is positive integer)
- Variables: (no separate variable line; P is the probability of the phenomenon, n the number of trials, x the frequency of appearance, per the purpose/example text)
- Purpose: This equation is used to determine the P_x value for a phenomenon occurring in a binomial distribution when the probability P of the phenomenon and the frequency of appearance are known.
- Example: Determine the P_x value for a die thrown n = 6 times with the frequency of occurrence of one being x = 2 times. (P = 1/6)
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 103 [FMLA]` | `Px=nCx×P{xʸ}x×(1` | `n? \| 0.` | D above number; → at right end of upper line. "C" is the combination operator nCr. (Recall probability function of binomial distribution.) |
| `6 [EXE]` | `Px=nCx×P{xʸ}x×(1` | `x? \| 0.` | D; →. (Enter value for n.) |
| `2 [EXE]` | `Px=nCx×P{xʸ}x×(1` | `P? \| 0.` | D; →. (Enter value for x.) |
| `1 [/] 6 [EXE]` | `Px=nCx×P{xʸ}x×(1` | `Px= \| 0.200938786` | D; →. The key between 1 and 6 is printed as a black key cap with a white "/" (division key). (Enter value for P.) |

- Remarks: Prompt order n, x, P.

## 104. Probability Function of Poisson's Distribution (printed p. 185)
- Formula: P_x = μ^x · e^(−μ) / x!   (x = 0, 1, 2, ……;  0 < μ)
- Variables: (no separate variable line; μ is the mean and variance, x the frequency of occurrence)
- Purpose: This equation is used to determine the P_x value for Poisson's distribution when the mean and variance (both μ) are known and the frequency of occurrence is given.
- Example: Determine the P_x value for Poisson's distribution when the mean and variance are μ = 2 and the frequency of occurrence is x = 1.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 104 [FMLA]` | `Px=(μ{xʸ}x×{e}-μ)/` | `μ? \| 0.` | D above number; → at right end of upper line. (Recall probability function of Poisson's distribution.) |
| `2 [EXE]` | `Px=(μ{xʸ}x×{e}-μ)/` | `x? \| 0.` | D; →. (Enter value for μ.) |
| `1 [EXE]` | `Px=(μ{xʸ}x×{e}-μ)/` | `Px= \| 0.270670566` | D; →. (Enter value for x.) |

- Remarks: Prompt order μ, x.

## 105. Probability Function of Geometric Distribution (printed p. 186)
- Formula: P_x = (1 − P)^x · P   (x = 0, 1, 2, ……;  0 < P ≦ 1)
- Variables: (no separate variable line; P is the probability, x the appearance count)
- Purpose: This equation is used to determine the P_x value for each appearance x of a phenomenon when the probability P is known.
- Example: Determine the P_x value when P = 1/4 and x = 2.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 105 [FMLA]` | `Px=(1-P){xʸ}x×P` | `P? \| 0.` | D above number; no →. (Recall probability function of geometric distribution.) |
| `1 [/] 4 [EXE]` | `Px=(1-P){xʸ}x×P` | `x? \| 0.` | D. Division key printed as black key cap with "/". (Enter value for P.) |
| `2 [EXE]` | `Px=(1-P){xʸ}x×P` | `Px= \| 0.140625` | D. (Enter value for x.) |

- Remarks: none.

## 106. Probability Function of Hypergeometric Distribution (printed p. 187)
- Formula: P_x = (kC_x · (N−k)C_(n−x)) / NC_n   (0 ≦ k ≦ N, 0 ≦ n ≦ N;  N, k and x are positive integers)
- Variables: (no separate variable line; N total number of articles, k number of defective articles, n sample size, x number of defective articles in the sample, per the example)
- Purpose: This equation is used to determine probability when the values for N, n, k, and x are known.
- Example: A total of k = 3 defective articles can be expected within a total of N = 40. Determine the probability of x = 1 defective article being found among a sample of ten articles taken from the 40.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 106 [FMLA]` | `Px=kCx×(N-k)C(` | `k? \| 0.` | D above number; → at right end of upper line. "C" is the combination operator nCr; k is lowercase. (Recall probability function of hypergeometric distribution.) |
| `3 [EXE]` | `Px=kCx×(N-k)C(` | `x? \| 0.` | D; →. The last C appears underlined in this box (print artifact or cursor). (Enter value for k.) |
| `1 [EXE]` | `Px=kCx×(N-k)C(` | `N? \| 0.` | D; →. (Enter value for x.) |
| `40 [EXE]` | `Px=kCx×(N-k)C(` | `n? \| 0.` | D; →. (Enter value for N.) |
| `10 [EXE]` | `Px=kCx×(N-k)C(` | `Px= \| 0.4402834` | D; →. Result printed with blanks between "Px=" and the number. (Enter value for n.) |

- Remarks: Prompt order k, x, N, n.

## 107. Probability Function of Exponential Distribution (printed p. 188)
- Formula: y = λ·e^(−λx)  for x > 0;   y = 0  for x ≦ 0   (λ > 0)
- Variables: λ is inverse of expected value
- Purpose: This equation is used to determine a value for y in relation to the x value when the λ value is known.
- Example: Determine the value of y when the expected value is 2 (λ = 1/2) and x is 1.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 107 [FMLA]` | `y=λ{e}(-λx)` | `λ? \| 0.` | D above number; no →. (Recall probability function of exponential distribution.) |
| `1 [/] 2 [EXE]` | `y=λ{e}(-λx)` | `x? \| 0.` | D. Division key printed as black key cap with "/". (Enter value for λ.) |
| `1 [EXE]` | `y=λ{e}(-λx)` | `y= \| 0.303265329` | D. (Enter value for x.) |

- Remarks: none.

## 108. Probability Function of Uniform Distribution (printed p. 189)
- Formula: y = 1/(b − a)  for a < x < b;   y = 0  for x ≦ a、x ≦ b   [printed exactly so; the second condition is presumably meant as x ≧ b]
- Variables: (no separate variable line; a and b are the interval limits)
- Purpose: This equation is used to determine the value for the probability function of uniform distribution when a and b are known.
- Example: Determine the value for the probability function of uniform distribution when a = 1 and b = 12.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 108 [FMLA]` | `y=1/(b-a)` | `b? \| 0.` | D above number. (Recall probability function of uniform distribution.) |
| `12 [EXE]` | `y=1/(b-a)` | `a? \| 0.` | D. (Enter value for b.) |
| `1 [EXE]` | `y=1/(b-a)` | `y= \| 0.09090909` | D. The number is printed with 8 decimals only (0.09090909), with a blank before it. (Enter value for a.) |

- Remarks: Prompt order b, a. Only y = 1/(b−a) is stored (no x input).

## 109. Normal Distribution (Probability Density Function) (printed p. 190)
- Formula: y = (1/(sqrt(2π)·σ)) · e^(−(x−μ)^2/(2σ^2))   (σ > 0)
- Variables: (no separate variable line; μ is the mean value of the distribution, σ^2 the variance)
- Purpose: This equation is used to determine the value for normal distribution (probability density function) when the mean value of the distribution μ and variance σ^2 are given.
- Example: Determine the value for x = 35 normal distribution (probability density function) when μ = 33 and σ = 4.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 109 [FMLA]` | `y=(1/(√(2π)×σ)` | `σ? \| 0.` | D above number; → at right end of upper line. (Recall normal distribution (probability density function).) |
| `4 [EXE]` | `y=(1/(√(2π)×σ)` | `x? \| 0.` | D; →. (Enter value for σ.) |
| `35 [EXE]` | `y=(1/(√(2π)×σ)` | `μ? \| 0.` | D; →. (Enter value for x.) |
| `33 [EXE]` | `y=(1/(√(2π)×σ)` | `y= \| 0.088016331` | D; →. (Enter value for μ.) |

- Remarks: Prompt order σ, x, μ.

## 110. Normal Probability Function (printed p. 191)
- Formula: P(x) = (1/sqrt(2π)) · ∫ from |x| to ∞ of e^(−t^2/2) dt   (0 ≦ x < 1×10^50);   Q(x) = (1/sqrt(2π)) · ∫ from 0 to |x| of e^(−t^2/2) dt   (Hastings' best estimate formula.) The box also shows a bell-curve sketch: Q(x) is the cross-hatched area between 0 and x, P(x) the hatched tail area right of x.
- Variables: (no separate variable line; x is the abscissa, t the integration variable)
- Purpose: This equation is used to determine the normal probability function P(x), Q(x) when a value for x is known. Since this is an approximation formula, precision may be questionable.
- Example: Determine the normal probability function P(x) and Q(x) when x = 3.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 110 [FMLA]` | `P(x)  Q(x)` | `x? \| 0.` | D above number; no →. Two blank columns between "P(x)" and "Q(x)" (approximately). (Recall normal probability function.) |
| `3 [EXE]` | `P(x)  Q(x)` | `t= \| 0.589996363` | Disp in middle; D; ◀ at left of lower line, then a blank, then "t=". (Enter value for x.) |
| `[EXE]` | `P(x)  Q(x)` | `Px= \| 1.349968527^-03` | Disp; D; ◀. (no explanation text) |
| `[EXE]` | `P(x)  Q(x)` | `Qx= \| 0.498650031` | D; no Disp, no ◀. (no explanation text) |

- Remarks: Three results shown in sequence with EXE: the intermediate value t (of the Hastings approximation, t = 0.589996363 for x = 3), then P(x), then Q(x). Note "Px"/"Qx" in the lower line (no parentheses).

## 111. Deviation (printed p. 192)
- Formula: y = ((x − x_A)/σ) × 10 + 50   (σ > 0)
- Variables: x_A is mean, σ is standard deviation
- Purpose: This equation is used to determine the deviation when the mean and standard deviation are known.
- Example: Determine the deviation from x = 65.1 when the mean is x_A = 63.8 and the standard deviation is σ = 4.2.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 111 [FMLA]` | `y=(x-xA)×10/σ+` | `x? \| 0.` | D above number; → at right end of upper line. The A of "xA" is a small capital; the 0 of "10" is slashed. (Recall deviation.) |
| `65.1 [EXE]` | `y=(x-xA)×10/σ+` | `xA? \| 0.` | D; →. Prompt "xA?" starts at the first column (no indent). (Enter value for x.) |
| `63.8 [EXE]` | `y=(x-xA)×10/σ+` | `σ? \| 0.` | D; →. (Enter value for x_A.) |
| `4.2 [EXE]` | `y=(x-xA)×10/σ+` | `y= \| 53.0952381` | D; →. Blanks between "y=" and the number. (Enter value for σ.) |

- Remarks: none.

## 112. Tension and Compression (printed p. 193)
- Formula: λ = (σ/E)·ℓ   (E, σ, ℓ > 0)
- Variables: σ is vertical stress, ℓ is original length, E is Young's modulus
- Purpose: This equation is used to determine the stretch or compression when the vertical stress, Young's modulus, and the original length of the material are known. The vertical stress is σ = W/A for vertical load W and A is the original cross sectional area of the material.
- Example: Determine the stretch or compression volume when length ℓ = 420mm, vertical stress σ = 4.0 kgf/mm^2, and Young's modulus E = 1.8×10^4 kgf/mm^2.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 112 [FMLA]` | `λ=σ1[?]/E` | `σ? \| 0.` | D above number; no →. (Recall tension and compression.) |
| `4 [EXE]` | `λ=σ1[?]/E` | `1[?]? \| 0.` | D. (Enter value for σ.) |
| `420 [EXE]` | `λ=σ1[?]/E` | `E? \| 0.` | D. (Enter value for ℓ.) |
| `1.8 [EXP] 4 [EXE]` | `λ=σ1[?]/E` | `λ= \| 0.093333333` | D. (Enter value for E.) |

- Remarks: As in formula 95, the variable ℓ is printed in the display as a glyph identical to the digit "1" (probably the calculator's lowercase "l"). Prompt order σ, ℓ, E.

## 113. Shearing Stress (1) (printed p. 194)
- Formula: τ = P/A   (A, P > 0)
- Variables: P is shear load, A is cross sectional area receiving the shear
- Purpose: This equation is used to determine the shearing stress when the shear load and cross sectional area receiving the shear are known.
- Example: Determine the shearing stress when the shear load is P = 90kg and the cross sectional area receiving the shear is A = 16mm^2.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 113 [FMLA]` | `τ=P/A` | `P? \| 0.` | D above number. (Recall shearing stress (1).) |
| `90 [EXE]` | `τ=P/A` | `A? \| 0.` | D. (Enter value for P.) |
| `16 [EXE]` | `τ=P/A` | `τ= \| 5.625` | D. (Enter value for A.) |

- Remarks: none.

## 114. Shearing Stress (2) (printed p. 195)
- Formula: τ = G·γ   (G, γ > 0)
- Variables: G is transversability coefficient, γ is shearing strain
- Purpose: This equation is used to determine the shearing stress when the transversability coefficient and the shearing strain are known.
- Example: Determine the shearing stress when the shearing strain is γ = 0.0007 and the transversability coefficient is G = 1.1×10^4 kgf/mm^2.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 114 [FMLA]` | `τ=Gγ` | `G? \| 0.` | D above number. γ is printed as a Y-like glyph "ϒ". (Recall shearing stress (2).) |
| `1.1 [EXP] 4 [EXE]` | `τ=Gγ` | `γ? \| 0.` | D. (Enter value for G.) |
| `0.0007 [EXE]` | `τ=Gγ` | `τ= \| 7.7` | D. (Enter value for γ.) |

- Remarks: none.

## 115. Enthalpy (printed p. 196)
- Formula: i = u + P·v/J   (u, P, v, J > 0)
- Variables: u is internal energy, P is pressure, v is volume, J is mechanical equivalent of heat
- Purpose: This equation is used to determine enthalpy when the internal energy, pressure and volume are known.
- Example: Determine enthalpy when the internal energy u = 1 cal, pressure P = 1atm (101.3 N/m^2), and volume v = 11.2ℓ. Note that J = 4.19 J/cal.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 115 [FMLA]` | `i=u+Pv/J` | `u? \| 0.` | D above number. The u is a U-shaped glyph; the narrow "i" leaves a visible gap before "=". (Recall enthalpy.) |
| `1 [EXE]` | `i=u+Pv/J` | `P? \| 0.` | D. (Enter value for u.) |
| `101.3 [EXE]` | `i=u+Pv/J` | `v? \| 0.` | D. (Enter value for P.) |
| `11.2 [EXE]` | `i=u+Pv/J` | `J? \| 0.` | D. (Enter value for v.) |
| `4.19 [EXE]` | `i=u+Pv/J` | `i= \| 271.778043` | D. Blanks between "i=" and the number. (Enter value for J.) |

- Remarks: Prompt order u, P, v, J.

## 116. Efficiency of Carnot's Cycle (1) (printed p. 197)
- Formula: η = (Q_1 − Q_2)/Q_1   (Q_1 ≠ 0)
- Variables: Q is volume of heat
- Purpose: This equation is used to determine efficiency of Carnot's cycle when the low temperature heat volume and high temperature heat volume are known.
- Example: Determine the efficiency of Carnot's cycle when low temperature heat source Q_2 = 250 Kcal/h and high temperature heat source Q_1 = 1400 Kcal/h.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 116 [FMLA]` | `η=(Q1-Q2)/Q1` | `Q1? \| 0.` | D above number; no →. η is the dot-matrix eta glyph (looks somewhat like "?"). Prompt starts at the first column. (Recall efficiency of Carnot's cycle (1).) |
| `1400 [EXE]` | `η=(Q1-Q2)/Q1` | `Q2? \| 0.` | D. (Enter value for Q_1.) |
| `250 [EXE]` | `η=(Q1-Q2)/Q1` | `η= \| 0.821428571` | D. (Enter value for Q_2.) |

- Remarks: none.

## 117. Efficiency of Carnot's Cycle (2) (printed p. 198)
- Formula: η = (T_1 − T_2)/T_1   (T_1 ≠ 0)
- Variables: T is temperature
- Purpose: This equation is used to determine efficiency of Carnot's cycle when the low temperature heat source and high temperature heat source are known.
- Example: Determine the efficiency of Carnot's cycle when T_2 = 273.15K (freezing point of water) and T_1 = 373.15K (boiling point of water).
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 117 [FMLA]` | `η=(T1-T2)/T1` | `T1? \| 0.` | D above number; no →. Prompt starts at the first column. (Recall efficiency of Carnot's cycle (2).) |
| `373.15 [EXE]` | `η=(T1-T2)/T1` | `T2? \| 0.` | D. (Enter value for T_1.) |
| `273.15 [EXE]` | `η=(T1-T2)/T1` | `η= \| 0.267988744` | D. (Enter value for T_2.) |

- Remarks: none.

## 118. Bernoulli's Theorem (1) (printed p. 199)
- Formula: [P/γ + v^2/(2g) + Z = Constant];   P_2 = P_1 + γ·((v_1^2 − v_2^2)/(2g) + Z_1 − Z_2)   (v, P, γ, Z > 0)
- Variables: P is pressure, γ is specific weight, v is flow velocity, Z is height, g is gravitational velocity
- Purpose: This equation is used to determine pressure at two points for an inviscid fluid when the flow velocity and location (height) of two points, the pressure at one point, and the specific weight are known.
- Example: Determine the pressure at POINT 2 for water (specific weight γ = 1000 kgf/m^3) with a pressure P_1 = 3000 kgf/m^2 and flow velocity v_1 = 6 m/s at POINT 1 (height Z_1 = 4m), and flow velocity v_2 = 5 m/s at POINT 2 (height Z_2 = 2m).
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 118 [FMLA]` | `P/γ+v²/2g+Z=Co` | `P1? \| 0.` | D above number; → at right end of upper line. γ printed as the Y-like glyph "ϒ"; "g" printed as a heavy/bold-looking g glyph; "Co" = capital C + lowercase o (beginning of "Constant"); the final o may carry an underline in some boxes (print artifact). Prompt starts at the first column. (Recall Bernoulli's theorem (1).) |
| `3000 [EXE]` | `P/γ+v²/2g+Z=Co` | `v1? \| 0.` | D; →. (Enter value for P_1.) |
| `6 [EXE]` | `P/γ+v²/2g+Z=Co` | `v2? \| 0.` | D; →. (Enter value for v_1.) |
| `5 [EXE]` | `P/γ+v²/2g+Z=Co` | `γ? \| 0.` | D; →. Prompt "γ?" is indented one column. (Enter value for v_2.) |
| `1000 [EXE]` | `P/γ+v²/2g+Z=Co` | `Z1? \| 0.` | D; →. (Enter value for γ.) — printed p. 200 |
| `4 [EXE]` | `P/γ+v²/2g+Z=Co` | `Z2? \| 0.` | D; →. (Enter value for Z_1.) |
| `2 [EXE]` | `P/γ+v²/2g+Z=Co` | `P2= \| 5560.843917` | D; →. (Enter value for Z_2.) |

- Remarks: The example continues on printed p. 200. Prompt order P1, v1, v2, γ, Z1, Z2; result P2. g is a built-in constant (not prompted); result 5560.843917 corresponds to g = 9.80665.

## 119. Bernoulli's Theorem (2) (printed p. 201)
- Formula: [P/γ + v^2/(2g) + Z = Constant];   v_2 = sqrt(2g·(P_1 − P_2)/γ + v_1^2 + 2g·(Z_1 − Z_2))   (v, P, γ, Z > 0)
- Variables: P is pressure, γ is specific weight, v is flow velocity, Z is height, g is gravitational velocity
- Purpose: This equation is used to determine flow velocity at two points for an inviscid fluid when the pressure and location (height) of two points, the flow velocity at one point, and the specific weight are known.
- Example: Determine the flow velocity at POINT 2 for water (specific weight γ = 1000 kgf/m^3) with a pressure P_1 = 4000 kgf/m^2 and flow velocity v_1 = 5 m/s at POINT 1 (height Z_1 = 6m), and pressure P_2 = 4200 kgf/m^2 at POINT 2 (height Z_2 = 5m).
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 119 [FMLA]` | `P/γ+v²/2g+Z=Co` | `P1? \| 0.` | D above number; → at right end of upper line. Same display conventions as formula 118. (Recall Bernoulli's theorem (2).) |
| `4000 [EXE]` | `P/γ+v²/2g+Z=Co` | `P2? \| 0.` | D; →. (Enter value for P_1.) |
| `4200 [EXE]` | `P/γ+v²/2g+Z=Co` | `γ? \| 0.` | D; →. Prompt "γ?" indented one column. (Enter value for P_2.) |
| `1000 [EXE]` | `P/γ+v²/2g+Z=Co` | `v1? \| 0.` | D; →. (Enter value for γ.) |
| `5 [EXE]` | `P/γ+v²/2g+Z=Co` | `Z1? \| 0.` | D; →. (Enter value for v_1.) — printed p. 202 |
| `6 [EXE]` | `P/γ+v²/2g+Z=Co` | `Z2? \| 0.` | D; →. (Enter value for Z_1.) |
| `5 [EXE]` | `P/γ+v²/2g+Z=Co` | `v2= \| 6.378921539` | D; →. (Enter value for Z_2.) |

- Remarks: The example continues on printed p. 202. Prompt order P1, P2, γ, v1, Z1, Z2; result v2. The upper line is identical to formula 118 (both show the common Bernoulli equation).

## 120. Bernoulli's Theorem (3) (printed p. 203)
- Formula: [P/γ + v^2/(2g) + Z = Constant];   Z_2 = (P_1 − P_2)/γ + (v_1^2 − v_2^2)/(2g) + Z_1   (v, P, γ, Z > 0)
- Variables: P is pressure, γ is specific weight, v is flow velocity, Z is height, g is gravitational velocity
- Purpose: This equation is used to determine the position of POINT 2 for an inviscid fluid when the pressure and flow velocity of two points, the position (height) at one point, and the specific weight are known.
- Example: Determine the position at POINT 2 for a liquid (specific weight γ = 1000 kgf/m^3) with a pressure P_1 = 20,000 kgf/m^2 and flow velocity v_1 = 1.6 m/s at POINT 1 (height Z_1 = 5m), and pressure P_2 = 21,790 kgf/m^2 and flow velocity v_2 = 2.6 m/s at POINT 2.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 120 [FMLA]` | `P/γ+v²/2g+Z=Co` | `P1? \| 0.` | D above number; → at right end of upper line. Same display conventions as formula 118. (Recall Bernoulli's theorem (3).) |
| `20000 [EXE]` | `P/γ+v²/2g+Z=Co` | `P2? \| 0.` | D; →. (Enter value for P_1.) |
| `21790 [EXE]` | `P/γ+v²/2g+Z=Co` | `γ? \| 0.` | D; →. Prompt "γ?" indented one column. (Enter value for P_2.) |
| `1000 [EXE]` | `P/γ+v²/2g+Z=Co` | `v1? \| 0.` | D; →. (Enter value for γ.) |
| `1.6 [EXE]` | `P/γ+v²/2g+Z=Co` | `v2? \| 0.` | D; →. (Enter value for v_1.) — printed p. 204 |
| `2.6 [EXE]` | `P/γ+v²/2g+Z=Co` | `Z1? \| 0.` | D; →. (Enter value for v_2.) |
| `5 [EXE]` | `P/γ+v²/2g+Z=Co` | `Z2= \| 2.995859595` | D; →. (Enter value for Z_1.) |

- Remarks: The example continues on printed p. 204. Prompt order P1, P2, γ, v1, v2, Z1; result Z2.

## 121. Equation of Continuity (1) (printed p. 205)
- Formula: A_1·v_1·ρ_1 = A_2·v_2·ρ_2 = Constant   (A_2, ρ_2 > 0)
- Variables: A_1 and A_2 are cross sectional areas of ducts, v_1 and v_2 are flow velocities, ρ_1 and ρ_2 are densities of liquids
- Purpose: This equation is used to determine the flow velocity of a liquid at a point when the cross sectional area of a duct and the density of the liquid are known and the weight flow is constant.
- Example: Determine the flow velocity when the cross sectional area of a duct is A_2 = 0.09m^2, if the velocity is v_1 = 0.4m/s when the area is A_1 = 0.04m^2, and density of the liquid is ρ_1 = ρ_2 = 1g/cm^3.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 121 [FMLA]` | `A1v1ρ1=A2v2ρ2=` | `A1? \| 0.` | D above number; → at right end of upper line. ρ is printed as a dot-matrix rho glyph (resembling a P with a descender). Prompts start at the first column. (Recall equation of continuity (1).) |
| `0.04 [EXE]` | `A1v1ρ1=A2v2ρ2=` | `v1? \| 0.` | D; →. (Enter value for A_1.) |
| `0.4 [EXE]` | `A1v1ρ1=A2v2ρ2=` | `ρ1? \| 0.` | D; →. (Enter value for v_1.) |
| `1 [EXE]` | `A1v1ρ1=A2v2ρ2=` | `A2? \| 0.` | D; →. (Enter value for ρ_1.) |
| `0.09 [EXE]` | `A1v1ρ1=A2v2ρ2=` | `ρ2? \| 0.` | D; →. (Enter value for A_2.) |
| `1 [EXE]` | `A1v1ρ1=A2v2ρ2=` | `v2= \| 0.177777777` | D; →. (Enter value for ρ_2.) |

- Remarks: Prompt order A1, v1, ρ1, A2, ρ2; result v2 = A1·v1·ρ1/(A2·ρ2). The printed result 0.177777777 (exact 0.17777…) shows the last digit truncated, not rounded.

## 122. Equation of Continuity (2) (printed p. 206)
- Formula: A_1·v_1·ρ_1 = A_2·v_2·ρ_2 = Constant   (v_2 ≠ 0, ρ_2 > 0)
- Variables: A_1 and A_2 are cross sectional areas of ducts, v_1 and v_2 are flow velocities, ρ_1 and ρ_2 are densities of liquids
- Purpose: This equation is used to determine the cross sectional area of a duct when the flow velocity of a liquid at a point and the density of the liquid are known and the weight flow is constant.
- Example: Determine the cross sectional area of a duct when the flow velocity is v_2 = 3.5 m/s, if the velocity is v_1 = 2.5m/s when the area is A_1 = 0.12m^2, and density of the liquid is ρ_1 = ρ_2 = 1g/cm^3.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 122 [FMLA]` | `A1v1ρ1=A2v2ρ2=` | `A1? \| 0.` | D above number; → at right end of upper line. (Recall equation of continuity (2).) |
| `0.12 [EXE]` | `A1v1ρ1=A2v2ρ2=` | `v1? \| 0.` | D; →. (Enter value for A_1.) |
| `2.5 [EXE]` | `A1v1ρ1=A2v2ρ2=` | `ρ1? \| 0.` | D; →. (Enter value for v_1.) |
| `1 [EXE]` | `A1v1ρ1=A2v2ρ2=` | `v2? \| 0.` | D; →. (Enter value for ρ_1.) |
| `3.5 [EXE]` | `A1v1ρ1=A2v2ρ2=` | `ρ2? \| 0.` | D; →. (Enter value for v_2.) |
| `1 [EXE]` | `A1v1ρ1=A2v2ρ2=` | `A2= \| 0.085714285` | D; →. (Enter value for ρ_2.) |

- Remarks: Prompt order A1, v1, ρ1, v2, ρ2; result A2 = A1·v1·ρ1/(v2·ρ2). The printed result 0.085714285 (exact 0.0857142857…) again shows truncation of the last digit.

## 123. Module (1) (printed p. 207)
- Formula: [M = D_1/Z_1 = D_2/Z_2 = P/π];   M = D/Z   (D, Z > 0, and are integers)
- Variables: D is pitch diameter of a gear, Z is number of teeth on the gear
- Purpose: This equation is used to determine the module when the pitch diameter of a gear and the number of teeth on the gear are known.
- Example: Determine the module for a gear with Z = 24 teeth and a pitch diameter of D = 36mm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 123 [FMLA]` | `M=D/Z` | `D? \| 0.` | D above number. (Recall Module (1).) |
| `36 [EXE]` | `M=D/Z` | `Z? \| 0.` | D. (Enter value for D.) |
| `24 [EXE]` | `M=D/Z` | `M= \| 1.5` | D. (Enter value for Z.) |

- Remarks: none.

## 124. Module (2) (printed p. 208)
- Formula: [M = D_1/Z_1 = D_2/Z_2 = P/π];   M = P/π   (P > 0)
- Variables: P is pitch of a gear
- Purpose: This equation is used to determine the module when the pitch of a gear is known.
- Example: Determine the module for a gear with a pitch of P = 6mm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 124 [FMLA]` | `M=P/π` | `P? \| 0.` | D above number. (Recall Module (2).) |
| `6 [EXE]` | `M=P/π` | `M= \| 1.909859317` | D. (Enter value for P.) |

- Remarks: none.

## 125. Module (3) (printed p. 209)
- Formula: [M = D_1/Z_1 = D_2/Z_2 = P/π];   D_2 = D_1·Z_2/Z_1   (D_1, Z_1, Z_2 > 0;  Z_1 and Z_2 are integers)
- Variables: D_1 is pitch diameter of driving gear, D_2 is pitch diameter of driven gear, Z_1 is number of teeth on driving gear, Z_2 is number of teeth on driven gear
- Purpose: This equation is used to determine the pitch diameter of the driven gear when the driving gear's pitch diameter and number of teeth are known, and the driven gear's number of teeth are known.
- Example: Determine the pitch diameter of a driven gear when the pitch diameter of the driving gear is D_1 = 15mm, the number of teeth is Z_1 = 32, and the number of teeth on the driven gear is Z_2 = 46.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 125 [FMLA]` | `D2=D1Z2/Z1` | `D1? \| 0.` | D above number; no →. Prompts start at the first column. (Recall Module (3).) |
| `15 [EXE]` | `D2=D1Z2/Z1` | `Z2? \| 0.` | D. (Enter value for D_1.) |
| `46 [EXE]` | `D2=D1Z2/Z1` | `Z1? \| 0.` | D. (Enter value for Z_2.) |
| `32 [EXE]` | `D2=D1Z2/Z1` | `D2= \| 21.5625` | D. (Enter value for Z_1.) |

- Remarks: Prompt order D1, Z2, Z1.

## 126. Module (4) (printed p. 210)
- Formula: [M = D_1/Z_1 = D_2/Z_2 = P/π];   D = P·Z/π   (P, Z > 0, and are integers)
- Variables: P is pitch of a gear, Z is number of teeth on the gear
- Purpose: This equation is used to determine the pitch diameter of a gear when its pitch and number of teeth on the gear are known.
- Example: Determine the pitch diameter for a gear with Z = 84 teeth and a pitch of P = 2.22mm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 126 [FMLA]` | `D=PZ/π` | `P? \| 0.` | D above number. (Recall Module (4).) |
| `2.22 [EXE]` | `D=PZ/π` | `Z? \| 0.` | D. (Enter value for P.) |
| `84 [EXE]` | `D=PZ/π` | `D= \| 59.35842758` | D. (Enter value for Z.) |

- Remarks: The condition text says P and Z "are integers" although the example uses P = 2.22 (transcribed as printed).

## 127. Reynold's Number (printed p. 211)
- Formula: R = u·ℓ/ν   (ν ≠ 0)
- Variables: u is flow velocity, ℓ is inside diameter of duct, ν is kinematic viscosity
- Purpose: This equation is used to determine the Reynold's number when the velocity, duct inner diameter, and kinematic viscosity are known for a liquid flowing through a duct.
- Example: Determine the Reynold's number for liquid flowing at velocity u = 0.3 m/s through a duct with an inner diameter ℓ = 80mm when the kinematic viscosity of the liquid is ν = 1.004×10^-6 m^2/s.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 127 [FMLA]` | `R=u1[?]/ν` | `u? \| 0.` | D above number; no →. u is the U-shaped glyph; ν is a dot-matrix nu glyph (V with a curled left stroke). (Recall Reynold's number.) |
| `0.3 [EXE]` | `R=u1[?]/ν` | `1[?]? \| 0.` | D. (Enter value for u.) |
| `80 [EXP] [(-)] 3 [EXE]` | `R=u1[?]/ν` | `ν? \| 0.` | D. (Enter value for ℓ.) |
| `1.004 [EXP] [(-)] 6 [EXE]` | `R=u1[?]/ν` | `R= \| 23904.38247` | D. (Enter value for ν.) |

- Remarks: As in formulas 95 and 112, ℓ is printed in the display as a glyph identical to the digit "1". ℓ is entered in metres (80×10^-3).

## 128. Calculations Using a Stadia (printed p. 212)
- Formula: S = K·ℓ·cos^2 α + C·cos α (Horizontal distance);   h = (1/2)·K·ℓ·sin 2α + C·sin α (Difference in Elevation)   (0 ≦ α ≦ 90°;  K, ℓ, C > 0)
- Variables: K and C are stadia constants, α is angle of elevation
- Purpose: This equation is used to determine the horizontal distance from the transit to the leveling rod by reading the angle of elevation when a transit is used to read the length of the leveling rod between the upper and lower stadia lines.
- Example: Determine the horizontal distance between two points and the elevation difference between the transit point and leveling rod when the length on the leveling rod between the upper and lower stadia lines is ℓ = 0.865m, and the elevation difference is α = +4. Note that K = 100 and C = 0.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | | (Degree) |
| `[AC] 128 [FMLA]` | `S=K1[?]({cos} α)²+C` | `K? \| 0.` | D above number; → at right end of upper line. {cos} is the bold cos token, followed by two blank columns before α (written as one space). A stray dot appears between "1" and "(" in this box only (print speck). (Recall calculations using a stadia.) |
| `100 [EXE]` | `S=K1[?]({cos} α)²+C` | `1[?]? \| 0.` | D; →. (Enter value for K.) |
| `0.865 [EXE]` | `S=K1[?]({cos} α)²+C` | `α? \| 0.` | D; →. (Enter value for ℓ.) |
| `4 [EXE]` | `S=K1[?]({cos} α)²+C` | `C? \| 0.` | D; →. (Enter value for α.) |
| `0 [EXE]` | `S=K1[?]({cos} α)²+C` | `S= \| 86.07909397` | Disp in middle; D; →; ◀ at left of lower line, then a blank, then "S=". (Enter value for C.) |
| `[EXE]` | `h=(1/2)K1[?]{sin} 2` | `h= \| 6.019236617` | D; →; no Disp, no ◀. {sin} is the bold sin token; the final "2" appears underlined (cursor/print artifact). Lower line starts with one blank column. (no explanation text) |

- Remarks: Two results: S (horizontal distance), then press EXE for h (difference in elevation). Calculated in Degree mode (MODE 4). As in formula 95, ℓ is displayed as a glyph identical to the digit "1". Last page of the formula library; printed p. 213 is the Appendices title page.
