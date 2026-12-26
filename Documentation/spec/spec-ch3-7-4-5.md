# CASIO fx-1000F / fx-5000F Owner's Manual — Specification Transcript
# Section 3-7, Chapter 4 and Chapter 5 (printed pages 59–78)

Source: `CASIO FX-1000F OWNER'S MANUAL.pdf`.

Page mapping (printed page → PDF page):

| Printed | PDF | Content |
|---|---|---|
| 59 | p-068 | 3-7 Using Scientific Constants (table, first examples) |
| 60 | p-069 | 3-7 examples (continued) |
| 61 | p-070 | 3-7 examples (continued) |
| (62/63) | p-071 | Chapter 4 title page (no printed number) |
| 64 | p-072 | 4-1 Using Built-in Formula Calculations |
| 65 | p-073 | Canceling; Inputting values |
| 66 | p-074 | Obtaining the result; Displaying the formula (LOOK) |
| 67 | p-075 | Shifting the formula; Executing again |
| 68 | p-076 | What to do when an error is generated |
| (69) | p-077 | Chapter 5 title page (no printed number) |
| 70 | p-078 | 5-1 About User Formulas; chaining |
| 71 | p-079 | chaining (continued) |
| 72 | p-080 | 5-2 Manually entered user formulas; 5-3 Formula memories |
| 73 | p-081 | 5-3 (continued); 5-4 Storing an original formula |
| 74 | p-082 | Calculation modes for formula memories; IMPORTANT |
| 75 | p-083 | Modifying a built-in formula and storing it |
| 76 | p-084 | Executing a stored formula; Deleting user formulas |
| 77 | p-085 | Deleting examples |
| (78) | p-086 | Chapter 6 "Formula Library" title page (out of scope; no printed number) |

Note: printed 59 = p-068 and printed 64 = p-072, so one printed page number (62 or 63)
has no PDF page; the Chapter 4 title page (p-071) carries no number. The PDF contains no
page between p-070 (printed 61) and p-072 (printed 64) other than the title page.

## Display conventions used in this transcript

The display has two lines:

- **Upper line**: dot-matrix, 14 columns ("longer than the 14 columns on the display",
  printed p. 67).
- **Lower line**: at the left, a small dot-matrix label field; at the right, a 7-segment
  numeric field (mantissa with decimal point, and a 2-digit exponent shown as small raised
  digits at the far right, possibly preceded by a minus sign).

Observed label-field layout (consistent across all printed displays): the label consists
of a **2-character name field followed by "?" or "="**. One-character names appear
right-aligned in the 2-character field (i.e. preceded by one blank column): " a?", " b?",
" c?", " d=", " x=", " A?", " B?", " M=", " S=". Two-character names fill the field:
"a1?", "v2?". The "?" is printed as a small raised question mark; the "=" as a small
lowered equals sign.

Indicators seen in the display boxes:

- **[D]** — a tiny boxed letter "D" (angle unit DEG indicator) printed between the two
  lines, directly above the rightmost digit position of the 7-segment number. It appears
  in every display in Chapters 4 and 5 (not printed for 3-7, which shows only numbers).
- **→** (small right arrow) — at the right end of the upper line, slightly below it
  (between the lines): the formula continues to the right beyond the visible 14 columns.
- **←** (small left arrow) — at the left end of the upper line, slightly below it:
  the formula continues to the left.
- **Disp** — a small black (reverse) box with the text "Disp", printed between the lines
  under the right part of the upper line (approx. under columns 11–12, left of [D]).
- **◄** (small left-pointing solid triangle) — at the far left of the lower line, left of
  the label field. Shown together with Disp when more results follow / the calculator waits
  for EXE.
- **WRT** — small text "WRT" printed between the lines at approx. columns 3–5 (under the
  "2"/"3" of the memory list, roughly under the middle-left of the upper line).
- **PCL** — small text "PCL" at the same position as WRT.
- **Cursor** "_" (underscore) follows the last input character on the upper line.
- Blinking selection in the memory list ("P 0123456789AB") is drawn as a dotted outline
  around the selected character.
- Digit zero in the dot-matrix upper line is printed with a slash ("Ø"), e.g. "=Ø",
  "P Ø123456789AB". In this transcript it is written as `0` unless the distinction matters;
  the 7-segment field zero is a normal "0".
- Small digits: in built-in formula texts, the indices in a1, b1, c1, d1, a2, v1, v2, t1,
  t2 and the square "²" are printed as smaller raised/subscript dot-matrix digits. In this
  transcript "²" is the square glyph; indices are written as plain digits (a1, v2 …).
