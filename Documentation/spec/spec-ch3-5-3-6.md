# CASIO fx-1000F / fx-5000F – Owner's Manual, sections 3-5 and 3-6 (printed pages 41–58)

Transcription conventions

- Keys are written in brackets with their label: `[SHIFT]`, `[EXE]`, `[MODE]`, `[+]`, `[−]`, `[×]`, `[÷]`,
  `[(]`, `[)]`, `[AC]`, `[ln]`, `[x²]`, `[eˣ]`, `[Ans]` …  Where the manual gives the physical key that carries a
  label, it is added as `[label](=physical key)`. In the manual `[×]`, `[÷]`, `[+]`, `[−]` and `[AC]` are drawn as
  black (filled) keys.
- `→ "d"` etc. in the Operation column is copied from the manual: it names the indicator that appears after the
  operation; no number is printed in the Display column for these lines.
- Display column: the manual prints **only one line** per step: the result, right-aligned, with the number system
  indicator (b, o, d, h) as a small lowercase letter right after the number (after the decimal point). The upper
  dot-matrix line and any other indicators (SD, LR, Disp, Fix, D …) are **not shown** in any example of these
  pages; "Upper line" is therefore given as "not shown". A blank Display cell means the manual prints nothing for
  that step.
- Numbers are copied exactly, including the trailing decimal point of integers (`42.`) and the case of hex digits
  (the display shows **lowercase `b` and `d`** for hex digits B and D, uppercase A, C, E, F).
- No exponents (^NN) occur in the displays of these pages.

---

## 3-5 Working with Number Systems (printed p. 41)

The Base-n mode performs operations with values of different number systems: actual calculations, conversions
from one number system to another, and logical operations. It lets you move among binary, octal, decimal and
hexadecimal number systems. Precautions for this mode:

- Scientific functions and the formula function cannot be used in the Base-n mode.
- The unit of angular measurement (degrees, radians, grads) and the display format (FIX, SCI) cannot be specified
  while the calculator is in the Base-n mode. Such specifications can only be made after first exiting the Base-n
  mode.
- Only integers are valid in the Base-n mode, so the calculator ignores any operation of the `[.]` key, and decimal
  parts of calculation results are automatically cut off.
- Negative binary, octal and hexadecimal numbers are expressed using their twos' complements.
- Alphabetic characters A through F used in hexadecimal notation are distinguished from standard alphabetic
  characters as follows:

| Key  | Display | fx-1000F key | fx-5000F key |
|------|---------|--------------|--------------|
| [/A] | /A      | [/A] = [x⁻¹] | [/A] = [x⁻¹] |
| [IB] | IB      | [IB] = [x!]  | [IB] = [° ' "] |
| [C]  | C (with doubled vertical stroke) | [C] = [° ' "] | [C] = [hyp] |
| [ID] | ID      | [ID] = [sin] | [ID] = [sin] |
| [IE] | IE (with extra stroke) | [IE] = [cos] | [IE] = [cos] |
| [IF] | IF (with extra stroke) | [IF] = [tan] | [IF] = [tan] |

(The hex letters are drawn in a special typeface: an extra vertical stroke (A with slash `/A`, `IB`, double-stroke
`C`, `ID`, `IE`, `IF`) distinguishes them from normal letters. The `[° ' "]` key is drawn as a small key with
"◦‥" [?: exact label symbol not fully legible; this is the degrees/minutes/seconds key].)

You can specify the number system for all values used in the current operation (standard number system), and
you can also specify the number system for a specific value.

### Specifying the Standard Number System (printed p. 41–42)

The standard number system you specify remains in effect until you change it, even if you switch the power of
the calculator OFF.

1. Press `[MODE] [−]` for the Base-n mode.
2. Specify the number system by pressing a number system key followed by the `[EXE]` key.

(p. 42) Number systems that can be specified, the indicator that appears on the display, and the maximum size of
values in each system:

| Key           | Number System | Display (indicator) | Maximum Size | Physical key |
|---------------|---------------|---------------------|--------------|--------------|
| [Bin] [EXE]   | Binary        | b                   | 10 digits    | [Bin] = [log] |
| [Oct] [EXE]   | Octal         | o                   | 10 digits    | [Oct] = [ln]  |
| [Dec] [EXE]   | Decimal       | d                   | 10 digits    | [Dec] = [√]   |
| [Hex] [EXE]   | Hexadecimal   | h                   | 8 digits     | [Hex] = [x²]  |

(Bin/Oct/Dec/Hex are used without SHIFT in the Base-n mode.)

### Specifying the Number System for a Specific Value (printed p. 42)

No matter what standard number system is specified, you can still input a value from another number system.
Press the following keys immediately before you input the value:

| Input        | Number System | Physical key |
|--------------|---------------|--------------|
| [SHIFT] [b]  | Binary        | [b] = [log]  |
| [SHIFT] [o]  | Octal         | [o] = [ln]   |
| [SHIFT] [d]  | Decimal       | [d] = [√]    |
| [SHIFT] [h]  | Hexadecimal   | [h] = [x²]   |

The number system you specify is applicable only for the value you input immediately following the above
specification.

You must specify the number system when you input a value whenever any of the numbers used in the value are
outside the range of the currently specified standard number system. Valid values per number system:

| Number System | Valid Values |
|---------------|--------------|
| Binary        | 0, 1 |
| Octal         | 0, 1, 2, 3, 4, 5, 6, 7 |
| Decimal       | 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 |
| Hexadecimal   | 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, A, B, C, D, E, F |

### Converting Number Systems (printed p. 43)

A value can be converted from one number system to another using one of two methods by specifying the applicable
number system.

#### Converting to the Standard Number System (printed p. 43)

1. Specify the standard number system.
2. Enter the number system for a value and input the value.
3. Press the `[EXE]` key.

Example 3-5-1 – Decimal equivalent of 2A₁₆ and 274₈

| Operation | Upper line | Display (lower line) |
|-----------|------------|----------------------|
| [Dec] [EXE] → "d" | not shown | |
| [SHIFT] [h] 2 A [EXE] | not shown | `42.` indicator `d` |
| [SHIFT] [o] 274 [EXE] | not shown | `188.` indicator `d` |

Example 3-5-2 – Hexadecimal equivalent of 123₁₀ and 1010₂

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Hex] [EXE] → "h" | not shown | |
| [SHIFT] [d] 123 [EXE] | not shown | `7b.` indicator `h` |
| [SHIFT] [b] 1010 [EXE] | not shown | `A.` indicator `h` |

Example 3-5-3 – Octal equivalent of 15₁₆ and 1100₂

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Oct] [EXE] → "o" | not shown | |
| [SHIFT] [h] 15 [EXE] | not shown | `25.` indicator `o` |
| [SHIFT] [b] 1100 [EXE] | not shown | `14.` indicator `o` |

