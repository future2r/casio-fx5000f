# Casio fx-5000F

Simulation of the CASIO fx-5000F scientific formula calculator (1987) with Java 27 and JavaFX 27.
Features and controls: `README.md`.

## Build

- Maven Wrapper (Maven 3.10.3). Maven runs on JDK 27 (`JAVA_HOME`); compiling, tests, `exec:exec`,
  jlink and jpackage use the JDK 27 toolchain from `~/.m2/toolchains.xml`.
- `mvnw verify`: compiles with `-Xlint:all -Werror`, runs Checkstyle (`config/checkstyle/checkstyle.xml`,
  also on test code), all tests, and javadoc with doclint on the main code (every public and
  protected element needs a complete doc comment; warnings fail the build).
- `mvnw compile exec:exec`: starts the application.
- `mvnw -Ppackage package`: runtime image `target/image` (jlink), application folder `target/dist`
  (jpackage) and a ZIP of it.
- Project-specific values go into the POM's "Project" properties and the dependencies. All plugin
  and library versions are pinned as
  properties ("Libraries", "Plugins"); check for updates with `mvnw versions:display-plugin-updates versions:display-property-updates`.

## Rules

- Never start the application without asking first: it opens a window on the user's PC.
- Run `mvnw verify` before every commit and commit only if it passes. Then review the diff for
  leftovers (debug output, commented-out code, missing tests).
- Code, identifiers, Javadoc and all documentation are in English.
- Doc comments are Markdown only (`///`, JEP 467); never write `/** */`.
- Local variables use `var` wherever the type stays exactly the same (not with `null`, lambdas,
  array initializers, numeric widening or boxing).
- `final` wherever possible: local variables, parameters and catch parameters that are not reassigned. Every instance field is accessed with `this.` (Checkstyle enforces both).
- Entry point: `Main` in the root package only launches the application; the JavaFX application class is `<Name>App`.
- Settings are stored with `java.util.prefs` under the node `name/ulbricht/<artifactId>`; tests use the in-memory preferences factory.
- Text files follow `.editorconfig`.

## Project specifics

- Module and root package `name.ulbricht.casio.fx5000f`, application class `CasioFx5000fApp`.
- This is a behavioural simulation, not a firmware emulation: behaviour, display texts, error messages,
  precedence and the 128 built-in formulas follow the joint fx-1000F/fx-5000F owner's manual in
  `Documentation/` (scanned manual, reference photo and feature notes; the directory is not committed).
- `Documentation/spec/*.md` are text transcriptions of the scanned manual (chapters 2–5, appendices A–C,
  formula library); read them instead of the scans. Check doubtful digits against the scan (1÷3 shows
  `0.333333333`).
- Every worked example of the manual becomes a test: key sequence in, expected display out
  (`Keys` in src/test parses sequences like `SHIFT sin 0.5 EXE`).
- Numbers: inputs 10 digits, internal values rounded to 12 significant digits after every operation
  (`Precision.internal`), display rounded to 10 significant digits and then cut to 10 digit positions.
  An operator after a result continues with the displayed value (`Formatter.literal`).
- Evaluation (`Evaluator`) works with a numeric stack of 8 and an operation stack of 20 levels like the
  original; errors point at the step that triggered the failing operation.
- Built-in formulas: `src/main/resources/.../engine/formulas.txt`, format in its header comment of
  `FormulaLibrary` and in `Documentation/spec/library-format.md`; formulas are written in the display
  characters and parsed by `ProgramParser` (constants in braces, indices as `₀`–`₉`, `⁻¹`/`^`/`e^` are
  normalized to the single-cell display characters U+E000, `xʸ` and U+E001). Each part has a display,
  prompted variables in the manual's order and a program; a `:`-separated statement shows a result,
  `⌟` hides it.
- `FormulaExamplesTest` replays every formula example of the manual from
  `src/test/resources/.../engine/formula-examples.txt` (one line per printed display; results may
  differ by ±1 in the last digit, the precision the manual states).
- Every character shown on the upper display needs a glyph in `DotFont` (`DotFontTest` checks it);
  index letters (small capitals, subscript letters, see `engine.Characters`) fall back to a shrunk
  base letter.
- Programs: the input line, a user formula (`Prog n`) and a built-in formula all run through
  `Worksheet.start/resume`. Built-in parts prompt their listed inputs; other programs prompt every
  variable a statement reads that is not yet known (`:` keeps known values, `◢` and `⌟` clear them).
  `Calculator` is only the public side: `Keyboard` finds out what a key means (with the `Modifiers` pressed before
  it), `Worksheet` holds the state and does it, `Display` derives what is shown. `InputLine` is a line with its
  cursor, `Execution` a running `Program` with the formula shown. `Program` goes through the statements
  (separators, messages in quotation marks, variables to ask for, at most 16 per section), `Processor` carries
  them out and holds the settings and memories, `KeyTokens` maps keys to tokens. Recalling a built-in formula clears its inputs.
- Base-n (`Radix`, `BaseNEvaluator`): whole numbers, 32-bit intermediate results, two's complement
  of 10/30/32 bits for binary/octal/hexadecimal; hexadecimal B and D are shown as `b`/`d`. Variables,
  assignments and the stack limits are the same as in `Evaluator`.
- Statistics (`Statistics`) keep their sums in K1–K6 like the original and round every operation to
  12 digits. Regressions on `ln` data match the manual only to about 10⁻⁷ (the original's ln/eˣ differ
  in the last digits); `StatisticsTest` checks those with a relative tolerance.
- User formulas P0–PB share 675 steps (one step per key operation); they and the variables are part
  of `engine.Memory` and are stored by `PermanentMemory` with `StepCodec` (token names, `L:<letter>`) after
  the name of the formula's calculation mode (`UserFormula`); a text without a mode is read as a free memory.
  `Prog` switches to the formula's mode. Errors in them show the memory and the step (`Worksheet.Place`).
- The case, keys and LCD are drawn in JavaFX on one canvas (`ui.CalculatorView`); the photo is only a
  template and must never be shipped. Coordinates are photo pixels of the case (1206 × 2178, `CaseLayout`);
  key labels use the markup described in `KeySpec`. The upper LCD line uses the 5×7 font in `DotFont`.
- Look at the UI without opening a window: `mvnw test -Dtest=ScreenshotTest -Dshots=<directory>`.
- `docs/screenshot.png` (top of `README.md`) is generated by
  `mvnw test -Dtest=ScreenshotTest -Dscreenshot=docs/screenshot.png`; never edit it by hand; after
  visible changes to the case or the display, regenerate it and commit it.
- Settings and the permanent memory (`engine.Memory`: angle unit, format, mode, number system, K0–K9, Ans,
  variables, user formulas) live in the preferences node `name/ulbricht/casio-fx5000f` (`PermanentMemory`,
  saved when the application stops); `InMemoryPreferencesFactory` (src/test) is set via `test.jvm.options`.
- Icons are generated by `tools/IconGenerator.java`; never edit the PNG/ICO/ICNS files by hand; after
  changing the motif, run the generator and commit its output.
