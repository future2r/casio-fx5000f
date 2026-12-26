# CASIO fx-1000F / fx-5000F Owner's Manual: Chapters 2 and 3 (3-1 to 3-4)

Source: printed pages 14 to 40 (PDF pages p-023 to p-049; printed page = PDF page - 9).

## Notation

- Keys are written in brackets: `[EXE]`, `[AC]`, `[DEL]`, `[MODE]`, `[SHIFT]`, `[ALPHA]`, `[←]`/`[→]` (cursor left/right),
  `[→K]`-style store key written `[→]` (the assignment key, printed as a box containing an arrow), `[+]`, `[−]`, `[×]`, `[÷]`
  (the manual prints the four arithmetic keys as black boxes; ÷ is a black box with a diagonal slash), `[(−)]` (negative sign key,
  printed as "(−)"), `[EXP]`, `[(]`, `[)]`, `[:]`, digits as plain characters.
- A shifted function is written `[SHIFT] [fn]`, where `[fn]` is the label printed on the key icon in the manual
  (e.g. `[SHIFT] [INS]`, `[SHIFT] [Ans]`, `[SHIFT] [Rnd]`, `[SHIFT] [K]`, `[SHIFT] [Mcl]`, `[SHIFT] [π]`, `[SHIFT] [sin⁻¹]`).
- `K` stands for the constant-memory symbol, which the manual prints as an outline/double-struck K (𝕂, rendered in the scan as "IK").
  Constant memories are K0 ... K9.
- On the dot-matrix display the digit zero inside formulas/memory names is printed as a slashed zero "Ø"; this is noted where visible.
- Display lines are given in quotes. `_` is the flashing underline cursor at the end of the input; an underlined character
  (cursor under a character) is written as `<c>` with a note. The insert-mode cursor (manual: "[ ]") is written `⌜c⌟`.
- Result numbers are right-aligned on the display; input formulas are left-aligned. An exponent printed as a small raised
  number at the right of the mantissa is written `^NN` (e.g. "1.6667^01").
- The manual prints result digits with spaces between characters ("1 6. 6 6 6 6 6 6 6 7"); here they are written without spaces.
- No mode indicator symbols (Fix/Sci/D/R/G etc.) are shown in the printed example displays unless stated.

---

## Chapter 1-3 Adjusting the Contrast (printed page 14)

Out of scope (contrast dial on the right edge of the calculator; turning in arrow direction makes characters darker,
opposite direction lighter; if still hard to read at darkest setting, replace batteries). Listed only for completeness.

## Chapter 2 Getting to Know Your Calculator (printed page 15)

Chapter title page. Text: the chapter gives basic information applicable to general use: the use of calculation modes and how
to change, delete and insert characters on the display. Detailed key descriptions are in Appendix A.

---

## 2-1 Using the Calculation Modes (printed pages 16-17)

Calculations are assigned to specific modes, selected with the `[MODE]` key in the combinations below. The calculator must be
set to the correct mode before beginning a calculation.

### Operation Modes (printed page 16)

The operation mode determines whether you are doing a calculation, storing/editing a formula, or deleting a formula.

| Mode | Keys | Purpose | Display symbol |
|---|---|---|---|
| RUN | `[MODE] 1` | Normal calculations where values are entered manually, and formula execution. Scientific calculations can also be performed in this mode. | (none stated) |
| WRT | `[MODE] 2` | Formula storage and editing. | "WRT" appears on the display |
| PCL | `[MODE] 3` | Deletion of stored formulas. | "PCL" appears on the display |

### Calculation Modes (printed pages 16-17)

You should also select the proper calculation mode in accordance with the type of operation.

| Mode | Keys | Purpose | Display symbol |
|---|---|---|---|
| COMP | `[MODE] [+]` | General calculations where values are entered manually, including calculations which contain scientific functions. | (none stated) |
| Base-n | `[MODE] [−]` | Binary, octal, decimal, hexadecimal conversions/calculations, logical operations. | One of these at the right of the display for the current number system: `b` binary, `o` octal, `d` decimal, `h` hexadecimal |
| SD | `[MODE] [×]` | Standard deviation calculations (single-variable statistics). | "SD" |
| LR | `[MODE] [÷]` | Regression calculations (paired-variable statistics). | "LR" |

- Base-n mode cannot be selected for calculations which contain scientific functions or when using the formula function (p. 17).

---

## 2-2 Correcting Entries on the Display (printed pages 18-20)

After input of a calculation formula, changes can be made without restarting input from the beginning.

### Changing a Character or Function (printed page 18)

Move to the character or function to be changed and press the key for the correct entry (overwrite).

1. Use the cursor keys to move the cursor to the location of the correction.
   - The cursor is the small flashing line on the display that indicates the current input position. The `[←]` and `[→]`
     cursor keys move the cursor left and right.
2. Press the key for the correct character or function.
3. Press `[EXE]` to perform the calculation, or use the cursor keys to move the cursor to another position.

**Example 2-2-1** (Example 1): Change 122 to 123.

| Keys | Display |
|---|---|
| `1 2 2` | "122_" |
| `[←]` | "12<2>" (cursor under the last 2) |
| `3` | "123_" |

**Example 2-2-2** (Example 2): Change cos60 to sin60.

| Keys | Display |
|---|---|
| `[cos] 6 0` | "cos 6Ø_" |
| `[←] [←] [←]` | "<c>os 6Ø" (cursor under the "c" of cos, i.e. the whole cos function) |
| `[sin]` | "sin 6Ø" (no trailing cursor shown; cursor sits on the "6") [?: cursor position not clearly printed] |