Example 3-5-4 – Binary equivalent of 36₁₀ and 2C3B7₁₆ (title as printed)

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Bin] [EXE] → "b" | not shown | |
| [SHIFT] [d] 36 [EXE] | not shown | `100100.` indicator `b` |
| [SHIFT] [h] 2 C [EXE] | not shown | `101100.` indicator `b` |

Note: the title says 2C3B7₁₆ but the operation enters only `2C`, and the result `101100` equals 2C₁₆ (44).

#### Converting from the Standard Number System (printed p. 44)

1. Specify the standard number system.
2. Enter a value (of the standard number system).
3. Press the `[EXE]` key.
4. Specify a different standard number system.
5. Press the `[EXE]` key.
   *The displayed value changes to the number system specified in this step.*

Example 3-5-5 – Binary, octal, hexadecimal equivalent of 22₁₀

| Example text | Operation | Upper line | Display |
|--------------|-----------|------------|---------|
| | [Dec] [EXE] → "d" | not shown | |
| | 22 [EXE] | not shown | `22.` indicator `d` |
| Binary equivalene [sic] of 22₁₀ | [Bin] [EXE] | not shown | `10110.` indicator `b` |
| Octal equivalent of 22₁₀ | [Oct] [EXE] | not shown | `26.` indicator `o` |
| Hexadecimal equivalent of 22₁₀ | [Hex] [EXE] | not shown | `16.` indicator `h` |

### Converting to a Negative Value (printed p. 44)

Use the `[Neg]` key to get the negative equivalent of a binary, octal, or hexadecimal value, expressed as its
twos' complement. (The physical key carrying [Neg] is not stated on this page.)

Example 3-5-6 – Negative of 110010₂

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Bin] [EXE] → "b" | not shown | |
| [Neg] 110010 [EXE] | not shown | `1111001110.` indicator `b` |

Example 3-5-7 – Negative of 72₈

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Oct] [EXE] → "o" | not shown | |
| [Neg] 72 [EXE] | not shown | `7777777706.` indicator `o` |

Example 3-5-8 – Negative of 3A₁₆

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Hex] [EXE] → "h" | not shown | |
| [Neg] 3 A [EXE] | not shown | `FFFFFFC6.` indicator `h` |

### Using Basic Arithmetic Operations (printed p. 45)

You can add, subtract, multiply and divide using values of different number systems. Remember that decimals are
cut off in the Base-n mode.

