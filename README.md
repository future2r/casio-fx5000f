# Casio fx-5000F

Simulation of the CASIO fx-5000F scientific formula calculator (1987) with Java 27 and JavaFX 27.

The fx-5000F is an algebraic scientific calculator with a 10-digit mantissa and a two-digit exponent,
128 built-in formulas from mathematics, physics, electronics and engineering, 675 steps of user formula
memory and permanent memory. The simulation reproduces its behaviour as described in the owner's
manual; it does not emulate the original firmware.

## Requirements

- JDK 27, with `JAVA_HOME` pointing to it: Maven runs on it.
- An entry for this JDK in `~/.m2/toolchains.xml`: compiling, testing, running and packaging use it.

  ```xml
  <toolchains>
      <toolchain>
          <type>jdk</type>
          <provides>
              <version>27</version>
          </provides>
          <configuration>
              <jdkHome>/path/to/jdk-27</jdkHome>
          </configuration>
      </toolchain>
  </toolchains>
  ```

Maven itself is provided by the Maven Wrapper.

## Build and run

| Command | Result |
|---|---|
| `./mvnw verify` | Compiles (warnings are errors), checks the code style with Checkstyle, runs the tests, checks the Javadoc for completeness |
| `./mvnw compile exec:exec` | Starts the calculator |
| `./mvnw -Ppackage package` | Runtime image (`target/image`), application folder (`target/dist/Casio fx-5000F`) and its ZIP |

On Windows use `mvnw.cmd` instead of `./mvnw`.

Render the calculator in a few states as PNG: `./mvnw test -Dtest=ScreenshotTest -Dshots=<directory>`.

## Controls

Click the keys with the mouse, or use the PC keyboard:

| PC key | Calculator key |
|---|---|
| `0`–`9`, `.` or `,` | Digits and decimal point |
| `+` `-` `*` `/` `(` `)` | Arithmetic and parentheses |
| `^` | `xʸ` |
| `e` / `p` | `EXP` / `π` |
| `s` `c` `t` | `sin` `cos` `tan` |
| `l` / `n` | `log` / `ln` |
| `r` / `q` / `i` / `!` | `√` / `x²` / `x⁻¹` / `x!` |
| `h` | `hyp` |
| `~` | `(−)` |
| `>` / `k` | `→` / constant memory `K` |
| `a` | `Ans` |
| `:` | `:` |
| `m` / `f` | `MODE` / `FMLA` |
| `A`–`Z` / `=` | `ALPHA` and the letter / `=` |
| F1 / F2 / F3 / F4 | `SHIFT` / `ALPHA` / `MODE` / `hyp` |
| Enter | `EXE` |
| Backspace, Delete | `DEL` |
| Esc | `AC` |
| ← → | Cursor keys |
| Insert | `INS` |

Angle unit, display format, the constant memories K0–K9 and the answer memory are kept between runs,
like the battery-backed memory of the original.

## Built-in formulas

Enter the number of a formula (1 to 128) and press `FMLA`; `FMLA` alone moves to the next formula,
`SHIFT FMLA` to the previous one. The calculator asks for each variable (`a?`) and shows its current
value; type a new value and press `EXE`, or just `EXE` to keep it. Results are labelled with their
variable (`x=`); `Disp` and ◄ mean that further results follow on `EXE`. `SHIFT ◀` (LOOK) switches
between the formula and the value being typed, the cursor keys shift a long formula, `MODE 1` or `AC`
cancels it. The scientific constants are entered with `ALPHA ln` followed by `1`–`9`, `+`, `−`, `×`
or `÷`.

The formulas, their programs and the order of the prompts follow the formula library of the owner's
manual; every worked example of the manual is part of the tests.

## User formulas

Letters are entered with `ALPHA` and the key carrying the letter in red (on the PC keyboard: the
capital letter); `ALPHA :` (SML) gives a lower case letter, `ALPHA ENG` (GREEK) a Greek letter,
`ALPHA log`, `ALPHA √` and `ALPHA x²` an index digit, capital or lower case letter for the name before
it, `SHIFT ALPHA` locks the letters. `SHIFT (−)` enters `=`.

A formula such as `M=(A+B)/2` can be executed directly with `EXE`: the calculator asks for `A` and
`B`. To keep it, `MODE 2` (WRT) shows the twelve formula memories P0 to PB and the free steps of the
675; select a memory with the cursor keys, press `EXE`, write the formula (`FMLA` inserts the built-in
formula recalled before) and store it with `MODE 1`. `Prog 0 EXE` executes P0. In `MODE 3` (PCL),
`AC` deletes the selected formula and `SHIFT DEL` all of them. Formulas are separated by `:` (pause,
values kept), `◢` (pause, values asked for again) or `⌟` (no pause). User formulas and the values of
the variables are kept between runs.

## Status

Manual calculations in the COMP mode, the built-in formulas and user formulas work. Planned in this
order:

1. Decimal arithmetic, scientific functions and the COMP mode with memories and answer memory (done)
2. Case, keyboard and LCD drawn in JavaFX; mouse and PC keyboard input; permanent memory (done)
3. The 128 built-in formulas and the scientific constants (done)
4. User formulas (WRT and PCL modes) (done)
5. Base-n calculations, standard deviation (SD) and regression (LR)

## License

MIT, see `LICENSE`. CASIO is a trademark of CASIO Computer Co., Ltd.; this project is not affiliated
with CASIO.