- The variable x in built-in formulas is printed as a dot-matrix "χ"-like glyph; written
  here as `x`.

Key notation: `[KEY]` = key; plain digits are digit keys. `[÷]` is the division key
(drawn as a black key with a diagonal stroke), `[×]`, `[+]`, `[−]` the black operator keys.
`[(-)]` is the negation key, `[EXP]` the exponent key, `[x²]` the square key,
`[⇦]`/`[⇨]` the cursor left/right keys.

---

## 3-7 Using Scientific Constants in Calculations (printed p. 59)

You can use any of the 13 scientific constants programmed in the memory of the calculator.
Constants are selected by using the following operations.

| Operation | Item | Symbol | Value | Unit |
|---|---|---|---|---|
| [ALPHA] [CONST] [c] | Speed of light in vacuum | c | 299792458 | ms⁻¹ |
| [ALPHA] [CONST] [h] | Planck's constant | h | 6.626176 × 10⁻³⁴ | J.S |
| [ALPHA] [CONST] [G] | Gravitational constant | G | 6.672 × 10⁻¹¹ | Nm²kg⁻² |
| [ALPHA] [CONST] [e] | Elementary charge | e | 1.6021892 × 10⁻¹⁹ | C |
| [ALPHA] [CONST] [me] | Electron rest mass | me | 9.109534 × 10⁻³¹ | kg |
| [ALPHA] [CONST] [u] | Atomic mass unit | u | 1.6605655 × 10⁻²⁷ | kg |
| [ALPHA] [CONST] [NA] | Avogadro constant | N_A | 6.022045 × 10²³ | mol⁻¹ |
| [ALPHA] [CONST] [k] | Boltzmann constant | k | 1.380662 × 10⁻²³ | J.K⁻¹ |
| [ALPHA] [CONST] [Vm] | Molar volume of ideal gas at s.t.p. | Vm | 0.02241383 | m³mol⁻¹ |
| [ALPHA] [CONST] [g] | Accelaration of free fall (sic) | g | 9.80665 | ms⁻² |
| [ALPHA] [CONST] [R] | Molar gas constant | R | 8.31441 | Jmol⁻¹K⁻¹ |
| [ALPHA] [CONST] [ε0] | Permittivity of vacuum | ε0 | 8.854187818 × 10⁻¹² | Fm⁻¹ |
| [ALPHA] [CONST] [μ0] | Permeability of vacuum | μ0 | 1.256637061 × 10⁻⁶ | Hm⁻¹ |

Key legend printed under the table (the constant keys are alpha legends on other keys):

- [CONST] = [ln]
- [c] = [1], [h] = [2], [G] = [3]
- [e] = [4], [me] = [5], [u] = [6]
- [NA] = [7], [k] = [8], [Vm] = [9]
- [g] = [+], [R] = [−], [ε0] = [×]
- [μ0] = [÷]

(So e.g. the key sequence for c is physically [ALPHA] [ln] [1].)

Examples (Example / Operation / Display table; displays show only the numeric result):

### Ex 3-7.1 Speed of light in vacuum (c) (p. 59)
Obtain the energy when a substance having a mass of 2g is consumed and completely converted
to energy. Formula: E = mc²

`2 [EXP] [(-)] 3 [×] [ALPHA] [CONST] [c] [x²] [EXE]`
Display: `1.797510357` exponent `14`  (i.e. 1.797510357¹⁴)

### Ex 3-7.2 Planck's constant (h) (p. 59)
Obtain the energy lost when an atom gives off one photon with a wavelength of
λ = 5.0 × 10⁻⁷m. Formula: E = h·c/n (printed as "E = h c/n")

`[ALPHA] [CONST] [h] [×] [ALPHA] [CONST] [c] [÷] 5 [EXP] [(-)] 7 [EXE]`
Display: `3.97295518` exponent `-19`

### Ex 3-7.3 Gravitational constant (G) (p. 60)
What is the force of attraction of two people weighing 60 kg and 80 kg separated by a
distance of 70 cm? Formula: F = G·Mm/r²

`[ALPHA] [CONST] [G] [×] 60 [×] 80 [÷] 0.7 [x²] [EXE]`
Display: `6.535836735` exponent `-07`

### Ex 3-7.4 Elementary charge (e), Electron rest mass (me) (p. 60)
Obtain the sustained force and acceleration of electrons between two parallel electrodes
3 cm apart when a voltage of 200 V is applied. Formula: F = eE, a = F/me