Example 3-5-9 – 10111₂ + 11010₂ = 110001₂

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Bin] [EXE] → "b" | not shown | |
| 10111 [+] 11010 [EXE] | not shown | `110001.` indicator `b` |

Example 3-5-10 – B47₁₆ − DF₁₆ = A68₁₆

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Hex] [EXE] → "h" | not shown | |
| B 4 7 [−] D F [EXE] | not shown | `A68.` indicator `h` |

Example 3-5-11 – 123₈ × ABC₁₆ = 37AF4₁₆ = 228084₁₀ (standard system still hexadecimal)

| Operation | Upper line | Display |
|-----------|------------|---------|
| [SHIFT] [o] 123 [×] A B C [EXE] | not shown | `37AF4.` indicator `h` |
| [Dec] [EXE] | not shown | `228084.` indicator `d` |

Example 3-5-12 – 1F2D₁₆ − 100₁₀ = 7881₁₀ = 1EC9₁₆ (standard system decimal)

| Operation | Upper line | Display |
|-----------|------------|---------|
| [SHIFT] [h] 1 F 2 D [−] 100 [EXE] | not shown | `7881.` indicator `d` |
| [Hex] [EXE] | not shown | `1EC9.` indicator `h` |

Example 3-5-13 – 7654₈ ÷ 12₁₀ = 334.3333333₁₀ = 516₈

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Dec] [EXE] → "d" | not shown | |
| [SHIFT] [o] 7654 [÷] 12 [EXE] | not shown | `334.` indicator `d` (fraction cut off) |
| [Oct] [EXE] | not shown | `516.` indicator `o` |

Example 3-5-14 – 1234₁₀ + 1EF₁₆ ÷ 24₈ = 2352₈ = 1258₁₀ (standard system octal)

| Operation | Upper line | Display |
|-----------|------------|---------|
| [SHIFT] [d] 1234 [+] [SHIFT] [h] 1 E F [÷] 24 [EXE] | not shown | `2352.` indicator `o` |
| [Dec] [EXE] | not shown | `1258.` indicator `d` |

(Division is performed before addition: 1EF₁₆ = 495, 24₈ = 20, 495 ÷ 20 → 24 (cut off), 1234 + 24 = 1258.)

### Using Logical Operations (printed p. 46)

Logical operations are performed using the `[and]` key for logical product, the `[or]` key for logical sum, the
`[Not]` key for negation, and the `[xor]` key for exclusive logical sum. In the examples `[xor]` is entered as
`[SHIFT] [xor]`; `[and]`, `[or]`, `[Not]` without SHIFT. (Physical keys carrying these labels are not stated on
this page.)

Example 3-5-15 – 19₁₆ AND 1A₁₆ = 18₁₆

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Hex] [EXE] → "h" | not shown | |
| 19 [and] 1 A [EXE] | not shown | `18.` indicator `h` |

Example 3-5-16 – 1110₂ AND 36₈ = 1110₂

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Bin] [EXE] → "b" | not shown | |
| 1110 [and] [SHIFT] [o] 36 [EXE] | not shown | `1110.` indicator `b` |

Example 3-5-17 – 23₈ OR 61₈ = 63₈

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Oct] [EXE] → "o" | not shown | |
| 23 [or] 61 [EXE] | not shown | `63.` indicator `o` |

Example 3-5-18 – 120₁₆ OR 1101₂ = 12D₁₆

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Hex] [EXE] → "h" | not shown | |
| 120 [or] [SHIFT] [b] 1101 [EXE] | not shown | `12d.` indicator `h` |

Example 3-5-19 – 1010₂ AND (A₁₆ OR 7₁₆) = 1010₂

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Bin] [EXE] → "b" | not shown | |
| 1010 [and] [(] [SHIFT] [h] A [or] [SHIFT] [h] 7 [)] [EXE] | not shown | `1010.` indicator `b` |

Example 3-5-20 – 5₁₆ XOR 3₁₆ = 6₁₆

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Hex] [EXE] → "h" | not shown | |
| 5 [SHIFT] [xor] 3 [EXE] | not shown | `6.` indicator `h` |

Example 3-5-21 – Negation of 1234₈

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Oct] [EXE] → "o" | not shown | |
| [Not] 1234 [EXE] | not shown | `7777776543.` indicator `o` |

Example 3-5-22 – Negation of 2FFFED₁₆

| Operation | Upper line | Display |
|-----------|------------|---------|
| [Hex] [EXE] → "h" | not shown | |
| [Not] 2 F F F E D [EXE] | not shown | `FFd00012.` indicator `h` |

---

## 3-6 Performing Statistical Calculations (printed p. 47)

The statistical functions simplify a wide variety of commonly used statistical operations. The actual formulas
used for internal statistical calculations are in Appendix C. Statistical calculations are divided into two types:
standard deviation, performed in the **SD mode**, and regression calculation, performed in the **LR mode**.