Note: functions such as cos occupy one cursor position (three `[←]` presses move from the end past "0", "6" onto "cos").

### Deleting a Character or Function (printed page 19)

Move the cursor to the delete position and press `[DEL]`.

1. Use the cursor keys to move the cursor to the location of the deletion.
2. Press `[DEL]` to delete the character or function.
3. Press `[EXE]` to perform the calculation, or use the cursor keys to move the cursor to another position.

**Example 2-2-3**: Change 369××2 to 369×2.

| Keys | Display |
|---|---|
| `3 6 9 [×] [×] 2` | "369××2_" |
| `[←] [←] [DEL]` | "369×<2>" (cursor under the 2) |

### Inserting a Character or Function (printed pages 19-20)

Move the cursor to the insert position and press `[SHIFT] [INS]` to enter insert mode.

1. Use the cursor keys to move the cursor to the location of the insertion.
2. Press `[SHIFT] [INS]` to enter the insert mode.
   - When `[SHIFT] [INS]` is pressed, the space that is opened is displayed as "[ ]" (an open bracket-like frame around the
     cursor position). Though the "[ ]" remains within the calculation even if nothing is inserted, it is disregarded during
     calculations. Calculations execute normally when `[EXE]` is pressed even when "[ ]" is contained within the calculation.
   - Exit insert mode by pressing `[←]`, `[→]`, `[SHIFT] [INS]`, or `[EXE]`.
3. Press the keys for the characters or functions to insert.
4. Press `[EXE]` to perform the calculation, or use the cursor keys to move the cursor to another position.

**Example 2-2-4** (printed page 20): Change 2.36² to sin2.36².

| Keys | Display |
|---|---|
| `2 [.] 3 6 [x²]` | "2.36²_" |
| `[←] [←] [←] [←] [←]` | "<2>.36²" (cursor under the 2) |
| `[SHIFT] [INS]` | "⌜2⌟.36²" (insert frame around the 2) |
| `[sin]` | "sin ⌜2⌟.36²" (still in insert mode, frame around the 2) |

---

## Chapter 3 Manual Calculations (printed page 21)

Chapter title page. "Manual calculations" means calculations entered by hand using the keys; different from formula
calculations and formula memory calculations explained elsewhere. Examples assume familiarity with mathematical principles;
many operations are illustrated only by examples.

---

## 3-1 Specifying the Format of Calculation Results (printed pages 22-25)

You can change the precision of results by specifying the number of decimal places or the number of significant digits. You can
also shift the decimal place of a displayed value three places left or right (metric conversions).

- The display format (FIX, SCI) cannot be specified while the calculator is in Base-n mode; exit Base-n mode first.

### Specifying the Number of Decimal Places (printed pages 22-23)

- The calculator always performs calculations using a 10-digit mantissa and 2-digit exponent, and results are stored in memory
  as a 12-digit mantissa and 2-digit exponent, no matter how many decimal places are specified. Intermediate results and final
  results are then automatically rounded off to the number of decimal places specified.
- *Displayed* results are rounded to the specified number of decimal places, but *stored* results are normally not rounded.

Procedure:
1. Perform a calculation or enter a value.
2. Press `[EXE]`.
3. Press `[MODE] 7`.
4. Press a number key `0` through `9` to specify the number of decimal places.
   - At this time "Fix" should be visible on the display.
   - Decimal places are counted from left to right starting right of the decimal point (1.234 has three decimal places).
5. Press `[MODE] 9 [EXE]`.
   - This cancels any specification and returns the number of decimal places to the original value.
- If step 5 is not performed, the specified number of decimal places remains in effect even if power is switched OFF.

**Example 3-1-1** (printed page 23): 100÷6 = 16.66666666…

| Operation | Display |
|---|---|
| `100 [÷] 6 [EXE]` | "16.66666667" |
| `[MODE] 7 4 [EXE]` (4 decimal places) | "16.6667" |
| `[MODE] 9 [EXE]` (Cancel specification) | "16.66666667" |

**Example 3-1-2** (printed page 23): 200÷7×14 = 400 (rounded to 3 decimal places, without rounding of the stored intermediate result)

| Operation | Display |
|---|---|
| `200 [÷] 7 [×] 14 [EXE]` | "400." |
| `[MODE] 7 3 [EXE]` (3 decimal places) | "400.000" |
| `200 [÷] 7 [EXE]` (the intermediate result is automatically rounded to the specified three decimal places) | "28.571" |
| `[×]` | "28.57142857×_" |
| `14 [EXE]` (the final result is automatically rounded to the specified three decimal places) | "400.000" |
| `[MODE] 9 [EXE]` (Cancels specification.) | "400." |

Note in the example column: the stored 10-digit result (28.57142857) is used when you continue the calculation by simply
pressing `[×]` or any other arithmetic/function key. (When `[×]` is pressed after a Fix-rounded result, the input line shows the
full stored value "28.57142857×".)

### Rounding the Intermediate Result (printed page 24)

Compare the final result of the previous example with the final result of the following example.

**Example 3-1-3**: 200÷7×14 = 400 (rounded to 3 decimal places, with rounding of the stored intermediate result)

