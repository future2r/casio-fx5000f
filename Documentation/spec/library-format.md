# Format of the formula library and example files

## Program syntax (used for display texts and programs)

A program is written in the characters the calculator shows; it is parsed into input steps.

- Numbers: digits and `.` (no exponent notation; write 0.001, not 1E-3).
- Operators: `+` `-` `×` `/`; multiplication may be omitted (`2ab`, `mrω²`, `2πf`). A `-` where an
  operand is expected (at the start, after `(`, `=`, an operator or a function) is the negative sign.
- `^` power xʸ (`x^(1/3)`), superscript digits `²` (square) and `³` etc. (whole powers),
  `⁻¹` reciprocal, `!` factorial.
- Functions, each WITH ONE TRAILING SPACE except the symbols: `sin ` `cos ` `tan ` `sin⁻¹ ` `cos⁻¹ `
  `tan⁻¹ ` `sinh ` `cosh ` `tanh ` `sinh⁻¹ ` `cosh⁻¹ ` `tanh⁻¹ ` `log ` `ln ` `Abs `, and without space:
  `√` `³√` `10^` `e^` (`e^` = eˣ). Root of degree n: `nˣ√x`.
- `π`, `(`, `)`.
- Variables: one letter (Latin A–Z, a–z, or Greek such as θ ω λ ρ σ φ μ ε α β γ δ η τ ψ, or ℓ),
  optionally followed by subscript digits `₀`–`₉` (write `v₂`, `a₁`, `f₀` — never plain digits for
  an index). Each variable letter is a separate variable: `ab` is a×b.
- Scientific constants in braces: `{c}` `{h}` `{G}` `{e}` `{me}` `{u}` `{NA}` `{k}` `{Vm}` `{g}` `{R}`
  `{ε0}` `{μ0}`. They are shown on the display as their symbol (c, h, G, e, me, u, Nᴀ, k, Vm, g, R,
  ε₀, μ₀) and are never prompted.
- Assignment: `name=expression` at the start of a statement. Statements are separated by `:`.
  Every statement of a program is executed in turn; each shows its result as `name=` value, all but
  the last with the Disp indicator, waiting for EXE.
- The calculation order is the calculator's: x/2a means x/(2·a) (omitted multiplication before a
  variable, π or `(` binds stronger than `/`), `sin 2A` is sin(2A), `√a²` is √(a²), `-x²` is -(x²),
  powers bind stronger than functions written before their argument. Add parentheses whenever unsure.

## Library file

One block per formula, blocks separated by an empty line:

```
# <number> <title as printed>
@ <display program: the formula exactly as the calculator shows it on the upper line, complete
  (not cut at 14 characters), in the program syntax above>
? <variables prompted at the start of this part, in the order of the manual's example, separated by
  single spaces; omit the line if none are prompted>
= <executed program, if it differs from the display program>
@ <display program of the next part, if the formula has several parts>
? ...
= ...
```

- A formula whose display text changes during execution (e.g. formula 9: `r=…`, then `θ=…`) has one
  `@` part per display text; values entered in an earlier part are kept. The listed variables of a
  part are always prompted, showing their current value.
- A formula whose parts are executed in a cycle (formula 7: after the last part, EXE starts the
  first part again) has the title line `#* <number> <title>`; every part's result then shows Disp.
- Dummy outputs like `d= 0.` of formulas 1–3 are a statement `d=0` at the start of the program.
- The display program must reproduce what the manual shows on the upper line, character for
  character, as far as it is visible; complete it beyond the visible 14 characters from the formula
  in the box.

## Example file

One block per formula:

```
# <number>
<keys> | <upper> | <label> | <lower> | <Disp or empty>
```

- keys: separated by spaces; numbers as written (`522`, `1.2`, `.5`); key names `AC` `EXE` `FMLA`
  `SHIFT` `MODE` `ALPHA` `ln` `(-)` `EXP` `ENG` `x²` `◀` `▶` (cursor keys; `SHIFT ◀` is LOOK) `+` `-`
  `×` `÷` `(` `)`. Constants: `ALPHA ln` followed by the key: c=`1` h=`2` G=`3` e=`4` me=`5` u=`6`
  NA=`7` k=`8` Vm=`9` g=`+` R=`-` ε0=`×` μ0=`÷`.
- One line per display box of the manual, in order; steps without a printed display (like
  `MODE 4 EXE`) get `-` in all four display columns.
- upper: the visible upper line exactly as printed (at most 14 characters), in the program syntax
  conventions (subscript digits as `₀`–`₉`, `sin ` with its space, constants as their symbol).
- label: the small field at the left of the lower line, e.g. `f₀?`, `a=`, `x=` (no padding).
- lower: the number as printed, e.g. `0.`, `528.3658537`, `-1.5`, exponent after `^` like
  `1.234^-05` or `68.48938267^03`.
- last column: `Disp` if the Disp indicator is shown, else empty.