### Performing Standard Deviation (printed p. 47)

Once a set of data is input in the SD mode, you can calculate two types of standard deviation, the mean, the number
of data, the sum of the data, and the sum of squares of the data.

Some calculation results are automatically stored in certain constant memories; any values previously stored in
these memories are lost:

| Memory | Calculation Result |
|--------|--------------------|
| K1     | Sum of squares     |
| K2     | Sum of data        |
| K3     | Number of data items |

#### Inputting data (printed p. 47)

1. Press `[MODE] [×]` for the SD mode.
2. Press `[SHIFT] [Scl] [EXE]` to clear the statistical memories.
3. Input data items one-by-one by pressing the `[DT]` key after each input.

(Physical keys for [DT] and [Scl] are not stated on these pages.)

If you have a number of identical data items, you can input them as a group using one of two procedures.

Example 3-6-1 (manual "Example 1", p. 47) – Data: 10, 20, 20, 30

| Input | Display |
|-------|---------|
| 10 [DT] 20 [DT] [DT] 30 [DT] | not shown |

Each time you press `[DT]` without inputting a new data item, the previously input data item (here, 20) is input
again.

Example 3-6-2 (manual "Example 2", p. 48) – Data: 10, 20, 20, 20, 20, 20, 20, 30

| Input | Display |
|-------|---------|
| 10 [DT] 20 [SHIFT] [;] 6 [DT] 30 [DT] | not shown |

The value input after the semicolon (here, 6) tells the calculator how many times to repeat the previously input
data item (here, 20). (Physical key of [;] not stated on these pages.)

#### Deleting an input data item (printed p. 48)

The method used to delete data depends upon when and how the data were input. No displays are given.

| # | Keys already entered | To clear | Press |
|---|----------------------|----------|-------|
| Example 3-6-3 (Ex. 1) | 40 [DT] 20 [DT] 30 [DT] 50 [DT] | 50 (the last item) | [Cl] |
| Example 3-6-4 (Ex. 2) | 40 [DT] 20 [DT] 30 [DT] 50 [DT] | 20 | 20 [Cl] |
| Example 3-6-5 (Ex. 3) | 30 [DT] 50 [DT] 120 [SHIFT] [;] | 120 [SHIFT] [;] (not yet entered with DT) | [AC] |
| Example 3-6-6 (Ex. 4) | 30 [DT] 50 [DT] 120 [SHIFT] [;] 31 | 120 [SHIFT] [;] 31 (not yet entered with DT) | [AC] |
| Example 3-6-7 (Ex. 5) | 30 [DT] 50 [DT] 120 [SHIFT] [;] 31 [DT] | 120 [SHIFT] [;] 31 [DT] (the last input) | [Cl] |
| Example 3-6-8 (Ex. 6) | 50 [DT] 120 [SHIFT] [;] 31 [DT] 40 [DT] 30 [DT] | 120 [SHIFT] [;] 31 [DT] (earlier input) | 120 [SHIFT] [;] 31 [Cl] |

(The key is printed as `[cl]`, lowercase in the key cap; physical key not stated on these pages. `[AC]` is a black
key.)

#### Performing calculations (printed p. 49)

Perform the following operations in any sequence to display the results noted.

| Key Operation | Result | Physical key |
|---------------|--------|--------------|
| [SHIFT] [xσn] [EXE]    | Standard deviation σn   | [xσn] = [2] |
| [SHIFT] [xσn-1] [EXE]  | Standard deviation σn-1 | [xσn-1] = [3] |
| [SHIFT] [x̄] [EXE]      | Mean                    | [x̄] = [1] |
| [SHIFT] [K] [1] [EXE]  | Sum of squares          | [K] = [Prog] |
| [SHIFT] [K] [2] [EXE]  | Sum                     | |
| [SHIFT] [K] [3] [EXE]  | Number of data          | |

Example 3-6-9 – Data: 55, 54, 51, 55, 53, 53, 54, 52

| Operation | Upper line | Display |
|-----------|------------|---------|
| [MODE] [×] → "SD" | not shown | |
| [SHIFT] [Scl] [EXE] (Memory clear) | not shown | |
| 55 [DT] 54 [DT] 51 [DT] 55 [DT] 53 [DT] [DT] | not shown | |
| 54 [DT] 52 [DT] | not shown | `52.` (last input data item) |
| (Standard deviation σn) [SHIFT] [xσn] [EXE] | not shown | `1.316956719` |
| (Standard deviation σn-1) [SHIFT] [xσn-1] [EXE] | not shown | `1.407885953` |
| (Mean) [SHIFT] [x̄] [EXE] | not shown | `53.375` |
| (Number of data n) [SHIFT] [K] 3 [EXE] | not shown | `8.` |
| (Sum) [SHIFT] [K] 2 [EXE] | not shown | `427.` |
| (Sum of squares) [SHIFT] [K] 1 [EXE] | not shown | `22805.` |

