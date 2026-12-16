# Casio fx-5000F

Simulation of the CASIO fx-5000F scientific formula calculator (1987) with Java 27 and JavaFX 27.

![Casio fx-5000F: the built-in formula 62, the Doppler effect, with its result f = 528.3658537](docs/screenshot.png)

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
The picture at the top of this file is generated the same way:
`./mvnw test -Dtest=ScreenshotTest -Dscreenshot=docs/screenshot.png`.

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
| `"` / `[` / `]` | `ALPHA` and `Prog` / `.` / `EXP` |
| F1 / F2 / F3 / F4 | `SHIFT` / `ALPHA` / `MODE` / `hyp` |
| Enter | `EXE` |
| Backspace, Delete | `DEL` |
| Esc | `AC` |
| ← → | Cursor keys |
| Insert | `INS` |

Click the power switch on the left side of the case to switch the calculator off and on. Like the
original, it switches itself off about six minutes after the last key press; `AC` switches it on
again. Switching off loses the input line, but not the memory.

Angle unit, display format, calculation mode, the number system of the Base-n mode, the constant
memories K0–K9 and the answer memory are kept between runs, like the battery-backed memory of the
original.

## Built-in formulas

Enter the number of a formula (1 to 128) and press `FMLA`; `FMLA` alone moves to the next formula,
`SHIFT FMLA` to the previous one, also while a formula asks for values; after `AC` it recalls the same
formula again. The calculator asks for each
variable (`a?`) and shows its current value, 0 after the formula was recalled; type a new value and press
`EXE`, or just `EXE` to keep it. Results are labelled with their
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

Each formula has its own calculation mode: the one selected before `MODE 2`, or the one selected with
`MODE +`, `−`, `×` or `÷` while the list of the memories is shown. `Prog` switches the calculator to the
mode of the formula, and it stays there. In the SD and LR modes, `DT` and `Cl` can be part of a formula;
they end a statement and need no separator after them.

A statement can start with a message in quotation marks (`ALPHA Prog`), for example `"AREA"A×B`: it is shown
instead of the formula when the calculation pauses or ends there. A message alone shows the last value
again. The brackets `[` and `]` (`ALPHA .` and `ALPHA EXP`) can only be used in messages.

A formula can have 16 different variables, counted anew after each `◢` or `⌟`; one more is a `Mem ERROR`. An
error in a user formula shows its memory and the step (`P0    Ma ERROR`, `S= 7`); the cursor keys open the
formula there for correction.

## Number systems (Base-n)

`MODE −` selects the Base-n mode. `log`, `ln`, `√` and `x²` followed by `EXE` switch the standard number
system to binary, octal, decimal or hexadecimal (`b`, `o`, `d`, `h` on the display) and convert the
displayed value; with `SHIFT` they set the system of the next value only. The keys `x⁻¹`, `°'"`,
`hyp`, `sin`, `cos` and `tan` enter the hexadecimal digits A to F. `(−)` is `Neg`, `ENG` is `Not`,
`SHIFT ENG` is `xor`, `xⁿ` is `and` and `ˣ√` is `or`. Values are whole numbers; negative binary, octal
and hexadecimal values are two's complements of 10, 30 and 32 bits. Variables and user formulas work as in the
COMP mode; decimal places of a variable are cut off.

## Statistics (SD and LR)

`MODE ×` selects standard deviation, `MODE ÷` regression. `SHIFT AC EXE` (Scl) clears the statistical
memories. Data are entered with `DT` (the `ˣ√` key): `x DT`, in the LR mode `x SHIFT ( y DT`; `SHIFT )`
adds a frequency (`20 SHIFT ) 6 DT`), `DT` alone repeats the last datum, `Cl` (the `xⁿ` key) deletes
it or the datum typed before it. A variable in a typed datum is used with its current value; only a user formula
asks for it. `SHIFT 1` to `SHIFT 9` give x̄, xσn, xσn-1, ȳ, yσn, yσn-1, A, B and r,
`SHIFT ×` and `SHIFT ÷` the estimates x̂ and ŷ of the value before them. As on the original, the sums
are kept in the constant memories K1 to K6 (Σx², Σx, n, Σy², Σy, Σxy). Logarithmic, exponential and
power regression work by entering `ln x` and/or `ln y` as described in the owner's manual.

## Status

The simulation covers:

1. Decimal arithmetic, scientific functions and the COMP mode with memories and answer memory
2. Case, keyboard and LCD drawn in JavaFX; mouse and PC keyboard input; permanent memory
3. The 128 built-in formulas and the scientific constants
4. User formulas (WRT and PCL modes)
5. Base-n calculations, standard deviation (SD) and regression (LR)

`FMLA` in the WRT mode inserts the text of a built-in formula as it is displayed, of several parts the first
one. Like typed keys, it overwrites the steps at the cursor unless the insert mode (`INS`) is on. Not every text can be executed: some are equations (1 to 3) or use notations such as `nCx`.

## Releases

A release is a commit whose POM carries the version without `-SNAPSHOT`, with a tag `vX.Y.Z` on it (numbers only, as
jpackage requires). The next commit moves on to the next `-SNAPSHOT` version. The example releases `1.0.0` from an
up-to-date `main` without local changes; the quotes are needed in PowerShell.

1. Set the release version. The property `app.version` in `pom.xml` never has the suffix `-SNAPSHOT` and must already
   be the same version; if not, set it as in step 4.

   ```
   ./mvnw versions:set "-DnewVersion=1.0.0" "-DgenerateBackupPoms=false"
   ```

2. Check the build.

   ```
   ./mvnw verify
   ```

3. Commit and tag.

   ```
   git commit -am "Release 1.0.0"
   git tag v1.0.0
   ```

4. Set the next development version and commit it.

   ```
   ./mvnw versions:set "-DnewVersion=1.0.1-SNAPSHOT" "-DgenerateBackupPoms=false"
   ./mvnw versions:set-property "-Dproperty=app.version" "-DnewVersion=1.0.1" "-DgenerateBackupPoms=false"
   git commit -am "Start development of 1.0.1"
   ```

5. Push the branch and the tag.

   ```
   git push origin main v1.0.0
   ```

The tag starts the workflow `.github/workflows/release.yml`. It stops if the tag, the version of the project and
`app.version` differ. Otherwise it builds and tests the application with `-Ppackage` on Windows (x64) and Linux (x64),
and publishes a GitHub release with the two ZIPs `casio-fx5000f-X.Y.Z-win.zip` and `casio-fx5000f-X.Y.Z-linux.zip`.
The ZIPs contain the application folder with its own Java runtime; nothing needs to be installed. They are not signed.

Afterwards, complete the release notes on GitHub: the generated ones list only pull requests. If the workflow fails
because of the code or the configuration, fix it and release the next version instead of moving the tag.

## License

MIT, see `LICENSE`. CASIO is a trademark of CASIO Computer Co., Ltd.; this project is not affiliated
with CASIO.