`[ALPHA] [CONST] [e] [×] 200 [÷] 0.03 [EXE]` → Display: `1.068126133` exponent `-15`
(Continuing) `[÷] [ALPHA] [CONST] [me] [EXE]` → Display: `1.172536524` exponent `15`

### Ex 3-7.5 Atomic mass unit (u) (p. 60)
The mass of a hydrogen atom is 1.00783amu and the electron mass is 1/1800 of this. What is
the proton mass?

`[(] 1.00783 [−] 1.00783 [÷] 1800 [)] [×] [ALPHA] [CONST] [u] [EXE]`
Display: `1.672637968` exponent `-27`

### Ex 3-7.6 Avogadro constant (N_A) (p. 60)
Obtain the mass of one molecule of water.

`18 [÷] [ALPHA] [CONST] [NA] [EXE]`
Display: `2.98901785` exponent `-23`

### Ex 3-7.7 Boltzmann constant (k) (p. 60)
Obtain the average translational motion energy of one molecule of ideal gas at 0°C.
Formula: e = (3/2)kT

`3 [÷] 2 [×] [ALPHA] [CONST] [k] [×] 273 [EXE]`
Display: `5.65381089` exponent `-21`

### Ex 3-7.8 Molar volume of ideal gas at s.t.p. (Vm) (p. 60)
How many molecules exist per cc in a vacuum at 0°C at a pressure of 10⁻⁷mHg?

`[ALPHA] [CONST] [NA] [×] 1 [EXP] [(-)] 7 [÷] 760 [×] 1 [EXP] [(-)] 6 [÷] [ALPHA] [CONST] [Vm] [EXE]`
Display: `3535202784.` (no exponent; a faint speck before the first digit is a scan
artefact — the value 3.535…×10⁹ confirms no leading digit)

### Ex 3-7.9 Accelaration of free fall (g) (p. 60)
A pebble was dropped and took 1.5 seconds to hit the surface of a pond. Find the distance
of fall. Formula: S = (1/2)gt²

`[ALPHA] [CONST] [g] [×] 1.5 [x²] [÷] 2 [EXE]`
Display: `11.03248125`

### Ex 3-7.10 Molar gas constant (R) (p. 61)
An inflated rubber balloon is 2.5 atm. in pressure, 2.8 liters in volume, and 37°C in
inside temperature. What is the total number of gas molecules in the balloon?
Formula: N = PV/(RT) · N_A

`2.5 [×] 1.013 [EXP] 5 [×] 2.8 [EXP] [(-)] 3 [÷] [ALPHA] [CONST] [R] [÷] [(] 273 [+] 37 [)] [×] [ALPHA] [CONST] [NA] [EXE]`
Display: `1.656755234` exponent `23`

### Ex 3-7.11 Permittivity of vacuum (ε0) (p. 61)
Here is a condenser formed by two 700 cm² copper plates held parallel and 2 mm apart. When
it is placed in oil whose specific inductive capacity is 5, what is the capacitance of the
condenser?

`5 [×] [ALPHA] [CONST] [ε0] [×] 700 [EXP] [(-)] 4 [÷] 2 [EXP] [(-)] 3 [EXE]`
Display: `1.549482868` exponent `-09`

### Ex 3-7.12 Permeability of vacuum (μ0) (p. 61)
In a vacuum, two long conductors are stretched parallel and 0.4 m apart. When 2A and 3A of
currents flow in opposite directions in the two conductors, what is the force (N) exerting
on 2-m sections of the conductors?

`[ALPHA] [CONST] [μ0] [×] 3 [×] 2 [÷] [SHIFT] [π] [÷] 0.4 [EXE]`
Display: `6.` exponent `-06`

---

## Chapter 4 Built-in Formula Calculations (title page, p-071, unnumbered)

Decorative formulas only (no specification content).

## 4-1 Using Built-in Formula Calculations (printed p. 64)

Your Casio calculator is programmed with 128 built-in formulas that you can easily recall
by entering the correct formula numbers.

### Recalling Built-in Formulas (p. 64)

You can recall built-in formulas either by entering the correct formula number or by
sequentially searching through the built-in formulas until you find the one you need.

#### Recalling a Built-in Formula Using Its Formula Number
You can recall any specific built-in formula by inputting its formula number.
1. Input the number of the built-in formula you wish to recall.
2. Press the [FMLA] key.