Example 3-6-10 – "Deviation of unbiased variance for above data" (same data)

| Operation | Upper line | Display |
|-----------|------------|---------|
| [SHIFT] [xσn-1] [x²] [EXE] | not shown | `1.982142857` |

Example 3-6-11 – Difference between mean and each data item (same data)

| Operation | Upper line | Display |
|-----------|------------|---------|
| 55 [−] [SHIFT] [x̄] [EXE] | not shown | `1.625` |
| 54 [−] [SHIFT] [x̄] [EXE] | not shown | `0.625` |
| 51 [−] [SHIFT] [x̄] [EXE] | not shown | `-2.375` |
| ⋮ (continued for the other items) | | ⋮ |

Example 3-6-12 – x̄ and xσn-1 for the following data

| Class No. | Value | Frequency |
|-----------|-------|-----------|
| 1 | 110 | 10 |
| 2 | 130 | 31 |
| 3 | 150 | 24 |
| 4 | 170 | 2 |
| 5 | 190 | 3 |

| Operation | Upper line | Display |
|-----------|------------|---------|
| [SHIFT] [Scl] [EXE] | not shown | |
| 110 [SHIFT] [;] 10 [DT] | not shown | `110.` |
| 130 [SHIFT] [;] 31 [DT] | not shown | `130.` |
| 150 [SHIFT] [;] 24 [DT] | not shown | `150.` |
| 170 [DT] [DT] | not shown | `170.` |
| 190 [DT] [DT] [DT] | not shown | `190.` |
| [SHIFT] [K] 3 [EXE] | not shown | `70.` |
| [SHIFT] [x̄] [EXE] | not shown | `137.7142857` |
| [SHIFT] [xσn-1] [EXE] | not shown | `18.42898069` |

Note: after `[DT]` (also after `value [SHIFT] [;] count [DT]` and after repeated `[DT]`) the display shows the data
value (e.g. `110.`), not the count.

---

### Performing Regression Calculations (printed p. 50)

Once a set of data is input in the LR mode, you can perform linear, logarithmic, exponential and power regression.
Some calculation results are automatically stored in certain constant memories; any values previously stored in
these memories are lost:

| Memory | Calculation Result |
|--------|--------------------|
| K1 | Sum of squares of x-data |
| K2 | Sum of x-data |
| K3 | Number of data items |
| K4 | Sum of squares of y-data |
| K5 | Sum of y-data |
| K6 | Sum of x and y-data (Σxy) |

#### Linear Regression (printed p. 50)

##### Inputting data

1. Press `[MODE] [÷]` for the LR mode.
2. Press `[SHIFT] [Scl] [EXE]` to clear the statistical memories.
3. Input data pairs using the following operation:
   `<x-data> [SHIFT] [,] <y-data> [DT]`

(The separator key is drawn as a key with a small comma/dot "[,]" [?: comma vs. other punctuation, small glyph];
physical key not stated.)

If you have a number of identical data pairs, you can input them as a group using one of two procedures.

Example 3-6-13 (manual "Example 1", p. 50) – Data: 10/20, 20/30, 20/30, 40/50

| Input | Display |
|-------|---------|
| 10 [SHIFT] [,] 20 [DT] | not shown |
| 20 [SHIFT] [,] 30 [DT] | not shown |
| [DT] | not shown |
| 40 [SHIFT] [,] 50 [DT] | not shown |

Each time you press `[DT]` without inputting a new data pair, the previously input data pair (here, 20/30) is input
again.

Example 3-6-14 (manual "Example 2", p. 51) – Data: 10/20, 20/30, 20/30, 20/30, 20/30, 20/30, 40/50

| Input | Display |
|-------|---------|
| 10 [SHIFT] [,] 20 [DT] | not shown |
| 20 [SHIFT] [,] 30 [SHIFT] [;] 5 [DT] | not shown |
| 40 [SHIFT] [,] 50 [DT] | not shown |

The value input after the semicolon (here, 5) tells the calculator how many times to repeat the previously input
data pair (here, 20/30).

##### Deleting an input data pair (printed p. 51)

The method used to delete data depends upon when and how the data were input. No displays are given.

Example 3-6-15 (Ex. 1)
```
10 [SHIFT] [,] 40 [DT]
20 [SHIFT] [,] 20 [DT]
30 [SHIFT] [,] 30 [DT]
40 [SHIFT] [,] 50          (no DT)
```
To clear `40 [SHIFT] [,] 50`, press the `[AC]` key.