| Operation | Display |
|---|---|
| `200 [÷] 7 [×] 14 [EXE]` | "400." |
| `[MODE] 7 3 [EXE]` (3 decimal places) | "400.000" |
| `200 [÷] 7 [EXE]` (the intermediate result is automatically rounded to the specified three decimal places) | "28.571" |
| `[SHIFT] [Rnd] [EXE]` (this rounds the stored intermediate result to the specified three decimal places) | "28.571" |
| `[×]` | "28.571×_" |
| `14 [EXE]` | "399.994" |
| `[MODE] 9 [EXE]` (Cancels specification.) | "399.994" |

### Specifying the Number of Significant Digits (printed pages 24-25)

- This specification automatically rounds intermediate results and final results to the specified number of digits.
- As with decimal places, *displayed* results are rounded to the specified number of digits, but *stored* results are normally
  not rounded.

Procedure:
1. Perform a calculation or enter a value.
2. Press `[EXE]`.
3. Press `[MODE] 8`.
4. Press a number key `1` through `0` (representing 1 through 10) to specify the number of significant digits.
   - At this time "Sci" should be visible on the display.
   - The value 1.234 has four significant digits.
5. Press `[MODE] 9 [EXE]`.
   - This cancels any specification and returns the number of significant digits to the original value.
- If step 5 is not performed, the specified number of significant digits remains in effect even if power is switched OFF.

**Example 3-1-4** (printed page 25): 100÷6 = 16.66666666…

| Operation | Display |
|---|---|
| `100 [÷] 6 [EXE]` | "16.66666667" |
| `[MODE] 8 5 [EXE]` (5 significant digits) | "1.6667^01" |
| `[MODE] 9 [EXE]` (Cancel specification.) | "16.66666667" |

### Shifting the Decimal Place (printed page 25)

The `[ENG]` key shifts the decimal point of the displayed value three places to the left or right. Each 3-place shift to the left
is the same as dividing the value by 1000, and each shift to the right is the same as multiplying by 1000 (useful for converting
metric units). (Per the examples: `[ENG]` produces the engineering form with exponent increased by 3, i.e. mantissa divided by
1000; `[SHIFT] [←ENG]` (the shifted ENG function, printed as ENG with a left arrow above) moves the other way.)

**Example 3-1-5**: 123m×456 = 56088m = 56.088km

| Operation | Display |
|---|---|
| `123 [×] 456 [EXE]` | "56088." |
| `[ENG]` | "56.088^03" |

**Example 3-1-6**: 78g×0.96 = 74.88g = 0.07488kg

| Operation | Display |
|---|---|
| `78 [×] 0.96 [EXE]` | "74.88" |
| `[SHIFT] [←ENG]` | "0.07488^03" |

---

## 3-2 Basic Calculations (printed pages 26-27)

Basic calculations include addition, subtraction, multiplication and division, and terms within parentheses. Input keys for
numbers, operators and parentheses in left-to-right sequence, as written on paper.

### Performing Arithmetic Calculations (printed page 26)

1. Enter the calculation.
   - Press keys in the left-to-right sequence of the calculation as written. Use `[−]` for subtraction and `[(−)]` in front of
     negative numbers.
   - For mixed calculations, multiplication and division have priority over addition and subtraction (3+5×6 is performed as
     5×6→30, +3→33). Appendix C contains information on the order of other operations.
2. Press `[EXE]` to obtain the result.

- Results of 10-billion (10^10) or greater, or less than 0.01, are displayed in exponential format.
- Internal calculations are performed with a 12-digit mantissa, with the displayed result rounded off to 10 digits.

Examples (printed page 26):

| # | Example | Operation | Display |
|---|---|---|---|
| 3-2-1 | 23+4.5−53 = −25.5 | `23 [+] 4.5 [−] 53 [EXE]` | "-25.5" |
| 3-2-2 | 56×(−12)÷(−2.5) = 268.8 | `56 [×] [(−)] 12 [÷] [(−)] 2.5 [EXE]` | "268.8" |
| 3-2-3 | 12369×7532×74103 = 6.903680613×10^12 (6903680613000) | `12369 [×] 7532 [×] 74103 [EXE]` | "6.903680613^12" (labelled "Exponential display" pointing at the exponent 12) |
| 3-2-4 | (4.5×10^75)×(−2.3×10^−79) = −1.035×10^−3 (−0.001035) | `4.5 [EXP] 75 [×] [(−)] 2.3 [EXP] [(−)] 79 [EXE]` | "1.035^-03" (as printed: no minus sign visible before the mantissa [?]) |
| 3-2-5 | (1×10^5)÷7 = 14285.71429 | `1 [EXP] 5 [÷] 7 [EXE]` | "14285.71429" |
| 3-2-6 | (1×10^5)÷7−14285 = 0.7142857 | `1 [EXP] 5 [÷] 7 [−] 14285 [EXE]` | "0.7142857" |
| 3-2-7 | 3+5×6 = 33 | `3 [+] 5 [×] 6 [EXE]` | "33." |
| 3-2-8 | 7×8−4×5 = 36 | `7 [×] 8 [−] 4 [×] 5 [EXE]` | "36." |
| 3-2-9 | 1+2−3×4÷5+6 = 6.6 | `1 [+] 2 [−] 3 [×] 4 [÷] 5 [+] 6 [EXE]` | "6.6" |

Note on 3-2-4: the expected mathematical result is −1.035×10^−3; the printed display shows "1. 035-03" with the minus sign of the
mantissa not visible in the scan (may be lost in printing).
Note on 3-2-6: the result shows only 7 decimals (0.7142857), consistent with 14285.71429 being stored internally with 12 digits.

### Using Parentheses in Calculations (printed page 27)

Open parentheses: `[(]`; closed parentheses: `[)]`.