**Example 4.1** — Recall Heron's formula, which is built-in formula number 5.

| Keys | Upper line | Lower label | 7-seg | Indicators |
|---|---|---|---|---|
| `5 [FMLA]` | `S=√(s(s-a)(s-b` | ` a?` | `0.` | → at right end; [D] |

(Upper line is exactly 14 columns: S = √ ( s ( s - a ) ( s - b. "√" is a dot-matrix
radical glyph.)

#### Sequentially Searching Through Built-in Formulas
You can also search sequentially through the built-in formulas available by pressing the
[FMLA] key without inputting a number.

**Example 4.2** — Recall built-in formula number 1 and then search through the next
sequential formulas.

| Keys | Upper line | Lower label | 7-seg | Indicators |
|---|---|---|---|---|
| `1 [FMLA]` (Formula number 1) | `ax²+bx+c=0` | ` a?` | `0.` | [D] |
| `[FMLA]` (Formula number 2) | `a1x+b1y=c1 a2x` | `a1?` | `0.` | → at right end; [D] |
| `[FMLA]` (Formula number 3) | `a1x+b1y+c1z=d1` | `a1?` | `0.` | → at right end; [D] |

(Formula 2 upper line: 14 columns including one blank between "c1" and "a2x".
Formula 3 upper line: 14 columns.)

\*Pressing [SHIFT] [FMLA] returns to the previous formula.

No formula number indicator is shown anywhere in the display.

### Canceling a Built-in Formula Recall (p. 65)

After you have recalled a built-in formula, you can cancel it at any time by pressing
[MODE] [1]. This switches to manual calculations, and the computer stands by waiting for
further input.

### Inputting Values for Built-in Formula Variables (p. 65)

Once a built-in formula is recalled, the next step is to input values for variables. The
variables appear on the display with a question mark to request that you input a numeric
value.

**Example 4.3** — Quadratic equation solution

| Step | Keys | Upper line | Lower label | 7-seg | Indicators |
|---|---|---|---|---|---|
| ① Specify built-in formula number 1 for quadratic equation solution. | `1 [FMLA]` | `ax²+bx+c=0` | ` a?` | `0.` | [D] |
| ② Enter a value for a. | `2` | `2_` | ` a?` | `0.` | [D] |
| | `[EXE]` | `ax²+bx+c=0` | ` b?` | `0.` | [D] |
| ③ Enter a value for b. | `5` | `5_` | ` b?` | `0.` | [D] |
| | `[EXE]` | `ax²+bx+c=0` (see note) | ` c?` | `0.` | [D] |
| ④ Enter a value for c. The variable d is a dummy prompt. | `3` | `3_` | ` c?` | `0.` | [D] |
| | `[EXE]` | `ax²+bx+c=0` | ` d=` | `0.` | Disp (black box, between lines under "c=0"); ◄ at far left of lower line; [D] |

Notes:
- While a value is typed, the upper line shows the typed value followed by the cursor
  "_"; the prompt stays in the lower label field and the 7-segment field still shows `0.`
  (the current/previous value of the variable).
- In the display after step ③ [EXE] the "c" of the formula is printed as an upper-case-like
  "C" (`ax²+bx+C=0`); all other occurrences show lower-case "c". Probably a printing
  artefact [?].
- Note that the dummy prompt for d is labelled "d=" (with "="), not "d?", and shows Disp
  and ◄.

Dummy prompts appear for built-in formula numbers 1 through 3 and should be ignored. Simply
press the [EXE] key when they appear.

### Obtaining the Result of a Built-in Formula (p. 66)

After you enter values for all of the variables which appear on the display, you can
execute the formula by pressing the [EXE] key.

**Example 4.4** — Continuing from the previous example.

| Step | Keys | Upper line | Lower label | 7-seg | Indicators |
|---|---|---|---|---|---|
| ① Press the [EXE] key. | `[EXE]` | `ax²+bx+c=0` | ` x=` | `-1.` | Disp; ◄ at far left of lower line; [D] |
| ② Press the [EXE] key. | `[EXE]` | `ax²+bx+c=0` | ` x=` | `-1.5` | [D] only (no Disp, no ◄) |

Notice that the Disp symbol appears, along with an arrow on the left side of the display.
This indicates that there are other values in the solution set.

Press [EXE] as many times as required to view all of the values which satisfy the formula.

(Results are labelled with the variable name followed by "=" in the lower label field;
the formula remains on the upper line.)

#### Displaying the Built-in Formula When Inputting Values (p. 66)

Notice that when you input a value for a variable, the prompt remains on the bottom of the
display, and the formula on the top of the display is replaced by the value that you input.
You make the formula return to the top of the display as follows.

**Example 4.5**

| Keys | Upper line | Lower label | 7-seg | Indicators |
|---|---|---|---|---|
| `3` | `3_` | ` c?` | `0.` | [D] |
| `[SHIFT] [LOOK]` | `ax²+bx+c=0` | ` c?` | `0.` | [D] |

Now if you press [EXE], the value 3 is input for c. If you press [SHIFT] [LOOK] again, the
display again shows the input value and the variable prompt.

| Keys | Upper line | Lower label | 7-seg | Indicators |
|---|---|---|---|---|
| `[SHIFT] [LOOK]` | `3_` | ` c?` | `0.` | [D] |

#### Shifting the Built-in Formula on the Display (p. 67)

Some of the built-in formulas contained in the memory of the calculator are longer than the
14 columns on the display. In this case, you can shift the formula to the left and right on
the display to read it.

**Example 4.6**

| Step | Keys | Upper line | Lower label | 7-seg | Indicators |
|---|---|---|---|---|---|
| ① Recall built-in formula number 41. | `[AC] 41 [FMLA]` | `a=(v2-v1)/(t2-` | `v2?` | `0.` | → at right end; [D] |
| ② Press the [⇨] key to shift to the right. | `[⇨] [⇨]` | `(v2-v1)/(t2-t1` | `v2?` | `0.` | ← at left end; → at right end; [D] |
| | `[⇨] [⇨]` | `2-v1)/(t2-t1)` | `v2?` | `0.` | ← at left end; [D] |
| ③ Press the [⇦] key to shift to the left. | `[⇦] [⇦] [⇦] [⇦]` | `a=(v2-v1)/(t2-` | `v2?` | `0.` | → at right end; [D] |

(The full formula 41 is `a=(v2-v1)/(t2-t1)`, 17 characters. Each [⇨]/[⇦] press shifts the
view by one column: after 2 presses the view starts at column 3, after 4 presses at
column 5, leaving 13 characters visible. The variable letters are lower-case "v", "t";
"v2" label fills the 2-character label field.)

Indicators on the display below the formula show you the direction that the currently
displayed formula continues.

### Executing the Same Built-in Formula Again (p. 67)

After you have obtained the result of a formula, you can press the [EXE] key again to
execute the formula again from the beginning. Each variable of the formula is displayed one
by one, while still retaining the values that you assigned to it previously. You can either
press the [EXE] key to keep the same value, or input a new value.

### What to Do When an Error Is Generated (p. 68)

The action you should take when an error is generated depends upon whether you are still
inputting values or whether you are executing the formula.

When an Ma error or Syn error appears while you are inputting values:
1. Press either the [⇦] or [⇨] key (it doesn't matter which).
   \*Use the [⇦] and [⇨] keys when you only want to make changes. If you want to clear all
   of the values which you have input up to that point and start over again, press the
   [AC] key and continue.
2. Make the required corrections.
   \*Corrections are made using the delete and insert procedures described in 2-2
   Correcting Entries on the Display.

When an error appears while you are executing the formula:
1. Press the [AC] key.
   You can't use the [⇦] and [⇨] keys in this case for partial changes.
2. Press the [FMLA] key.
   \*This executes the formula again, after clearing all of the values that you input
   before the error was generated.

---

## Chapter 5 User Formula Calculations (title page, p-077, unnumbered)

Decorative formulas only.

## 5-1 About User Formulas (printed p. 70)

Of course, it is very possible that you might need to use a formula which is not in the
memory of the calculator. In this case, you can input a formula and either execute it once
or store it in memory until you need it. You can also recall one of the built-in formulas,
make any changes in it you want and then use it as a new user formula.

### Chaining a Series of Calculations in a Formula (p. 70–71)

As with manual calculations, you can chain multiple formulas into a series that is treated
as a single calculation sequence. You can use one of three different symbols to connect
each calculation in the chain. Chained calculations are performed one-by-one, in the same
left-to-right sequence as they would appear when written down.

In all cases, the ◄ indicator appears on the display to let you know that the calculator
is waiting for you to press the [EXE] key to continue.

**":"** — This connector tells the calculator to pause until the [EXE] key is pressed, and
retains the values which have been assigned to variables.

**Example 5.1** — `C=A+B : D=A+B`
1. Input of value for A (ex. 10).
2. Input of value for B (ex. 20).
3. Display of C (30) and stop.
4. Press [EXE].
5. Display of D (30).

**"◢"** (solid right-triangle symbol) — This connector tells the calculator to pause until
the [EXE] key is pressed, and clears the values which have been assigned to variables.

**Example 5.2** — `C=A+B ◢ D=A+B`
1. Input of value for A (ex. 10).
2. Input of value for B (ex. 20).
3. Display of C (30) and stop.  (p. 71)
4. Press [EXE].
5. Input of value for A (ex. 30).
6. Input of value for B (ex. 40).
7. Display of D (70).

**"⌟"** (printed as a small "J"-shaped corner symbol, like a bracket "⌟") — This connector
tells the calculator to clear the values which have been assigned to variables, without
displaying any intermediate results.

**Example 5.3** — `C=A+B ⌟ D=A+B`
1. Input of value for A (ex. 10).
2. Input of value for B (ex. 20).
3. Input of value for A (ex. 30).
4. Input of value for B (ex. 40).
5. Display of D (70).

Note that each portion of a chained series is actually an individual calculation. This
means that you couldn't use a sequence such as the following:

`123 [×] 456 [:] [+] 5`   (the part "[:] [+] 5" is underlined in the manual, marking the
invalid continuation: an operator cannot follow a connector to continue the previous
result)

No display images are printed for these chaining examples.

## 5-2 Using Manually Entered User Formulas (printed p. 72)

You can input user formulas for one-time execution without storing them in memory. These
are called *manually entered user formulas*. Such formulas are input in the following
format:

**Variable = Formula**

**Example 5.4** — Manually input the user formula: M = (A+B) / 2

| Keys | Upper line | Lower label | 7-seg | Indicators |
|---|---|---|---|---|
| `[AC] [ALPHA] [M] [SHIFT] [=] [(] [ALPHA] [A] [+] [ALPHA] [B] [)] [÷] 2 [EXE]` | `M=(A+B)/2` | ` A?` | `0.` | [D] |
| `56` | `56_` | ` A?` | `0.` | [D] |
| `[EXE]` | `M=(A+B)/2` | ` B?` | `0.` | [D] |
| `65` | `65_` | ` B?` | `0.` | [D] |
| `[EXE]` | `M=(A+B)/2` | ` M=` | `60.5` | [D] |

Notes: the "=" in the formula is entered with [SHIFT] [=]. Upper-case variables are shown
with the dot-matrix "A" glyph that resembles "Ĥ"/"A" (open-top A). The division is shown
as "/" on the upper line. No Disp or ◄ indicator on the result.

## 5-3 Understanding User Formula Memories (printed p. 72–73)

Your Casio calculator comes equipped with a total of 12 independent memories for storage
of user formulas. When the calculator is in the WRT mode (activated by [MODE] [2]), the
display should look something like this:

| Upper line | Lower label | 7-seg | Indicators |
|---|---|---|---|
| `P 0123456789AB` | ` S=` | `675` | "0" (first memory) with dotted outline (blinking selection); WRT between lines at approx. columns 3–5; [D] above the 7-seg number |

(Upper line: "P", one blank, then the 12 memory names 0,1,…,9,A,B = 14 columns. The
7-segment number `675` has no decimal point.)

The top line shows the formula memories which are empty and ready for storage. We refer to
these memories using such names as memory P1, memory P2, memory PA, etc. Each time you
store a formula in one of the memories, the name of the memory you use is replaced on this
display with a dash. (In the printed displays the "dash" is drawn as a low underscore "_".)

The number on the bottom line of the display shows the number of formula steps remaining
in the entire user formula memory. This is a very important point.
\*You can store as much as you like in any one user formula memory, as long as the total
number of formula steps stored in all of the user formula memories is not greater than 675.

The display used here shows that the user formula memories are all empty. Each time you
store a formula in one of the memories the number on this display becomes smaller. As you
input formulas, the input position is always indicated by a blinking cursor. When there
are six or fewer formula steps remaining in memory, the cursor changes to ■ (solid block),
and input becomes impossible when all of the steps are used up. Should this happen, delete
no longer necessary formulas from memory to make more room.

For important details on counting formula steps, see Appendix C.

## 5-4 Using User Formula Memories (printed p. 73)

### Storing an Original Formula (p. 73–74)

Unlike the manual mode, when you store a formula in a user formula memory it remains there
until you delete it. The contents of the user memories are retained even when you press the
[AC] key or switch the power of the calculator OFF.

1. Press [MODE] [2] to switch to the WRT mode.
2. Use the [⇦] and [⇨] keys to select a formula memory name.
   \*The currently selected formula memory is indicated by its name flashing on the
   display. The [⇦] and [⇨] keys move the selection over to the left and right. Of course,
   you can skip this step if the currently blinking formula memory name is the one you wish
   to use.
3. Specify a calculation mode for the selected formula memory.

The following lists the key operation and restrictions for each calculation mode (p. 74):

- **Comp** — [MODE] [+]
- **Base-n** — [MODE] [−]
  - Scientific function calculations cannot be performed.
  - Unit of angular measurement cannot be specified.
  - Built-in formulas cannot be recalled.
- **SD** — [MODE] [×]
  - Abs and ∛ cannot be used.
  - [DT] cannot be entered consectively (sic).
- **LR** — [MODE] [÷]
  - Abs and ∛ cannot be used.
  - [DT] cannot be entered consectively (sic).

4. Press the [EXE] key.
   \*The display should appear as shown here. The 0 at the lower right shows how many steps
   there are between the present position of the cursor and the beginning of the formula.
   Since we have not input anything yet, this number indicates zero steps in memory.

| Upper line | Lower label | 7-seg | Indicators |
|---|---|---|---|
| `_` (cursor at column 1) | ` S=` | `0` (printed without decimal point here) | WRT between lines (approx. columns 3–5); [D] |

5. Input the formula using the same procedures as those explained in Chapter 3 Manual
   Calculations.
   \*Note that each time you input something, the number indicating the number of steps
   becomes bigger. If you use the [⇦] or [⇨] key to move the blinking cursor on the
   display, the number will change to indicate how many steps there are between the present
   position and the beginning of the formula.
6. Press [MODE] [1] to store the program.

**IMPORTANT** — Note the following when writing formulas.
- You cannot include sexagesimal ↔ decimal conversions in a formula.
- You cannot perform decimal place shift using the [ENG] key in a formula.

### Modifying a Built-in Formula and Storing It as a User Formula (p. 75)

You can recall any of the 128 built-in formulas programmed in the memory of the calculator,
modify it, and then store it in one of the user formula memories.

1. Enter the built-in formula name and press the [FMLA] key.
   Note that you select the built-in formula before you enter the WRT mode.
2. Press [MODE] [2] to switch to the WRT mode.
3. Use the [⇦] and [⇨] keys to select a formula memory name.
   The currently selected formula memory is indicated by its name flashing on the display.
   The [⇦] and [⇨] keys move the selection over to the left and right.
4. Press the [EXE] key.
5. Press the [FMLA] key to insert the built-in formula selected in step ① above.
   \*If you wish to use more than one built-in formula, you would have to first go back to
   the RUN mode using [MODE] [1] to recall the built-in formula. Then you would repeat
   steps ① through ⑤ above to insert the next built-in formula into user formula memory.
   Repeat this procedure for each built-in formula you wish to insert.
6. Modify the recalled formula as desired.
7. Press [MODE] [1] to store the modified formula.

**Example 5.5** — Recall centrifugal force (1) to P0 and modify it.

| Keys | Upper line | Lower label | 7-seg | Indicators |
|---|---|---|---|---|
| `54 [FMLA] [MODE] 2` | `P 0123456789AB` | ` S=` | `675` | "0" with dotted outline and an underscore beneath it (blinking selection); [D]; **no WRT printed** in this display |
| `[EXE]` | `_` | ` S=` | `0.` (printed with decimal point here) | WRT; [D] |
| `3 [→] [ALPHA] [SML] [M] [:]` | `3→m:_` | ` S=` | `4` | WRT; [D] |
| `[FMLA]` | `3→m:F=mrw²_` | ` S=` | `10` | WRT; [D] |
| `[+] 10` | `3→m:F=mrw²+10_` | ` S=` | `13` | WRT; [D] |

Notes:
- Built-in formula 54 is centrifugal force; [FMLA] in WRT mode inserts its text
  `F=mrw²` (6 steps) at the cursor.
- `[→]` is the assignment-arrow key; `[ALPHA] [SML] [M]` enters lower-case "m".
- Step counts: "3→m:" = 4 steps (one per symbol: 3, →, m, :); inserting "F=mrw²" adds 6
  (total 10); "+10" adds 3 (total 13).
- The "ω" of the formula is shown as dot-matrix "w".
- The last display is 14 columns wide including the cursor.

### Executing a Formula Stored in a User Formula Memory (p. 76)

Once a formula is stored, it can be executed at any time by specifying the user formula
memory name.
1. Press [MODE] [1] to enter the RUN mode.
2. Press [Prog] followed by the formula memory name.
3. Press the [EXE] key to execute the selected formula.

Once you execute a formula, subsequent operation depends on the type of formula that you
recalled. For example, prompts may appear to tell you to input values for variables, etc.

**Example 5.6** — Execute the user formula which you stored in the previous example.
(No key sequence and no display are printed for this example; the space is blank.)

### Deleting User Formulas (p. 76–77)

After you store formulas to the user memories, you can delete them either individually or
all at once.

#### Deleting a Specific User Formula
1. Press [MODE] [3] to enter the PCL mode.
   \*You can delete user formulas in the PCL mode only.
2. Use the [⇦] and [⇨] keys to select a formula memory name.
   \*Memories which contain formulas are indicated by their memory names being replaced by
   a dash.
3. Press the [AC] key to delete the selected user formula.
   \*After you press the [AC] key, the memory number where you deleted the formula will
   appear on the display again in place of the dash.
4. Press [MODE] [1] to return to the RUN mode.

**Example 5.7** — Delete the formula in P3. (p. 77)

| Keys | Upper line | Lower label | 7-seg | Indicators |
|---|---|---|---|---|
| `[MODE] 3` | `P 01__4_6789AB` | ` S=` | `523` | "0" with dotted outline (selected); PCL between lines (approx. columns 5–6); [D] |
| `[⇨] [⇨] [⇨]` | `P 01__4_6789AB` | ` S=` | `523` | the "_" in place of "3" has the dotted outline (selected); PCL; [D] |
| `[AC]` | `P 01_34_6789AB` | ` S=` | `589` | "3" has the dotted outline (selection stays on P3); [D]; **no PCL printed** in this display |

(Memories P2, P3 and P5 contain formulas (shown as "_"). The selection moves across used
memories too: three [⇨] presses from P0 reach P3. Deleting P3 frees 66 steps: 523 → 589.)

#### Deleting All User Formulas
1. Press [MODE] [3] to enter the PCL mode.
2. Press [SHIFT] [Mcl].

This deletes all user formulas, and causes all of the user formula memory names to appear
on the display.

**Example 5.8** — Delete all formulas.

| Keys | Upper line | Lower label | 7-seg | Indicators |
|---|---|---|---|---|
| `[MODE] 3` | `P 01__4_6789AB` | ` S=` | `523` | "0" with dotted outline; [D]; **no PCL printed** |
| `[SHIFT] [Mcl]` | `P 0123456789AB` | ` S=` | `675` | "0" with dotted outline; [D]; no PCL printed |

(Note: this example starts again from the state with P2, P3, P5 used and 523 steps free,
i.e. it is independent of Example 5.7.)

---

## Printed page 78 (p-086)

Chapter 6 "Formula Library" title page (out of scope). Text: "This chapter lists all of
the built-in formulas which are programmed in your calculator. A short explanation of the
formula is followed by a brief operational example."

---

## Ambiguities / unreadable items

1. Printed page numbering: printed 62/63 — only one unnumbered PDF page (p-071, Chapter 4
   title) lies between printed 61 and 64; one printed number is not represented.
2. Ex 4.3, display after "5 [EXE]": the formula's "c" is printed as upper-case "C"
   (`ax²+bx+C=0`), inconsistent with all other displays [?].
3. WRT/PCL indicator inconsistently printed: missing in the first display of Ex 5.5
   (after [MODE] 2, memory list) although present on p. 72 for the same screen; PCL missing
   after [AC] in Ex 5.7 and in both displays of Ex 5.8.
4. Step counter shows `0` (no decimal point) on p. 74 but `0.` on p. 75 for the same
   screen; other step counts (4, 10, 13, 523, 589, 675) are printed without decimal point.
5. Ex 5.6 (execute stored formula) has no key sequence or display printed.
6. The "dash" for occupied memories is printed as a low underscore "_" — identical in look
   to the input cursor.
7. Ex 3-7.8 result `3535202784.` has a faint speck to its left (scan noise; not a digit).
8. The exact column positions of WRT/PCL/Disp labels are approximate (printed in the gap
   between the two lines).
9. Text "consectively" (sic) and "Accelaration" (sic) reproduced as printed.