Example 3-6-16 (Ex. 2)
```
10 [SHIFT] [,] 40 [DT]
20 [SHIFT] [,] 20 [DT]
30 [SHIFT] [,] 30 [DT]
40 [SHIFT] [,] 50 [DT]
```
To clear `40 [SHIFT] [,] 50 [DT]` (the last pair), press the `[Cl]` key.

Example 3-6-17 (Ex. 3)
```
10 [SHIFT] [,] 40 [DT]
20 [SHIFT] [,] 20 [DT]
30 [SHIFT] [,] 30 [DT]
40 [SHIFT] [,] 50 [DT]
```
To clear `20 [SHIFT] [,] 20 [DT]` (an earlier pair), press `20 [SHIFT] [,] 20 [Cl]`.

##### Performing calculations (printed p. 52)

Perform the following operations in any sequence to display the results noted.

| Key Operation | Result | Physical key |
|---------------|--------|--------------|
| [SHIFT] [A] [EXE] | Constant term A | [A] = [7] |
| [SHIFT] [B] [EXE] | Regression coefficient B | [B] = [8] |
| [SHIFT] [r] [EXE] | Correlation coefficient r | [r] = [9] |
| [SHIFT] [x̂] [EXE] | Estimated value of x | [x̂] = [×] |
| [SHIFT] [ŷ] [EXE] | Estimated value of y | [ŷ] = [÷] |

(Linear regression formula is not stated on this page; regression is y = A + Bx implicitly. The value to estimate
from is typed before [SHIFT] [x̂] / [SHIFT] [ŷ], see example.)

Example 3-6-18 – Temperature and length of steel bar

| Temp. | Length |
|-------|--------|
| 10 °C | 1003 mm |
| 15 °C | 1005 mm |
| 20 °C | 1010 mm |
| 25 °C | 1011 mm |
| 30 °C | 1014 mm |

Covariance: (Σxy − n·x̄·ȳ) / (n − 1)

| Operation | Upper line | Display |
|-----------|------------|---------|
| [MODE] [÷] → "LR" | not shown | |
| [SHIFT] [Scl] [EXE] (Memory clear) | not shown | |
| 10 [SHIFT] [,] 1003 [DT] | not shown | `10.` |
| 15 [SHIFT] [,] 1005 [DT] | not shown | `15.` |
| 20 [SHIFT] [,] 1010 [DT] | not shown | `20.` |
| 25 [SHIFT] [,] 1011 [DT] | not shown | `25.` |
| 30 [SHIFT] [,] 1014 [DT] | not shown | `30.` |
| (Constant term A) [SHIFT] [A] [EXE] | not shown | `997.4` |
| (Regression coefficient B) [SHIFT] [B] [EXE] | not shown | `0.56` |
| (Correlation coefficient r) [SHIFT] [r] [EXE] | not shown | `0.982607368` |
| (Length at 18 °C) 18 [SHIFT] [ŷ] [EXE] | not shown | `1007.48` |
| (Temperature at 1000 mm) 1000 [SHIFT] [x̂] [EXE] | not shown | `4.642857143` |
| (Critical coefficient) [SHIFT] [r] [x²] [EXE] | not shown | `0.965517241` |
| (Covariance) [(] [SHIFT] [K] 6 [−] [SHIFT] [K] 3 [×] [SHIFT] [x̄] [×] [SHIFT] [ȳ] [)] [÷] [(] [SHIFT] [K] 3 [−] 1 [)] [EXE] | not shown | `35.` |

Notes: after `[DT]` in LR mode the display shows the x-data of the pair entered (`10.` …). The covariance key
sequence uses a `[ȳ]` key (mean of y) whose physical key is not stated on these pages [?]; it is printed with a
bar, distinct from `[ŷ]`.

#### Logarithmic Regression (printed p. 53)

The regression formula used for logarithmic regression is **y = A + B·ln x**.

##### Inputting data

1. Press `[MODE] [÷]` for the LR mode.
2. Press `[SHIFT] [Scl] [EXE]` to clear the statistical memories.
3. Input data pairs using the following operation:
   `[ln] <x-data> [SHIFT] [,] <y-data> [DT]`

If you have a number of identical data pairs, you can input them as a group using the two procedures described for
linear regression. Don't forget to press the `[ln]` key before inputting x-data.

##### Deleting an input data pair

Use the same procedures described for linear regression. Again, don't forget to press the `[ln]` key before
inputting x-data.

##### Performing calculations

Perform the following operations in any sequence to display the results noted.

