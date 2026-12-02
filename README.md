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
| F1 / F2 / F3 / F4 | `SHIFT` / `ALPHA` / `MODE` / `hyp` |
| Enter | `EXE` |
| Backspace, Delete | `DEL` |
| Esc | `AC` |
| ← → | Cursor keys |
| Insert | `INS` |

Angle unit, display format, the constant memories K0–K9 and the answer memory are kept between runs,
like the battery-backed memory of the original.

## Status

Manual calculations in the COMP mode work. Planned in this order:

1. Decimal arithmetic, scientific functions and the COMP mode with memories and answer memory (done)
2. Case, keyboard and LCD drawn in JavaFX; mouse and PC keyboard input; permanent memory (done)
3. The 128 built-in formulas
4. User formulas (WRT and PCL modes) and scientific constants
5. Base-n calculations, standard deviation (SD) and regression (LR)

## License

MIT, see `LICENSE`. CASIO is a trademark of CASIO Computer Co., Ltd.; this project is not affiliated
with CASIO.