- Closed parentheses which come immediately before `[EXE]` may be omitted (no matter how many are required).
- `[×]` for a multiplication immediately before an open parenthesis may be omitted.
- For clarity, the manual otherwise shows all closed parentheses and `[×]` operations, whether required or not.

| # | Example | Operation | Display |
|---|---|---|---|
| 3-2-10 | 100−(2+3)×4 = 80 | `100 [−] [(] 2 [+] 3 [)] [×] 4 [EXE]` | "80." |
| 3-2-11 | 2+3×(4+5) = 29 | `2 [+] 3 [×] [(] 4 [+] 5 [EXE]` (closing parenthesis before EXE omitted) | "29." |
| 3-2-12 | (7−2)×(8+5) = 65 | `[(] 7 [−] 2 [)] [(] 8 [+] 5 [EXE]` (× before "(" omitted; final ")" omitted) | "65." |
| 3-2-13 | 10−{2+7×(3+6)} = −55 | `10 [−] [(] 2 [+] 7 [(] 3 [+] 6 [EXE]` (× omitted, both closing parentheses omitted) | "-55." |
| 3-2-14 | (2×3+4)/5 = (2×3+4)÷5 = 2 | `[(] 2 [×] 3 [+] 4 [)] [÷] 5 [EXE]` | "2." |
| 3-2-15 | (5×6+6×8)/(15×4+12×3) = 0.8125 | `[(] 5 [×] 6 [+] 6 [×] 8 [)] [÷] [(] 15 [×] 4 [+] 12 [×] 3 [)] [EXE]` | "0.8125" |
| 3-2-16 | (1.2×10^19)−{(2.5×10^20)×3/100} = 4.5×10^18 | `1.2 [EXP] 19 [−] [(] 2.5 [EXP] 20 [×] 3 [÷] 100 [)] [EXE]` | "4.5^18" |
| 3-2-17 | 6/(4×5) = 0.3 | `6 [÷] [(] 4 [×] 5 [)] [EXE]` | "0.3" |

- Note to 3-2-17: the above is the same as `6 [÷] 4 [÷] 5 [EXE]`.

---

## 3-3 Making Calculations Quicker and Easier (printed pages 28-35)

### Using Results in Other Calculations (printed page 28)

Once a result has been obtained with `[EXE]`, it can be used in further calculations if it is still displayed (pressing an
operator key continues from the displayed result).

**Example 3-3-1** (Example 1): 3×4 = 12, continuing with ÷3.14

| Keys | Display |
|---|---|
| `3 [×] 4 [EXE]` | "12." |
| (followed by) `[÷] 3.14` | "12./3.14_" (the input line shows the previous result "12." followed by "/" for division) |
| `[EXE]` | "3.821656051" |

**Example 3-3-2** (Example 2): Compare 1÷3×3 with 1÷3, followed by ×3

| Keys | Display |
|---|---|
| `1 [÷] 3 [×] 3 [EXE]` | "1." |
| `1 [÷] 3 [EXE]` | "0.333333333" (verified in scan: 9 threes) |
| (followed by) `[×] 3 [EXE]` | "0.999999999" (verified in scan: 9 nines) |

Note: in a single expression 1÷3×3 gives exactly 1; continuing from the displayed result 0.3333333333 gives 0.999999999.

### Recalling Results from the Answer Memory (printed pages 28-29)

- The answer memory automatically stores the result of the last calculation performed. It is stored automatically, unlike the
  constant memories. The answer memory contents are updated whenever `[EXE]` is pressed after inputting a value or calculation.

Recalling results from the answer memory:
1. Press `[SHIFT]` followed by `[Ans]`.
   - "Ans" appears on the display to represent the contents of the answer memory.
2. Press `[EXE]`.
   - This step is necessary to change "Ans" to the actual value stored in the answer memory.

Using the answer memory in a calculation (printed page 29):
- "Ans" can be recalled at any time and used within a formula or calculation. When `[EXE]` is pressed at the end of the
  calculation, the answer memory contents change to the result of that calculation.

**Example 3-3-3**: 123+456 = 579, followed by 789−579 (the result of the previous calculation).

| Keys | Display |
|---|---|
| `1 2 3 [+] 4 5 6 [EXE]` | "579." |
| `7 8 9 [−] [SHIFT] [Ans]` | "789-Ans_" |
| `[EXE]` | "210." |

- As with the constant memories, `[×]` need not be pressed when the answer memory is used in a multiplication.

**Example 3-3-4** (input forms only, no display given):

| Operation | Input |
|---|---|
| 2×Ans | `2 [SHIFT] [Ans]` |
| Ans×(5+3) | `[SHIFT] [Ans] [(] 5 [+] 3 [)]` |

- The answer memory contents are NOT changed when `[EXE]` is used to store a value in a constant memory.

**Example 3-3-5**:

| Keys | Display | Comment |
|---|---|---|
| `7 8 [+] 5 6 [EXE]` | "134." | Result stored in answer memory. |
| `[SHIFT] [Ans] [EXE]` | "134." | Check answer memory contents. |
| `1 2 3 [→] [SHIFT] [K] 0 [EXE]` | "123." | Value stored in constant memory. |
| `[SHIFT] [Ans] [EXE]` | "134." | Check answer memory contents (unchanged). |

### Using Constant Memories (printed pages 30-32)

- Ten independent constant memories. They are specified by pressing the `[K]` key (shifted: `[SHIFT] [K]` in all examples)
  followed by a number key `0` through `9` (K0 … K9).