| Key Operation | Result | Physical key |
|---------------|--------|--------------|
| [SHIFT] [A] [EXE] | Constant term A | [A] = [7] |
| [SHIFT] [B] [EXE] | Regression coefficient B | [B] = [8] |
| [SHIFT] [r] [EXE] | Correlation coefficient r | [r] = [9] |
| y [SHIFT] [x̂] [EXE] [SHIFT] [eˣ] [SHIFT] [Ans] [EXE] | Estimated value of x | [x̂] = [×] |
| [ln] x [SHIFT] [ŷ] [EXE] | Estimated value of y | [ŷ] = [÷] |

Other calculation results differ from those of linear regression:

| Linear Regression | Logarithmic Regression |
|-------------------|------------------------|
| Sum of x-data | Sum of logs of x-data |
| Sum of squares of x-data | Sum of squares of logs of x-data |
| Sum of x and y-data | Sum of y and logs of x-data |

Example 3-6-19 (printed p. 54)

| xi | yi |
|----|----|
| 29  | 1.6 |
| 50  | 23.5 |
| 74  | 38.0 |
| 103 | 46.4 |
| 118 | 48.9 |

| Operation | Upper line | Display |
|-----------|------------|---------|
| [MODE] [÷] → "LR" | not shown | |
| [SHIFT] [Scl] [EXE] | not shown | |
| [ln] 29 [SHIFT] [,] 1.6 [DT] | not shown | `3.36729583` |
| [ln] 50 [SHIFT] [,] 23.5 [DT] | not shown | `3.912023005` |
| [ln] 74 [SHIFT] [,] 38.0 [DT] | not shown | `4.304065093` |
| [ln] 103 [SHIFT] [,] 46.4 [DT] | not shown | `4.634728988` |
| [ln] 118 [SHIFT] [,] 48.9 [DT] | not shown | `4.770684624` |
| (Constant term A) [SHIFT] [A] [EXE] | not shown | `-111.1283976` |
| (Regression coefficient B) [SHIFT] [B] [EXE] | not shown | `34.02014749` |
| (Correlation coefficient r) [SHIFT] [r] [EXE] | not shown | `0.994013946` |
| (ŷ when xi = 80) [ln] 80 [SHIFT] [ŷ] [EXE] | not shown | `37.94879482` |
| (x̂ when yi = 73) 73 [SHIFT] [x̂] [EXE] [SHIFT] [eˣ] [SHIFT] [Ans] [EXE] | not shown | `224.1541314` |

Note: after `[DT]` the display shows ln x of the pair entered (x-data as stored).

#### Exponential Regression (printed p. 55)

The regression formula used for exponential regression is **y = A·e^(B·x)** (ln y = ln A + B·x).

##### Inputting data

1. Press `[MODE] [÷]` for the LR mode.
2. Press `[SHIFT] [Scl] [EXE]` to clear the statistical memories.
3. Input data pairs using the following operation:
   `<x-data> [SHIFT] [,] [ln] <y-data> [DT]`

If you have a number of identical data pairs, you can input them as a group using the two procedures described for
linear regression. Don't forget to press the `[ln]` key before inputting y-data.

##### Deleting an input data pair

Use the same procedures described for linear regression. Again, don't forget to press the `[ln]` key before
inputting y-data.

##### Performing calculations

| Key Operation | Result | Physical key |
|---------------|--------|--------------|
| [SHIFT] [eˣ] [SHIFT] [A] [EXE] | Constant term A | [A] = [7] |
| [SHIFT] [B] [EXE] | Regression coefficient B | [B] = [8] |
| [SHIFT] [r] [EXE] | Correlation coefficient r | [r] = [9] |
| [ln] y [SHIFT] [x̂] [EXE] | Estimated value of x | [x̂] = [×] |
| x [SHIFT] [ŷ] [EXE] [SHIFT] [eˣ] [SHIFT] [Ans] [EXE] | Estimated value of y | [ŷ] = [÷] |

Other calculation results differ from those of linear regression:

| Linear Regression | Exponential Regression |
|-------------------|------------------------|
| Sum of y-data | Sum of logs of y-data |
| Sum of squares of y-data | Sum of squares of logs of y-data |
| Sum of x and y-data | Sum of x and logs of y-data |

Example 3-6-20 (printed p. 56) – (LR mode assumed; the example starts with memory clear)

| xi | yi |
|----|----|
| 6.9  | 21.4 |
| 12.9 | 15.7 |
| 19.8 | 12.1 |
| 26.7 | 8.5 |
| 35.1 | 5.2 |