Storing a value to a constant memory (printed page 30):
1. Enter the value to be stored.
2. Press `[→]`.
3. Specify a constant memory number.
4. Press `[EXE]`.

**Example 3-3-6**: Store 123 in constant memory K0.

| Keys | Display |
|---|---|
| `1 2 3 [→] [SHIFT] [K] 0` | "123→KØ_" |
| `[EXE]` | "123." |

Storing a calculation result to a constant memory:
1. Perform the calculation.
2. Press `[→]`.
3. Specify a constant memory number.
4. Press `[EXE]`.

**Example 3-3-7**: Store the result of 2+2 in constant memory K5.

| Keys | Display |
|---|---|
| `2 [+] 2 [→] [SHIFT] [K] 5` | "2+2→K5_" |
| `[EXE]` | "4." |

Recalling from a constant memory (printed page 31):
1. Specify a constant memory number.
2. Press `[EXE]`.
   - This step is necessary to change the displayed constant memory number to the actual value stored in it.

**Example 3-3-8**: Recall the value stored in constant memory K0.

| Keys | Display |
|---|---|
| `[SHIFT] [K] 0` | "KØ_" |
| `[EXE]` | "123." |

Using constant memories in calculations:
- Values stored in constant memories are used by specifying the memory number where the value would normally appear in a
  calculation. The final result of a calculation can be stored in a constant memory by specifying the memory where the equal
  sign would normally appear (i.e. `… [→] [SHIFT] [K] n [EXE]`).

**Example 3-3-9** (Example 1): Subtract 30 from K0 (123) and store the result in K1.

| Keys | Display |
|---|---|
| `[SHIFT] [K] 0 [−] 3 0 [→] [SHIFT] [K] 1` | "KØ-3Ø→K1_" |
| `[EXE]` | "93." |

**Example 3-3-10** (Example 2): Subtract K1 (93) from K0 (123).

| Keys | Display |
|---|---|
| `[SHIFT] [K] 0 [−] [SHIFT] [K] 1` | "KØ-K1_" |
| `[EXE]` | "30." |

**Example 3-3-11** (Example 3): Add 23 to K0 (123) and store the result in K0.

| Keys | Display |
|---|---|
| `[SHIFT] [K] 0 [+] 2 3 [→] [SHIFT] [K] 0` | "KØ+23→KØ_" |
| `[EXE]` | "146." |

- `[×]` need not be pressed when a variable (constant) memory is used in a multiplication (printed page 32).

**Example 3-3-12** (input forms only):

| Operation | Input |
|---|---|
| 2×K0 | `2 [SHIFT] [K] 0` |
| K1×(K0+K2) | `[SHIFT] [K] 1 [(] [SHIFT] [K] 0 [+] [SHIFT] [K] 2 [)]` |

Clearing a specific constant memory (store 0 into it):
1. Press `0`.
2. Press `[→]`.
3. Specify the number of the constant memory to be cleared.
4. Press `[EXE]`.

**Example 3-3-13**: Clear constant memory K0.

| Keys | Display |
|---|---|
| `0 [→] [SHIFT] [K] 0 [EXE]` | "0." |

Clearing all constant memories:
1. Press `[SHIFT]`.
2. Press `[Mcl]`.
3. Press `[EXE]`.

**Example 3-3-14**: Clear all constant memories.

| Keys | Display |
|---|---|
| `[SHIFT] [Mcl]` | "Mcl_" |
| `[EXE]` | "0." |

- Constant memories are NOT cleared when `[AC]` is pressed or the power is switched OFF.

### Recalling Calculation Sequences (printed page 33)

After obtaining a result with `[EXE]` you can recall the calculation sequence instead of re-entering it.

1. Press either `[←]` or `[→]`.
   - Which key depends on where in the sequence the mistake is located.
   - `[→]` shows the sequence with the cursor at the left of the display, under the first character of the sequence.
   - `[←]` shows the sequence with the cursor at the right of the display, following the last character of the sequence.
2. Use `[←]` and `[→]` to move the cursor to the location of the mistake.
3. Make the required corrections (using the delete and insert procedures of 2-2).
4. Move the cursor to another location, or press `[EXE]` to execute the new sequence.

**Example 3-3-15**: Change 4.12×3.58+6.4 = 21.1496 to 4.12×3.58−7.1 = 7.6496.

| Keys | Display |
|---|---|
| `4.12 [×] 3.58 [+] 6.4 [EXE]` | "21.1496" |
| `[←]` | "4.12×3.58+6.4_" (cursor after the last character) |
| `[←] [←] [←] [←]` | "4.12×3.58<+>6.4" (cursor under the "+") |
| `[−] 7.1` | "4.12×3.58-7.1_" (overwrites "+6.4") |
| `[EXE]` | "7.6496" |

- Calculation sequences are cleared when `[AC]` is pressed, the power is switched OFF, or the mode is changed.

### Correcting Errors Indicated by Error Messages (printed page 34)

Certain errors are indicated by error messages (Appendix B) when `[EXE]` is pressed. The calculation sequence can be recalled with
the error location located automatically.

When an error is displayed:
1. Press either `[←]` or `[→]` (it doesn't matter which).
   - The calculation sequence appears with the cursor positioned automatically at the location of the error.
2. Make the required corrections (delete/insert procedures of 2-2).
3. Press `[EXE]` to execute the new sequence.

**Example 3-3-16**: Input of 14÷0×2.3 causes an error (division by zero is impossible). Change the sequence to 14÷10×2.3.

| Keys | Display |
|---|---|
| `14 [÷] 0 [×] 2.3 [EXE]` | "Ma ERROR" (printed right/centre-aligned: "Ma   ERROR") |
| `[→]` (or `[←]`) | "14/Ø<×>2.3" (cursor under "×"; annotation: "Error occurs here.") |
| `[←] [SHIFT] [INS] 1` | "14/1⌜Ø⌟×2.3" (1 inserted before the 0; insert frame still around the 0) |
| `[EXE]` | "3.22" |

Note: the error position reported is the operator following the division by zero ("×"), not the "0" itself.

### Chaining a Series of Calculations (printed page 35)

Multiple calculations can be chained into a series treated as a single calculation sequence. One of three connector symbols is
used between calculations. Chained calculations are performed one by one, left to right.

- ":" — tells the calculator to pause until `[EXE]` is pressed, and retains the values which have been assigned to variables.
- "◢" — tells the calculator to pause until `[EXE]` is pressed, and clears the values which have been assigned to variables.
- "┘" — tells the calculator to clear the values which have been assigned to variables, without displaying any intermediate
  results.

- Each portion of a chained series is actually an individual calculation. Therefore a sequence such as
  `123 [×] 456 [:] [+] 5` cannot be used (the portion after ":" cannot continue from the previous result with an operator).

**Example 3-3-17**: Chain 6.9×123 and 123÷3.2. "The above sequence can also be input as:"

| Keys | Display |
|---|---|
| `123 [→] [SHIFT] [K] 0 [:] 6.9 [×] [SHIFT] [K] 0 [SHIFT] [◢]` then `[SHIFT] [K] 0 [÷] 3.2 [EXE]` | "123" with a small boxed indicator (probably "Disp" [?]) left of the number; a small "◄" mark at the left edge of the display [?] |
| `[EXE]` | "848.7" with the same small boxed indicator (probably "Disp" [?]) |
| `[EXE]` | "38.4375" (no indicator) |

Note: the first displayed value "123" has no trailing decimal point in the print; "848.7" and "38.4375" are intermediate/final
results. The `:` key is printed as `[:]`; the `◢` connector is `[SHIFT] [◢]`.

---

## 3-4 Using Scientific Functions in Calculations (printed pages 36-40)

### Specifying the Unit of Angular Measurement (printed page 36)

| Input | Unit | Display indicator |
|---|---|---|
| `[MODE] 4 [EXE]` | Degrees | "D" (boxed, inverse) |
| `[MODE] 5 [EXE]` | Radians | "R" (boxed, inverse) |
| `[MODE] 6 [EXE]` | Grads | "G" (boxed, inverse) |

- The unit specified remains in effect until changed, even if the power is switched OFF.
- The angular unit (degrees, radians, grads) cannot be specified in Base-n mode; exit Base-n mode first.

### Specifying the Unit of Angular Measurement for a Specific Value (printed pages 36-37)

Regardless of the current unit, a value in another unit can be input by pressing the following keys immediately after the value
(the value is converted to the current unit):

| Input | Unit |
|---|---|
| `[SHIFT] [MODE] 4` | Degrees |
| `[SHIFT] [MODE] 5` | Radians |
| `[SHIFT] [MODE] 6` | Grads |

| # | Example | Operation | Display |
|---|---|---|---|
| 3-4-1 | 4.25 radians to degrees | `[MODE] 4 [EXE]` → "D"; `4.25 [SHIFT] [MODE] 5 [EXE]` | "243.5070629" |
| 3-4-2 | 1.23 grads to radians | `[MODE] 5 [EXE]` → "R"; `1.23 [SHIFT] [MODE] 6 [EXE]` | "0.019320794" |
| 3-4-3 | 7.89 degrees to grads | `[MODE] 6 [EXE]` → "G"; `7.89 [SHIFT] [MODE] 4 [EXE]` | "8.766666667" |
| 3-4-4 | Result in degrees: 47.3°+82.5rad = 4774.20181 | `[MODE] 4 [EXE]` → "D"; `47.3 [+] 82.5 [SHIFT] [MODE] 5 [EXE]` | "4774.20181" |
| 3-4-5 | (degrees) 12.4°+8.3rad−1.8gra = 486.33497 | `12.4 [+] 8.3 [SHIFT] [MODE] 5 [−] 1.8 [SHIFT] [MODE] 6 [EXE]` | "486.33497" |
| 3-4-6 (p. 37) | Result in radians: 24°6'31"+85.34rad = 85.76077464 | `[MODE] 5 [EXE]` → "R"; `24 [°'"] 6 [°'"] 31 [°'"] [SHIFT] [MODE] 4 [+] 85.34 [EXE]` | "85.76077464" |
| 3-4-7 (p. 37) | Result in grads: 36.9°+41.2rad = 2663.873462 | `[MODE] 6 [EXE]` → "G"; `36.9 [SHIFT] [MODE] 4 [+] 41.2 [SHIFT] [MODE] 5 [EXE]` | "2663.873462" |

`[°'"]` is the sexagesimal (degrees-minutes-seconds) entry key, printed with the label "°'"" .

### Using Trigonometric and Inverse Trigonometric Functions (printed pages 37-38)

Trig and inverse trig functions can be included in calculations. Check that the angular unit is set to the unit in which you want
the final result.

| # | Example | Operation | Display |
|---|---|---|---|
| 3-4-8 | sin63°52'41" = 0.897859012 | `[MODE] 4 [EXE]` → "D"; `[sin] 63 [°'"] 52 [°'"] 41 [°'"] [EXE]` | "0.897859012" |
| 3-4-9 | cos(π/3 rad) = 0.5 | `[MODE] 5 [EXE]` → "R"; `[cos] [(] [SHIFT] [π] [÷] 3 [)] [EXE]` | "0.5" |
| 3-4-10 | tan(−35gra) = −0.612800788 | `[MODE] 6 [EXE]` → "G"; `[tan] [(−)] 35 [EXE]` | "-0.612800788" |
| 3-4-11 | 2·sin45°×cos65° = 0.597672477 | `[MODE] 4 [EXE]` → "D"; `2 [×] [sin] 45 [×] [cos] 65 [EXE]` (both `[×]` marked "Can be omitted.") | "0.597672477" |
| 3-4-12 | sin⁻¹0.5 = 30° (find x when sin x = 0.5) | `[SHIFT] [sin⁻¹] 0.5 [EXE]` ("0.5" annotated "Can be entered as .5.") | "30." |
| 3-4-13 | cos⁻¹(√2/2) = 0.785398163 rad = π/4 rad | `[MODE] 5 [EXE]` → "R"; `[SHIFT] [cos⁻¹] [(] [√] 2 [÷] 2 [)] [EXE]` | "0.785398163" |
|  | (continuing) | `[÷] [SHIFT] [π] [EXE]` | "0.249999999" |
| 3-4-14 | tan⁻¹0.741 = 36.53844577° = 36°32'18.4" | `[MODE] 4 [EXE]` → "D"; `[SHIFT] [tan⁻¹] 0.741 [EXE]` | "36.53844577" |
|  | (continuing) | `[SHIFT] [←°'"]` (shifted DMS key, printed with a left arrow above) | "36°32°18.4" (all separators printed as the same small raised box/degree-like symbol) |

- Note to 3-4-14: If the result of a calculation using degrees is longer than eight digits (in sexagesimal display), it is
  displayed from the left with the right-side digits cut off. This is only for the display; the entire result is stored
  internally as a decimal value.

Continued on printed page 38:

| # | Example | Operation | Display |
|---|---|---|---|
| 3-4-15 | 2.5×(sin⁻¹0.8−cos⁻¹0.9) = 68°13'13.53" | `2.5 [×] [(] [SHIFT] [sin⁻¹] 0.8 [−] [SHIFT] [cos⁻¹] 0.9 [)] [EXE] [SHIFT] [←°'"]` (degree mode) | "68°13°13.53" (separators as in 3-4-14) |
| 3-4-16 | sin18°×cos0.25rad = 0.299410404 | `[sin] 18 [×] [cos] 0.25 [SHIFT] [MODE] 5 [EXE]` | "0.299410404" |

- Note to 3-4-16: the above is calculated in radians [as printed; context is degree mode from 3-4-15], and is identical to
  `[sin] 18 [SHIFT] [MODE] 4 [×] [cos] 0.25 [EXE]`.

### Using Logarithmic and Exponential Functions (printed page 38)

| # | Example | Operation | Display |
|---|---|---|---|
| 3-4-17 | log1.23 (log₁₀1.23) = 8.9905111×10⁻² | `[log] 1.23 [EXE]` | "0.089905111" |
| 3-4-18 | ln90 (logₑ90) = 4.49980967 | `[ln] 90 [EXE]` | "4.49980967" |
| 3-4-19 | log456÷ln456 = 0.434294481 | `[log] 456 [÷] [ln] 456 [EXE]` | "0.434294481" |
| 3-4-20 | 10^1.23 = 16.98243652 (anti-logarithm of common logarithm 1.23) | `[SHIFT] [10ˣ] 1.23 [EXE]` | "16.98243652" |
| 3-4-21 | e^4.5 = 90.0171313 (anti-logarithm of natural logarithm 4.5) | `[SHIFT] [eˣ] 4.5 [EXE]` | "90.0171313" |
| 3-4-22 | 10⁴·e⁻⁴+1.2·10^2.3 = 422.5878667 | `[SHIFT] [10ˣ] 4 [×] [SHIFT] [eˣ] [(−)] 4 [+] 1.2 [×] [SHIFT] [10ˣ] 2.3 [EXE]` | "422.5878667" |
| 3-4-23 | 3⁶ = 729 | `3 [xʸ] 6 [EXE]` | "729." |
| 3-4-24 | 2¹¹ = 2048 | `2 [xʸ] 1 [xʸ] 1 [EXE]` (as printed [?]: the key between the two 1s is printed like the xʸ key) | "2048." |
| 3-4-25 | 5.6^2.3 = 52.58143837 | `5.6 [SHIFT] [xʸ] 2.3 [EXE]` | "52.58143837" |
| 3-4-26 | ⁷√123 (=123^(1/7)) = 1.988647795 | `7 [ˣ√] 123 [EXE]` | "1.988647795" |
| 3-4-27 | (78−23)^−12 = 1.305111829×10⁻²¹ | `[(] 78 [−] 23 [)] [SHIFT] [xʸ] [(−)] 12 [EXE]` | "1.305111829^-21" |
| 3-4-28 | 2+3×³√64−4 = 10 | `2 [+] 3 [×] 3 [ˣ√] 64 [−] 4 [EXE]` | "10." |
| 3-4-29 | 2×3.4^(5+6.7) = 3306232.001 | `2 [×] 3.4 [SHIFT] [xʸ] [(] 5 [+] 6.7 [)] [EXE]` | "3306232.001" |

Key label note: the power key is printed as "xʸ" (in 3-4-23/24 unshifted, in 3-4-25/27/29 preceded by `[SHIFT]`, exactly as
printed). The root key is printed as "ˣ√" (x-th root, unshifted).

### Hyperbolic and Inverse Hyperbolic Functions (fx-5000F) (printed page 39)

Hyperbolic and inverse hyperbolic functions can be included in calculations (fx-5000F only). Hyperbolic functions use the
`[hyp]` key followed by `[sin]`/`[cos]`/`[tan]`; inverse: `[hyp] [SHIFT] [sin⁻¹]` etc.

| # | Example | Operation | Display |
|---|---|---|---|
| 3-4-30 | sinh3.6 = 18.28545536 | `[hyp] [sin] 3.6 [EXE]` | "18.28545536" |
| 3-4-31 | cosh1.23 = 1.856761057 | `[hyp] [cos] 1.23 [EXE]` | "1.856761057" |
| 3-4-32 | tanh2.5 = 0.986614298 | `[hyp] [tan] 2.5 [EXE]` | "0.986614298" |
| 3-4-33 | cosh1.5−sinh1.5 = 0.22313016 = e^−1.5 (proof of cosh x ± sinh x = e^±x) | `[hyp] [cos] 1.5 [−] [hyp] [sin] 1.5 [EXE]` | "0.22313016" |
|  | (Continuing) | `[ln] [SHIFT] [Ans] [EXE]` | "-1.5" |
| 3-4-34 | sinh⁻¹30 = 4.094622224 | `[hyp] [SHIFT] [sin⁻¹] 30 [EXE]` | "4.094622224" |
| 3-4-35 | cosh⁻¹(20/15) = 0.795365461 | `[hyp] [SHIFT] [cos⁻¹] [(] 20 [÷] 15 [)] [EXE]` | "0.795365461" |
| 3-4-36 | Value of x when tanh 4x = 0.88: x = tanh⁻¹0.88 / 4 = 0.343941914 | `[hyp] [SHIFT] [tan⁻¹] 0.88 [÷] 4 [EXE]` | "0.343941914" |
| 3-4-37 | sinh⁻¹2×cosh⁻¹1.5 = 1.389388923 | `[hyp] [SHIFT] [sin⁻¹] 2 [×] [hyp] [SHIFT] [cos⁻¹] 1.5 [EXE]` | "1.389388923" |
| 3-4-38 | sinh⁻¹(2/3)+tanh⁻¹(4/5) = 1.723757406 | `[hyp] [SHIFT] [sin⁻¹] [(] 2 [÷] 3 [)] [+] [hyp] [SHIFT] [tan⁻¹] [(] 4 [÷] 5 [)] [EXE]` | "1.723757406" |

### Using Other Scientific Functions (printed page 40)

| # | Example | Operation | Display |
|---|---|---|---|
| 3-4-39 | √2+√5 = 3.65028154 | `[√] 2 [+] [√] 5 [EXE]` | "3.65028154" |
| 3-4-40 | 2²+3²+4²+5² = 54 | `2 [x²] [+] 3 [x²] [+] 4 [x²] [+] 5 [x²] [EXE]` | "54." |
| 3-4-41 | 1/(1/3 − 1/4) = 12 | `[(] 3 [x⁻¹] [−] 4 [x⁻¹] [)] [x⁻¹] [EXE]` | "12." |
| 3-4-42 | 8! (=1×2×3×……×8) = 40320 | `8 [x!] [EXE]` (* With the fx-5000F, press `[SHIFT] [x!]`) | "40320." |
| 3-4-43 | ³√(36×42×49) = 42 | `[SHIFT] [³√] [(] 36 [×] 42 [×] 49 [)] [EXE]` | "42." |
| 3-4-44 | Random number generation (pseudo-random number from 0.000 to 0.999) | `[SHIFT] [Ran#] [EXE]` | (Ex.) "0.792" |
| 3-4-45 | √(13²−5²)+√(3²+4²) = 17 | `[√] [(] 13 [x²] [−] 5 [x²] [)] [+] [√] [(] 3 [x²] [+] 4 [x²] [)] [EXE]` | "17." |
| 3-4-46 | √(1−sin²40°) = 0.766044443 = cos40° (proof of cosθ = √(1−sin²θ)) | `[MODE] 4 [EXE]` → "D"; `[√] [(] 1 [−] [(] [sin] 40 [)] [x²] [)] [EXE]` | "0.766044443" |
|  | (Continuing) | `[SHIFT] [cos⁻¹] [SHIFT] [Ans] [EXE]` | "40." |
| 3-4-47 | 1/2! + 1/4! + 1/6! + 1/8! = 0.543080357 | `2 [x!] [x⁻¹] [+] 4 [x!] [x⁻¹] [+] 6 [x!] [x⁻¹] [+] 8 [x!] [x⁻¹] [EXE]` (* With the fx-5000F, press `[SHIFT] [x!]` for each x!) | "0.543080357" |
| 3-4-48 | Absolute value of common logarithm of 3/4: abs(log(3/4)) = 0.124938736 | `[SHIFT] [Abs] [log] [(] 3 [÷] 4 [)] [EXE]` | "0.124938736" |

Notes:
- The `[x!]` key is marked with an asterisk: on the fx-1000F it is unshifted; on the fx-5000F `x!` is `[SHIFT] [x!]`.
- In 3-4-41 the subtraction is printed as a plain "−" between key icons (meaning the `[−]` key).
- `[Ran#]` is printed as "Ran#" (scan shows "Ran="); the result is an example value only.