| Operation | Upper line | Display |
|-----------|------------|---------|
| [SHIFT] [Scl] [EXE] | not shown | |
| 6.9 [SHIFT] [,] [ln] 21.4 [DT] | not shown | `6.9` |
| 12.9 [SHIFT] [,] [ln] 15.7 [DT] | not shown | `12.9` |
| 19.8 [SHIFT] [,] [ln] 12.1 [DT] | not shown | `19.8` |
| 26.7 [SHIFT] [,] [ln] 8.5 [DT] | not shown | `26.7` |
| 35.1 [SHIFT] [,] [ln] 5.2 [DT] | not shown | `35.1` |
| (Constant term A) [SHIFT] [eˣ] [SHIFT] [A] [EXE] | not shown | `30.49758742` |
| (Regression coefficient B) [SHIFT] [B] [EXE] | not shown | `-0.049203708` |
| (Correlation coefficient r) [SHIFT] [r] [EXE] | not shown | `-0.997247351` |
| (ŷ when xi = 16) 16 [SHIFT] [ŷ] [EXE] [SHIFT] [eˣ] [SHIFT] [Ans] [EXE] | not shown | `13.87915739` |
| (x̂ when yi = 20) [ln] 20 [SHIFT] [x̂] [EXE] | not shown | `8.574868046` |

#### Power Regression (printed p. 57)

The regression formula used for power regression is **y = A·x^B** (ln y = ln A + B·ln x).

##### Inputting data

1. Press `[MODE] [÷]` for the LR mode.
2. Press `[SHIFT] [Scl] [EXE]` to clear the statistical memories.
3. Input data pairs using the following operation:
   `[ln] <x-data> [SHIFT] [,] [ln] <y-data> [DT]`

If you have a number of identical data pairs, you can input them as a group using the two procedures described for
linear regression. Don't forget to press the `[ln]` key before inputting x-data and y-data.

##### Deleting an input data pair

Use the same procedures described for linear regression. Again, don't forget to press the `[ln]` key before
inputting x-data and y-data.

##### Performing calculations

| Key Operation | Result | Physical key |
|---------------|--------|--------------|
| [SHIFT] [eˣ] [SHIFT] [A] [EXE] | Constant term A | [A] = [7] |
| [SHIFT] [B] [EXE] | Regression coefficient B | [B] = [8] |
| [SHIFT] [r] [EXE] | Correlation coefficient r | [r] = [9] |
| [ln] y [SHIFT] [x̂] [EXE] [SHIFT] [eˣ] [SHIFT] [Ans] [EXE] | Estimated value of x | [x̂] = [×] |
| [ln] x [SHIFT] [ŷ] [EXE] [SHIFT] [eˣ] [SHIFT] [Ans] [EXE] | Estimated value of y | [ŷ] = [÷] |

Other calculation results differ from those of linear regression:

| Linear Regression | Power Regression |
|-------------------|------------------|
| Sum of y-data | Sum of logs of y-data |
| Sum of squares of y-data | Sum of squares of logs of y-data |
| Sum of x and y-data | Sum of logs of x and y-data |

(Only the y-related sums are listed for power regression on p. 57, although x-data are also entered as logs.)

Example 3-6-21 (printed p. 58) – (LR mode assumed; the example starts with memory clear)

| xi | yi |
|----|----|
| 28 | 2410 |
| 30 | 3033 |
| 33 | 3895 |
| 35 | 4491 |
| 38 | 5717 |

| Operation | Upper line | Display |
|-----------|------------|---------|
| [SHIFT] [Scl] [EXE] | not shown | |
| [ln] 28 [SHIFT] [,] [ln] 2410 [DT] | not shown | `3.33220451` |
| [ln] 30 [SHIFT] [,] [ln] 3033 [DT] | not shown | `3.401197382` |
| [ln] 33 [SHIFT] [,] [ln] 3895 [DT] | not shown | `3.496507561` |
| [ln] 35 [SHIFT] [,] [ln] 4491 [DT] | not shown | `3.555348061` |
| [ln] 38 [SHIFT] [,] [ln] 5717 [DT] | not shown | `3.63758616` |
| (Constant term A) [SHIFT] [eˣ] [SHIFT] [A] [EXE] | not shown | `0.238801082` |
| (Regression coefficient B) [SHIFT] [B] [EXE] | not shown | `2.771866148` |
| (Correlation coefficient r) [SHIFT] [r] [EXE] | not shown | `0.998906256` |
| (ŷ when xi = 40) [ln] 40 [SHIFT] [ŷ] [EXE] [SHIFT] [eˣ] [SHIFT] [Ans] [EXE] | not shown | `6587.674743` |
| (x̂ when yi = 1000) [ln] 1000 [SHIFT] [x̂] [EXE] [SHIFT] [eˣ] [SHIFT] [Ans] [EXE] | not shown | `20.26225659` |

Note: after `[DT]` the display shows ln x of the pair entered.
