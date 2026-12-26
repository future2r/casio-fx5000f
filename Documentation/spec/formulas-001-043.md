# CASIO fx-1000F/fx-5000F Formula Library, formulas 1-43

Conventions: in the upper (dot-matrix) line, digits printed as small/lowered characters after a letter (subscripts) are written as plain digits (e.g. `a1x`), as on the display; a raised `2`/`3` is written `²`/`³`. The dot-matrix `x` is printed in a χ-like shape and written `x`. Slashed zeros are written `0`. Indicator `[D]` = small boxed "D" printed above the right end of the lower line (angle unit / mode indicator); `[Disp]` = small boxed "Disp" printed between the two lines; `◀` = small triangle at the left end of the lower line; `→` = arrow at the right end of the upper line (text continues to the right).

## 1. Quadratic Equation Solution (printed p. 80)
- Formula: a*x^2 + b*x + c = 0   (a ≠ 0   b^2 - 4*a*c ≧ 0)
- Variables: a, b, c: constants (no separate variable list printed; text names constants a, b and c).
- Purpose: The quadratic equation can be solved when constants a, b and c are known.
- Example: Solve: 2x^2 + x - 10 = 0
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 1 [FMLA]` | `ax²+bx+c=0` | `a? \| 0.` | [D] above number. (Recall quadratic equation solution.) |
| `2 [EXE]` | `ax²+bx+c=0` | `b? \| 0.` | [D] above number. (Enter value for a.) |
| `1 [EXE]` | `ax²+bx+c=0` | `c? \| 0.` | [D] above number. (Enter value for b.) |
| `[(-)] 10 [EXE]` | `ax²+bx+c=0` | `d= \| 0.` | [Disp] below the "c" of upper line; [D] above number; ◀ at left of lower line. (Enter value for c.) |
| `[EXE]` | `ax²+bx+c=0` | `x= \| 2.` | [Disp]; [D]; ◀ at left of lower line. (d is a dummy.) |
| `[EXE]` | `ax²+bx+c=0` | `x= \| -2.5` | [D] above number; no ◀, no [Disp]. |

- Remarks: d is a dummy variable (output d= 0. before the solutions). Two solutions x are output one after another with [EXE].

## 2. Simultaneous Linear Equation with Two Unknowns (printed p. 81)
- Formula: { a_1*x + b_1*y = c_1 ; a_2*x + b_2*y = c_2 }   (a_1 b_1 c_1 / a_2 b_2 c_2 ... are constants ; a_1*b_2 - b_1*a_2 ≠ 0)
- Variables: a_1, b_1, c_1, a_2, b_2, c_2: constants; x, y: unknowns.
- Purpose: The simultaneous linear equation with two unknowns can be solved when a_1, b_1, c_1, a_2, b_2 and c_2 are known.
- Example: Solve: 3x + 2y = 17 ; 5x + 4y = 26
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 2 [FMLA]` | `a1x+b1y=c1 a2x` | `a1? \| 0.` | [D] above number; → at right end of upper line. (Recall simultaneous linear equation with two unknowns.) |
| `3 [EXE]` | `a1x+b1y=c1 a2x` | `b1? \| 0.` | [D]; →. (Enter value for a1.) |
| `2 [EXE]` | `a1x+b1y=c1 a2x` | `c1? \| 0.` | [D]; →. (Enter value for b1.) |
| `17 [EXE]` | `a1x+b1y=c1 a2x` | `a2? \| 0.` | [D]; →. (Enter value for c1.) |
| `5 [EXE]` | `a1x+b1y=c1 a2x` | `b2? \| 0.` | [D]; →. (Enter value for a2.) |
| `4 [EXE]` | `a1x+b1y=c1 a2x` | `c2? \| 0.` | [D]; →. (Enter value for b2.) |
| `26 [EXE]` | `a1x+b1y=c1 a2x` | `d= \| 0.` | [Disp] below "=c" of upper line; [D]; →; ◀ at left of lower line. (Enter value for c2.) |
| `[EXE]` | `a1x+b1y=c1 a2x` | `x= \| 8.` | [Disp]; [D]; →; ◀. (d is a dummy.) |
| `[EXE]` | `a1x+b1y=c1 a2x` | `y= \| -3.5` | [D]; →; no ◀, no [Disp]. |

- Remarks: d is a dummy (output d= 0. before the results).

## 3. Simultaneous Linear Equation with Three Unknowns (printed p. 83)
- Formula: { a_1*x + b_1*y + c_1*z = d_1 ; a_2*x + b_2*y + c_2*z = d_2 ; a_3*x + b_3*y + c_3*z = d_3 }   (a_1*b_2*c_3 + b_1*c_2*a_3 + c_1*b_3*a_2 - c_1*b_2*a_3 - b_1*a_2*c_3 - a_1*b_3*c_2 ≠ 0)
- Variables: a_1, b_1, c_1, d_1, a_2, b_2, c_2, d_2, a_3, b_3, c_3, d_3: constants; x, y, z: unknowns.
- Purpose: The simultaneous linear equation with three unknowns can be solved when a_1, b_1, c_1, d_1, a_2, b_2, c_2, d_2, a_3, b_3, c_3 and d_3 are known.
- Example: Solve: { 4x + y - 2z = -1 ; x + 6y + 3z = 1 ; -5x + 4y + z = -7 }
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 3 [FMLA]` | `a1x+b1y+c1z=d1` | `a1? \| 0.` | [D] above number; → at right end of upper line. (Recall simultaneous linear equation with three unknowns.) |
| `4 [EXE]` | `a1x+b1y+c1z=d1` | `b1? \| 0.` | [D]; →. (Enter value for a1.) |
| `1 [EXE]` | `a1x+b1y+c1z=d1` | `c1? \| 0.` | [D]; →. (Enter value for b1.) |
| `[(-)] 2 [EXE]` | `a1x+b1y+c1z=d1` | `d1? \| 0.` | [D]; →. (Enter value for c1.) |
| `[(-)] 1 [EXE]` | `a1x+b1y+c1z=d1` | `a2? \| 0.` | [D]; →. (Enter value for d1.) |
| `1 [EXE]` | `a1x+b1y+c1z=d1` | `b2? \| 0.` | [D]; →. (Enter value for a2.) |
| `6 [EXE]` | `a1x+b1y+c1z=d1` | `c2? \| 0.` | [D]; →. (Enter value for b2.) |
| `3 [EXE]` | `a1x+b1y+c1z=d1` | `d2? \| 0.` | [D]; →. (Enter value for c2.) |
| `1 [EXE]` | `a1x+b1y+c1z=d1` | `a3? \| 0.` | [D]; →. (Enter value for d2.) |
| `[(-)] 5 [EXE]` | `a1x+b1y+c1z=d1` | `b3? \| 0.` | [D]; →. (Enter value for a3.) |
| `4 [EXE]` | `a1x+b1y+c1z=d1` | `c3? \| 0.` | [D]; →. (Enter value for b3.) |
| `1 [EXE]` | `a1x+b1y+c1z=d1` | `d3? \| 0.` | [D]; →. (Enter value for c3.) |
| `[(-)] 7 [EXE]` | `a1x+b1y+c1z=d1` | `d= \| 0.` | [Disp] below "y+c"; [D]; →; ◀ at left of lower line. (Enter value for d3.) |
| `[EXE]` | `a1x+b1y+c1z=d1` | `x= \| 1.` | [Disp]; [D]; →; ◀. (d is a dummy.) |
| `[EXE]` | `a1x+b1y+c1z=d1` | `y= \| -1.` | [Disp]; [D]; →; ◀. |
| `[EXE]` | `a1x+b1y+c1z=d1` | `z= \| 2.` | [D]; →; no ◀, no [Disp]. |

- Remarks: d is a dummy (output d= 0. before the results).

## 4. Cosine Theorem (printed p. 85)
- Formula: a^2 = b^2 + c^2 - 2*b*c*cos θ  →  a = sqrt(b^2 + c^2 - 2*b*c*cos θ)   (b, c > 0, 0° < θ < 180°)
- Variables: a, b and c are sides of a triangle. θ is adjoining angle. (text inside the box)
- Purpose: The cosine theorem is used when the lengths of two sides of a triangle and their adjoining angle are known to determine the length of the remaining side.
- Example: Two sides of a triangle are b = 15cm and c = 9.5cm. The angle formed by these two sides is θ = 62.3 degrees. Determine the length of the remaining side a.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4]` | (no display shown) | | (Degree) — printed without [EXE] here, unlike the other formulas (`[MODE] [4] [EXE]`). |
| `[AC] 4 [FMLA]` | `a=√(b²+c²-2bcc[?]` | `b? \| 0.` | [D] above number; → at right end of upper line. (Recall cosine theorem.) |
| `15 [EXE]` | `a=√(b²+c²-2bcc[?]` | `c? \| 0.` | [D]; →. (Enter value for b.) |
| `9.5 [EXE]` | `a=√(b²+c²-2bcc[?]` | `A? \| 0.` | [D]; →. (Enter value for c.) Note: θ is prompted as capital `A`. |
| `62.3 [EXE]` | `a=√(b²+c²-2bcc[?]` | `a= \| 13.51924617` | [D]; →; no ◀. (Enter value for θ.) |

- Remarks: The last visible character of the upper line, after `2bc`, is a bolder "c"-shaped glyph, printed in all four displays: probably the first character of `cos` cut off at the display width (or a special glyph). θ is stored in variable A.

## 5. Heron's Formula (printed p. 86)
- Formula: S = sqrt(s*(s - a)*(s - b)*(s - c)) ,  s = (a + b + c)/2   (a + b > c > 0 ; b + c > a > 0 ; c + a > b > 0)
- Variables: a, b and c are sides of a triangle. (S: area, s: half the perimeter, not named in the text)
- Purpose: Heron's formula is used to calculate the area of a triangle for which the lengths of its three sides are known.
- Example: Determine the area of a triangle with the three sides a = 12cm, b = 8cm, c = 17cm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 5 [FMLA]` | `S=√(s(s-a)(s-b` | `a? \| 0.` | [D] above number; → at right end of upper line. (Recall Heron's formula.) |
| `12 [EXE]` | `S=√(s(s-a)(s-b` | `b? \| 0.` | [D]; →. (Enter value for a.) |
| `8 [EXE]` | `S=√(s(s-a)(s-b` | `c? \| 0.` | [D]; →. (Enter value for b.) |
| `17 [EXE]` | `S=√(s(s-a)(s-b` | `s= \| 18.5` | [Disp] below "-a"; [D]; →; ◀ at left of lower line. Label is lowercase s. (Enter value for c.) |
| `[EXE]` | `S=√(s(s-a)(s-b` | `S= \| 43.51939223` | [D]; →; no ◀. Label is capital S. |

- Remarks: Intermediate result s (half perimeter) is shown first with [Disp]; press [EXE] again for S.

Note on function tokens: function names such as `sin`, `cos`, `tan⁻¹` are printed in the dot-matrix line in a bolder style (they are single function tokens followed by a space). In formula 4 only the first, bold "c" of `cos` fits into the display width.

## 6. Area of a Triangle (printed p. 87)
- Formula: S = (1/2)*b*c*sin A   (0° < A < 180°)
- Variables: b and c are sides of a triangle. A is adjoining angle. (text inside the box; S: area)
- Purpose: This equation is used to calculate the area of a triangle when the lengths of two sides and their adjoining angle are known.
- Example: Determine the area of a triangle when two sides measure b = 15cm and c = 9.5cm, with the adjoining angle to the two sides being A = 62.3 degrees.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | | (Degree) |
| `[AC] 6 [FMLA]` | `S=bcsin A/2` | `b? \| 0.` | [D] above number; no arrow. (Recall area of a triangle.) |
| `15 [EXE]` | `S=bcsin A/2` | `c? \| 0.` | [D]. (Enter value for b.) |
| `9.5 [EXE]` | `S=bcsin A/2` | `A? \| 0.` | [D]. (Enter value for c.) |
| `62.3 [EXE]` | `S=bcsin A/2` | `S= \| 63.08429584` | [D]; no [Disp]. (Enter value for A.) |

- Remarks: none.

## 7. Sine Theorem (1) (printed p. 88)
- Formula: a / sin A = 2R   (0° < A < 180° ; a > 0, R > 0)
  Programmed as three formulas: ① a = 2R*sinA ; ② R = a/sinA ; ③ A = sin^-1(a/2R)  (with ③ the calculated range of A is 0° < A ≦ 90°)
- Variables: a is one side of a triangle, A is its opposite angle, R is a radius of circumscribed circle (text inside the box).
- Purpose: This calculator is programmed with the following three formulas. ① a = 2R・sinA: uses the sine theorem to calculate the length of the side opposite a known angle. ② R = a/sinA: calculates the radius of a circle that circumscribes a triangle for which the length of one side and the angle opposite the side are known. ③ A = sin^-1(a/2R): calculates the angle of a triangle for which the length of the side opposite the angle and the radius of a circle that circumscribes the triangle are known. With this formula, the calculated range of A is: 0° < A ≦ 90°.
- Example: Triangle ABC is inscribed within a circle with a radius of R = 4.5mm. Angle A is 40°. Calculate the length of the side opposite A. Also calculate what the length of radius R would become if side a of triangle ABC were 5cm and its opposite angle A is 60°. (Figure: circle with centre O, triangle ABC inscribed, R from O, side a = BC.)
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | | (Degree) |
| `[AC] 7 [FMLA]` | `a/sin A=2R` | `R? \| 0.` | [D] above number. (Recall sine theorem formula ①.) |
| `4.5 [EXE]` | `a/sin A=2R` | `A? \| 0.` | [D]. (Enter value for R.) |
| `40 [EXE]` | `a/sin A=2R` | `a= \| 5.785088487` | [Disp] below "=2"; [D]; no ◀. (Enter value for A.) |
| `[EXE]` | `a/sin A=2R` | `a? \| 5.785088487` | [D]; no [Disp]. (Execute next formula.) |
| `5 [EXE]` | `a/sin A=2R` | `A? \| 40.` | [D]. (Enter value for a.) |
| `60 [EXE]` | `a/sin A=2R` | `R= \| 2.886751346` | [Disp] below "=2"; [D]. (Enter value for A.) |

- Remarks: The formulas are stored in the sequence noted above. If you press [EXE] while the result of formula ① or ② is displayed (while the [Disp] indicator is on the display), the next sequential formula is executed. Pressing [EXE] while the result of formula ③ is displayed executes formula ①. To restart execution from formula ①, press [AC] followed by [FMLA]. Note, however, that this operation also clears any values you input previously. (Input prompts show the previous value of the variable, e.g. `a? 5.785088487`, `A? 40.`.)

## 8. Sine Theorem (2) (printed p. 89)
- Formula: a/sin A = b/sin B = c/sin C = 2R   (0° < A, B, C < 180° ; a, b, c, R > 0)
- Variables: a, b, c: sides of the triangle; A, B, C: their opposite angles; R: radius of the circumscribed circle (no separate list printed).
- Purpose: This sine theorem is used when the length of one side, its opposite angle, and another angle are known for a triangle to determine the lengths of the other two sides, the other two angles, and the radius of the circumscribed circle.
- Example: The length of one side is b = 7cm, its opposite angle is B = 60 degrees, and another angle is A = 40 degrees. Determine the length of side a.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | | (Degree) |
| `[AC] 8 [FMLA]` | `a/sin A=b/sin` | `b? \| 0.` | [D] above number; → at right end of upper line. (Recall sine theorem (2).) |
| `7 [EXE]` | `a/sin A=b/sin` | `A? \| 0.` | [D]; →. (Enter value for b.) |
| `40 [EXE]` | `a/sin A=b/sin` | `B? \| 0.` | [D]; →. (Enter value for A.) |
| `60 [EXE]` | `a/sin A=b/sin` | `a= \| 5.195590393` | [D]; →; no [Disp], no ◀. (Enter value for B.) |

- Remarks: none.

## 9. Rectangular→Polar Coordinate Conversion (printed p. 90)
- Formula: r = sqrt(x^2 + y^2) ,  θ = tan^-1(y/x)   (x > 0, -90° ≦ θ ≦ 90°)
  Alternative printed below the example: θ = (y / Abs y) × cos^-1( x / sqrt(x^2 + y^2) )   (y ≠ 0; -180° < θ < 180° and θ ≠ 0)
- Variables: x, y: rectangular coordinates of point P(x, y); r, θ: polar coordinates (figure with quadrants I-IV).
- Purpose: Rectangular to polar coordinate conversion is used when the location of the rectangular coordinates is known.
- Example: Convert the rectangular coordinates for point A (x = 6.2, y = 2.0) to polar coordinates r and θ.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | | (Degree) |
| `[AC] 9 [FMLA]` | `r=√(x²+y²)` | `x? \| 0.` | [D] above number. (Recall rectangular to polar coordinate conversion.) |
| `6.2 [EXE]` | `r=√(x²+y²)` | `y? \| 0.` | [D]. (Enter value for x.) |
| `2 [EXE]` | `r=√(x²+y²)` | `r= \| 6.51459899` | [Disp] below "+y"; [D]; ◀ at left of lower line. (Enter value for y.) |
| `[EXE]` | `θ=tan⁻¹ (y/x)` | `θ= \| 17.8786966` | [D]; no ◀, no [Disp]. Upper line now shows the second formula. |

- Remarks: Important: Be sure to perform one of the following correction procedures on the calculated value of θ when x < 0: If y ≧ 0 (Quadrant II), θ + 180°. If y < 0 (Quadrant III), θ - 180°. Also note that x = 0 is undefined, and so such a result produces an error (Ma ERROR). The following formula can also be used to calculate the value of θ in cases where it is irrelevant whether x is positive or negative: θ = y/(Abs y) × cos^-1( x/sqrt(x^2+y^2) ) (y ≠ 0; -180° < θ < 180° and θ ≠ 0).

## 10. Polar→Rectangular Coordinate Conversion (printed p. 91)
- Formula: x = r*cos θ     y = r*sin θ   (0 ≦ r)
- Variables: r: distance from the origin; θ: angle from the x-axis; x, y: rectangular coordinates (no separate list printed).
- Purpose: Polar to rectangular coordinate conversion is used when the location of the polar coordinates is known.
- Example: Convert the distance from the origin (r = 6.5) and the angle from the x-axis (θ = 18 degrees) to rectangular coordinates for point A.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | | (Degree) |
| `[AC] 10 [FMLA]` | `x=rcos θ` | `r? \| 0.` | [D] above number. (Recall polar to rectangular coordinate conversion.) |
| `6.5 [EXE]` | `x=rcos θ` | `θ? \| 0.` | [D]. (Enter value for r.) |
| `18 [EXE]` | `x=rcos θ` | `x= \| 6.181867356` | [Disp] below "θ"; [D]; ◀ at left of lower line. (Enter value for θ.) |
| `[EXE]` | `y=rsin θ` | `y= \| 2.008610463` | [D]; no ◀, no [Disp]. Upper line now shows the second formula. |

- Remarks: none.

## 11. Logarithm with Random Base (printed p. 92)
- Formula: log_y x = log_b x / log_b y   (b > 0  b ≠ 1  0 < x, y ; here, b = 10)
- Variables: x: antilogarithm; y: base (no separate list printed; result label L).
- Purpose: The logarithm with a random base is used in calculations in place of common logarithms (base 10).
- Example: Determine log_5 3 for x = 3 when base y = 5.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 11 [FMLA]` | `log yx=log x/l` | `x? \| 0.` | [D] above number; → at right end of upper line. (Recall logarithm with random base.) |
| `3 [EXE]` | `log yx=log x/l` | `y? \| 0.` | [D]; →. (Enter value for x.) |
| `5 [EXE]` | `log yx=log x/l` | `L= \| 0.682606194` | [D]; →; no [Disp]. (Enter value for y.) |

- Remarks: In the upper line `log` is a bold token, the `y` after it is printed smaller (index), and the final bold `l` is the first character of the next `log` token cut off at the display width.

Note: the multiplication sign in the dot-matrix line is printed as a straight, symmetric "x" (distinct from the χ-shaped variable x); it is written `×` here.

## 12. Permutation (printed p. 93)
- Formula: nPr = n! / (n - r)!   (0 ≦ r ≦ n ; n, r are integers)
- Variables: n: total number of items; r: number of items taken (from the purpose text).
- Purpose: Permutation is used to determine the total number of arrangements possible when r number of items are taken from a total of n items. With this calculator, the maximum value of n is 69.
- Example: Determine the number of permutations possible when three items (r = 3) are taken from a total of 10 items (n = 10).
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 12 [FMLA]` | `P=n!/(n-r)!` | `n? \| 0.` | [D] above number. (Recall permutation.) |
| `10 [EXE]` | `P=n!/(n-r)!` | `r? \| 0.` | [D]. (Enter value for n.) |
| `3 [EXE]` | `P=n!/(n-r)!` | `P= \| 720.` | [D]; no [Disp]. (Enter value for r.) |

- Remarks: maximum value of n is 69.

## 13. Combination (printed p. 94)
- Formula: nCr = n! / (r!*(n - r)!)   (0 ≦ r ≦ n ; n, r are integers)
- Variables: n: total number of items; r: number of items taken (from the purpose text).
- Purpose: Combination is used to determine the total number of combinations possible when r number of items are taken from a total of n items. With this calculator, the maximum value of n is 69.
- Example: Determine the number of combinations of three items (r = 3) are possible from a total of 10 items (n = 10).
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 13 [FMLA]` | `C=n!/(r!×(n-r)` | `n? \| 0.` | [D] above number; → at right end of upper line. (Recall combination.) |
| `10 [EXE]` | `C=n!/(r!×(n-r)` | `r? \| 0.` | [D]; →. (Enter value for n.) |
| `3 [EXE]` | `C=n!/(r!×(n-r)` | `C= \| 120.` | [D]; →; no [Disp]. (Enter value for r.) |

- Remarks: maximum value of n is 69.

## 14. Repeated Permutation (printed p. 95)
- Formula: nΠr = n^r   (n, r are positive integers)
- Variables: n: total number of items; r: number of items taken (from the purpose text).
- Purpose: Repeated permutation is used to determine the total number of arrangements possible when r number of items are taken from a total of n items, and when repeated use of the same item is allowed.
- Example: Determine the number of permutations possible when three items (r = 3) are taken from a total of 10 items (n = 10). Repeated use of the same item is allowed.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 14 [FMLA]` | `Π=nxʸ r` | `n? \| 0.` | [D] above number. `xʸ` is the bold power-function token (x with raised y), followed by a space. (Recall repeated permutation.) |
| `10 [EXE]` | `Π=nxʸ r` | `r? \| 0.` | [D]. (Enter value for n.) |
| `3 [EXE]` | `Π=nxʸ r` | `Π= \| 1000.` | [D]; no [Disp]. (Enter value for r.) |

- Remarks: none.

## 15. Repeated Combination (printed p. 96)
- Formula: nHr = (n + r - 1)! / (r!*(n - 1)!)   (0 ≦ r ; 1 ≦ n ; n, r are integers)
- Variables: n: total number of items; r: number of items taken (from the purpose text).
- Purpose: Repeated combination is used to determine the total number of combinations possible when r number of items are taken from a total of n items, and when repeat use of the same item is allowed. With this calculator, the maximum value of n + r is 70.
- Example: Determine the number of combinations of three items (r = 3) are possible from a total of 10 items (n = 10). Repeat use of the same item is allowed.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 15 [FMLA]` | `H=(n+r-1)!/(r!` | `n? \| 0.` | [D] above number; → at right end of upper line. (Recall repeated combination.) |
| `10 [EXE]` | `H=(n+r-1)!/(r!` | `r? \| 0.` | [D]; →. (Enter value for n.) |
| `3 [EXE]` | `H=(n+r-1)!/(r!` | `H= \| 220.` | [D]; →; no [Disp]. (Enter value for r.) |

- Remarks: maximum value of n + r is 70.

## 16. Sum of Arithmetic Progression (printed p. 97)
- Formula: S = n*{2*a + (n - 1)*d} / 2
- Variables: a: initial term; d: common difference; n: number of terms; S: sum (from purpose/example text).
- Purpose: This equation is used to determine the sum from the initial term to the nth term when the initial term and common difference are known.
- Example: Determine the sum up to n = 10 for an arithmetic progression with an initial term of a = 1 and a common difference of d = 2.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 16 [FMLA]` | `S=n(2a+(n-1)d)` | `n? \| 0.` | [D] above number; → at right end of upper line. (Recall sum of arithmetic progression.) |
| `10 [EXE]` | `S=n(2a+(n-1)d)` | `a? \| 0.` | [D]; →. (Enter value for n.) |
| `1 [EXE]` | `S=n(2a+(n-1)d)` | `d? \| 0.` | [D]; →. (Enter value for a.) |
| `2 [EXE]` | `S=n(2a+(n-1)d)` | `S= \| 100.` | [D]; →; no [Disp]. (Enter value for d.) |

- Remarks: none.

## 17. Sum of Geometric Progression (printed p. 98)
- Formula: S = a*(r^n - 1) / (r - 1)   (r ≠ 1)
- Variables: a: initial term; r: common ratio; n: number of terms; S: sum (from purpose/example text).
- Purpose: This equation is used to determine the sum from the initial term to the nth term when the initial term and common ratio are known.
- Example: Determine the sum up to n = 10 for a geometric progression with an initial term of a = 1 and a common ratio of r = 2.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 17 [FMLA]` | `S=a(rxʸn-1)/(r` | `a? \| 0.` | [D] above number; → at right end of upper line. `xʸ` = bold power token. (Recall sum of geometric progression.) |
| `1 [EXE]` | `S=a(rxʸn-1)/(r` | `r? \| 0.` | [D]; →. (Enter value for a.) |
| `2 [EXE]` | `S=a(rxʸn-1)/(r` | `n? \| 0.` | [D]; →. (Enter value for r.) |
| `10 [EXE]` | `S=a(rxʸn-1)/(r` | `S= \| 1023.` | [D]; →; no [Disp]. (Enter value for n.) |

- Remarks: none.

## 18. Sum of Squares (printed p. 99)
- Formula: S = 1^2 + 2^2 + …… + n^2 = (1/6)*n*(n + 1)*(2*n + 1)   (n is a positive integer)
- Variables: n: last number (positive integer); S: sum.
- Purpose: This equation is used to determine the sum of the squares of numbers from 1 to n.
- Example: Determine the sum of squares from 1 to 10.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 18 [FMLA]` | `S=n(n+1)(2n+1)` | `n? \| 0.` | [D] above number; → at right end of upper line. (Recall sum of squares.) |
| `10 [EXE]` | `S=n(n+1)(2n+1)` | `S= \| 385.` | [D]; →; no [Disp]. (Enter value for n.) |

- Remarks: none.

## 19. Sum of Cubes (printed p. 100)
- Formula: S = 1^3 + 2^3 + …… + n^3 = { n*(n + 1)/2 }^2   (n is a positive integer)
- Variables: n: last number (positive integer); S: sum.
- Purpose: This equation is used to determine the sum of the cubes of numbers from 1 to n.
- Example: Determine the sum of cubes from 1 to 10.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 19 [FMLA]` | `S=(n(n+1)/2)²` | `n? \| 0.` | [D] above number; no arrow. (Recall sum of cubes.) |
| `10 [EXE]` | `S=(n(n+1)/2)²` | `S= \| 3025.` | [D]; no [Disp]. (Enter value for n.) |

- Remarks: none.

## 20. Inner Product (printed p. 101)
- Formula: a→・b→ = a_1*b_1 + a_2*b_2
- Variables: (a_1, a_2) (b_1, b_2) are elements of vectors a→ and b→ (text inside the box).
- Purpose: This equation is used to determine the scaler product (inner product) when the elements of two vectors are known.
- Example: Find the inner product for the following two vectors: a→ = (3, 14) ; b→ = (-7, 1)
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 20 [FMLA]` | `S=a1b1+a2b2` | `a1? \| 0.` | [D] above number; no arrow. (Recall inner product.) |
| `3 [EXE]` | `S=a1b1+a2b2` | `b1? \| 0.` | [D]. (Enter value for a1.) |
| `[(-)] 7 [EXE]` | `S=a1b1+a2b2` | `a2? \| 0.` | [D]. (Enter value for b1.) |
| `14 [EXE]` | `S=a1b1+a2b2` | `b2? \| 0.` | [D]. (Enter value for a2.) |
| `1 [EXE]` | `S=a1b1+a2b2` | `S= \| -7.` | [D]; no [Disp]. (Enter value for b2.) |

- Remarks: input order a1, b1, a2, b2.

## 21. Angle Formed by Vector (printed p. 102)
- Formula: cos θ = (a→, b→) / (|a→|*|b→|) = (a_1*b_1 + a_2*b_2) / ( sqrt(a_1^2 + a_2^2) * sqrt(b_1^2 + b_2^2) )   (a_1, a_2, b_1, b_2 ≠ 0)
- Variables: (a_1, a_2) (b_1, b_2) are elements of vectors a→ and b→ (text inside the box); θ: angle.
- Purpose: This equation is used when the elements of two vectors are known to determine the angle formed by the two vectors.
- Example: Determine the angle formed by the following two vectors: a→ (-2, 5) ; b→ (-3, 2)
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | | (Degree) |
| `[AC] 21 [FMLA]` | `θ=cos⁻¹ ((a1b1+` | `a1? \| 0.` | [D] above number; → at right end of upper line; `cos⁻¹` is a bold token. (Recall angle formed by vector.) |
| `[(-)] 2 [EXE]` | `θ=cos⁻¹ ((a1b1+` | `b1? \| 0.` | [D]; →. (Enter value for a1.) |
| `[(-)] 3 [EXE]` | `θ=cos⁻¹ ((a1b1+` | `a2? \| 0.` | [D]; →. (Enter value for b1.) |
| `5 [EXE]` | `θ=cos⁻¹ ((a1b1+` | `b2? \| 0.` | [D]; →. (Enter value for a2.) |
| `2 [EXE]` | `θ=cos⁻¹ ((a1b1+` | `θ= \| 34.50852299` | [D]; →; no [Disp]. (Enter value for b2.) |

- Remarks: input order a1, b1, a2, b2; result in degrees (Degree mode).

## 22. Distance Between Two Points (printed p. 103)
- Formula: ℓ = sqrt((x_2 - x_1)^2 + (y_2 - y_1)^2)
- Variables: (x_1, y_1) (x_2, y_2) are coordinates of a point (text inside the box); ℓ: distance.
- Purpose: This equation is used to determine the distance between two points when the x, y-coordinates of the points are known.
- Example: Determine the distance between points P = (3, 6) and Q = (7, 12). (Figure: P at (x1, y1), Q at (x2, y2), distance ℓ.)
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 22 [FMLA]` | `l=√((x2-x1)²+(` | `x2? \| 0.` | [D] above number; → at right end of upper line. (Recall distance between two points.) |
| `7 [EXE]` | `l=√((x2-x1)²+(` | `x1? \| 0.` | [D]; →. (Enter value for x2.) |
| `3 [EXE]` | `l=√((x2-x1)²+(` | `y2? \| 0.` | [D]; →. (Enter value for x1.) |
| `12 [EXE]` | `l=√((x2-x1)²+(` | `y1? \| 0.` | [D]; →. (Enter value for y2.) |
| `6 [EXE]` | `l=√((x2-x1)²+(` | `l= \| 7.211102551` | [D]; →; no [Disp]. (Enter value for y1.) |

- Remarks: The variable ℓ is shown on the display as a bold, full-height "l" with a foot serif (same glyph in upper and lower line), written `l` here. Input order x2, x1, y2, y1.

## 23. Distance Between Point and Straight Line (printed p. 104)
- Formula: d = |a*x_1 + b*y_1 + c| / sqrt(a^2 + b^2)   (a, b ≠ 0)
- Variables: (x_1, y_1) are coordinates of a point; a, b and c are constants (text inside the box); d: distance.
- Purpose: This equation is used to determine the distance between a point and a straight line when the x, y- coordinates of the point and the equation for the straight line are known.
- Example: Determine the distance between point P (3, 5) and straight line 2x + 5y + 1 = 0. (Figure: P(x1, y1), perpendicular distance d to line ax1 + by1 + c = 0.)
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 23 [FMLA]` | `d=Abs (ax1+by1` | `a? \| 0.` | [D] above number; → at right end of upper line; `Abs` is a bold token. (Recall distance between point and straight line.) |
| `2 [EXE]` | `d=Abs (ax1+by1` | `x1? \| 0.` | [D]; →. (Enter value for a.) |
| `3 [EXE]` | `d=Abs (ax1+by1` | `b? \| 0.` | [D]; →. (Enter value for x1.) |
| `5 [EXE]` | `d=Abs (ax1+by1` | `y1? \| 0.` | [D]; →. (Enter value for b.) |
| `5 [EXE]` | `d=Abs (ax1+by1` | `c? \| 0.` | [D]; →. (Enter value for y1.) |
| `1 [EXE]` | `d=Abs (ax1+by1` | `d= \| 5.942250822` | [D]; →; no [Disp]. (Enter value for c.) |

- Remarks: input order a, x1, b, y1, c.

## 24. Angle of Intersect for Two Straight Lines (printed p. 105)
- Formula: tan θ = (m_2 - m_1) / (1 + m_1*m_2)   (m_1*m_2 ≠ 1)  [printed exactly so, without minus sign; mathematically the excluded case is m_1*m_2 = -1]
- Variables: m_1, m_2 are slopes of lines (text inside the box); θ: angle of intersect.
- Purpose: This equation is used to determine the angle of intersect for two straight lines when their slopes are known.
- Example: Determine the angle of intersect θ for the following two straight lines. y = 2x - 13 ; y = 0.5x + 2 (Figure: lines y = m_2 x + k_2 and y = m_1 x + k_1 intersecting at angle θ.)
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | | (Degree) |
| `[AC] 24 [FMLA]` | `θ=tan⁻¹ ((m2-m1` | `m2? \| 0.` | [D] above number; → at right end of upper line; `tan⁻¹` bold token. (Recall angle of intersect for two straight lines.) |
| `2 [EXE]` | `θ=tan⁻¹ ((m2-m1` | `m1? \| 0.` | [D]; →. (Enter value for m2.) |
| `0.5 [EXE]` | `θ=tan⁻¹ ((m2-m1` | `θ= \| 36.86989765` | [D]; →; no [Disp]. (Enter value for m1.) |

- Remarks: input order m2, m1.

## 25. Area of a Triangle (printed p. 106)
- Formula: S = (1/2)*a*h   (a, h ≧ 0)
- Variables: a is base of triangle, h is height of triangle (text inside the box); S: area.
- Purpose: This equation is used to determine the area of a triangle when the length of the base and the height of the triangle are known.
- Example: Determine the area of a triangle with a base of a = 9cm and a height of h = 6.5cm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 25 [FMLA]` | `S=ah/2` | `a? \| 0.` | [D] above number. (Recall area of a triangle.) |
| `9 [EXE]` | `S=ah/2` | `h? \| 0.` | [D]. (Enter value for a.) |
| `6.5 [EXE]` | `S=ah/2` | `S= \| 29.25` | [D]; no [Disp]. (Enter value for h.) |

- Remarks: none.

## 26. Area of a Rectangle (printed p. 107)
- Formula: S = a*b   (a, b ≧ 0)
- Variables: a and b are sides of a rectangle (text inside the box); S: area.
- Purpose: This equation is used to determine the area of a rectangle when the lengths of its sides are known.
- Example: Determine the area of a rectangle that is a = 8cm by b = 17cm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 26 [FMLA]` | `S=ab` | `a? \| 0.` | [D] above number. (Recall area of a rectangle.) |
| `8 [EXE]` | `S=ab` | `b? \| 0.` | [D]. (Enter value for a.) |
| `17 [EXE]` | `S=ab` | `S= \| 136.` | [D]; no [Disp]. (Enter value for b.) |

- Remarks: none.

## 27. Area of a Parallelogram (1) (printed p. 108)
- Formula: S = a*h   (a, h ≧ 0)
- Variables: a is the base, h is the height (text inside the box); S: area.
- Purpose: This equation is used to determine the area of a parallelogram when the length of the base and the height are known.
- Example: Determine the area of a parallelogram with a base of a = 9.2cm and a height of h = 4.5cm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 27 [FMLA]` | `S=ah` | `a? \| 0.` | [D] above number. (Recall area of a parallelogram (1).) |
| `9.2 [EXE]` | `S=ah` | `h? \| 0.` | [D]. (Enter value for a.) |
| `4.5 [EXE]` | `S=ah` | `S= \| 41.4` | [D]; no [Disp]. (Enter value for h.) |

- Remarks: none.

## 28. Area of a Parallelogram (2) (printed p. 109)
- Formula: S = a*b*sin α   (a, b ≧ 0 ; 0° < α < 180°)
- Variables: a and b are sides, α is adjoining angle (text inside the box); S: area.
- Purpose: This equation is used to determine the area of a parallelogram when the length of two sides and their adjoining angle are known.
- Example: Two sides of a parallelogram are a = 7cm and b = 12cm. The angle formed by these two sides is α = 36 degrees. Determine the area of the parallelogram.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | | (Degree) |
| `[AC] 28 [FMLA]` | `S=absin α` | `a? \| 0.` | [D] above number; `sin` bold token. (Recall area of a parallelogram (2).) |
| `7 [EXE]` | `S=absin α` | `b? \| 0.` | [D]. (Enter value for a.) |
| `12 [EXE]` | `S=absin α` | `α? \| 0.` | [D]. (Enter value for b.) |
| `36 [EXE]` | `S=absin α` | `S= \| 49.37396119` | [D]; no [Disp]. (Enter value for α.) |

- Remarks: none.

## 29. Area of a Trapezoid (printed p. 110)
- Formula: S = (1/2)*(a + b)*h   (a, b, h ≧ 0)
- Variables: a is upper side, b is base, h is height (text inside the box); S: area.
- Purpose: This equation is used to determine the area of a trapezoid when the upper side, base, and height are known.
- Example: Determine the area of a trapezoid with an upper side of a = 7cm, a base of b = 13cm and a height of h = 3.6cm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 29 [FMLA]` | `S=(a+b)h/2` | `a? \| 0.` | [D] above number. (Recall area of a trapezoid.) |
| `7 [EXE]` | `S=(a+b)h/2` | `b? \| 0.` | [D]. (Enter value for a.) |
| `13 [EXE]` | `S=(a+b)h/2` | `h? \| 0.` | [D]. (Enter value for b.) |
| `3.6 [EXE]` | `S=(a+b)h/2` | `S= \| 36.` | [D]; no [Disp]. (Enter value for h.) |

- Remarks: none.

## 30. Area of a Circle (printed p. 111)
- Formula: S = π*r^2   (r ≧ 0)
- Variables: r is radius (text inside the box); S: area.
- Purpose: This equation is used to determine the area of a circle when the radius is known.
- Example: Determine the area of a circle with a radius of r = 11.5cm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 30 [FMLA]` | `S=πr²` | `r? \| 0.` | [D] above number. (Recall area of a circle.) |
| `11.5 [EXE]` | `S=πr²` | `S= \| 415.4756284` | [D]; no [Disp]. (Enter value for r.) |

- Remarks: none.

## 31. Area of a Sector (1) (printed p. 112)
- Formula: S = (1/2)*r*ℓ   (r, ℓ ≧ 0)
- Variables: r is radius, ℓ is length of arc (text inside the box); S: area.
- Purpose: This equation is used to determine the area of a sector when its radius and arc are known.
- Example: Determine the area of a sector with a radius of r = 5cm and an arc of ℓ = 7cm. (Figure: circle with sector, radius r, arc ℓ.)
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 31 [FMLA]` | `S=rl/2` | `r? \| 0.` | [D] above number. (Recall area of a sector (1).) |
| `5 [EXE]` | `S=rl/2` | `l? \| 0.` | [D]. (Enter value for r.) |
| `7 [EXE]` | `S=rl/2` | `S= \| 17.5` | [D]; no [Disp]. (Enter value for ℓ.) |

- Remarks: The display variable `l` (ℓ) is printed as a full-height "l" with a foot serif (looks similar to "1").

## 32. Area of a Sector (2) (printed p. 113)
- Formula: S = π*r^2*θ / 360   (r ≧ 0 ; 0° ≦ θ ≦ 360°)
- Variables: r is radius, θ is central angle (text inside the box); S: area.
- Purpose: This equation is used to determine the area of a sector when its radius and central angle are known.
- Example: Determine the area of a sector with a radius of r = 6cm and a central angle of θ = 42 degrees. (Figure: circle with sector, radius r, angle θ.)
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | | (Degree) |
| `[AC] 32 [FMLA]` | `S=πr²θ/360` | `r? \| 0.` | [D] above number; no arrow. (Recall area of a sector (2).) |
| `6 [EXE]` | `S=πr²θ/360` | `θ? \| 0.` | [D]. (Enter value for r.) |
| `42 [EXE]` | `S=πr²θ/360` | `S= \| 13.19468915` | [D]; no [Disp]. (Enter value for θ.) |

- Remarks: In the first two displays faint dotted marks right of `360` are visible; they look like show-through from the reverse page, not display characters.

## 33. Area of an Ellipse (printed p. 114)
- Formula: S = π*a*b   (a, b ≧ 0)
- Variables: a: major radius, b: minor radius (from the example; no list in the box); S: area.
- Purpose: This equation is used to determine the area of an ellipse when its major and minor radii are known.
- Example: Determine the area of an ellipse with a major radius of a = 24cm and a minor radius of b = 17cm. (Figure: ellipse with semi-axes a and b.)
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 33 [FMLA]` | `S=πab` | `a? \| 0.` | [D] above number. (Recall area of an ellipse.) |
| `24 [EXE]` | `S=πab` | `b? \| 0.` | [D]. (Enter value for a.) |
| `17 [EXE]` | `S=πab` | `S= \| 1281.769803` | [D]; no [Disp]. (Enter value for b.) |

- Remarks: none.

## 34. Volume of a Sphere (printed p. 115)
- Formula: V = (4/3)*π*r^3   (r ≧ 0)
- Variables: r is radius (text inside the box); V: volume.
- Purpose: This equation is used to determine the volume of a sphere when its radius is known.
- Example: Determine the volume of a sphere with a radius of r = 8cm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 34 [FMLA]` | `V=4πr³/3` | `r? \| 0.` | [D] above number. (Recall volume of a sphere.) |
| `8 [EXE]` | `V=4πr³/3` | `V= \| 2144.660585` | [D]; no [Disp]. (Enter value for r.) |

- Remarks: The dot-matrix `V` is printed with a rounded bottom (U-like).

## 35. Surface Area of a Sphere (printed p. 116)
- Formula: S = 4*π*r^2   (r ≧ 0)
- Variables: r is radius (text inside the box); S: surface area.
- Purpose: This equation is used to determine the surface area of a sphere when its radius is known.
- Example: Determine the surface area of a sphere with a radius of r = 5cm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 35 [FMLA]` | `S=4πr²` | `r? \| 0.` | [D] above number. (Recall surface area of a sphere.) |
| `5 [EXE]` | `S=4πr²` | `S= \| 314.1592654` | [D]; no [Disp]. (Enter value for r.) In this box the "=" after S is printed full-size (in other boxes the label "=" is small). |

- Remarks: none.

## 36. Volume of a Circular Cylinder (printed p. 117)
- Formula: V = π*r^2*h   (r, h ≧ 0)
- Variables: r is radius of base, h is height (text inside the box); V: volume.
- Purpose: This equation is used to determine the volume of a circular cylinder when the radius of its base and its height are known.
- Example: Determine the volume of a circular cylinder with a height of h = 14cm and a base of radius r = 6cm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 36 [FMLA]` | `V=πr²h` | `r? \| 0.` | [D] above number. (Recall volume of a circular cylinder.) |
| `6 [EXE]` | `V=πr²h` | `h? \| 0.` | [D]. (Enter value for r.) |
| `14 [EXE]` | `V=πr²h` | `V= \| 1583.362697` | [D]; no [Disp]. (Enter value for h.) |

- Remarks: none.

## 37. Lateral Area of a Circular Cylinder (printed p. 118)
- Formula: S_0 = 2*π*r*h   (r, h ≧ 0)
- Variables: r is radius of base, h is height (text inside the box); S_0: lateral area.
- Purpose: This equation is used to determine the lateral area of a circular cylinder when the radius of its base and its height are known.
- Example: Determine the lateral area of a circular cylinder with a height of h = 14cm and a base of radius r = 6cm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 37 [FMLA]` | `S0=2πrh` | `r? \| 0.` | [D] above number. The `0` after S is a small (subscript-size) zero. (Recall lateral area of a circular cylinder.) |
| `6 [EXE]` | `S0=2πrh` | `h? \| 0.` | [D]. (Enter value for r.) |
| `14 [EXE]` | `S0=2πrh` | `S0= \| 527.7875658` | [D]; no [Disp]. (Enter value for h.) |

- Remarks: none.

## 38. Volume of a Pyramid (printed p. 119)
- Formula: V = (1/3)*A*h   (A, h ≧ 0)
- Variables: A is area of base, h is height (text inside the box); V: volume.
- Purpose: This equation is used to determine the volume of a pyramid when its height and the area of its base are known.
- Example: Determine the volume of a pyramid with a height of h = 7cm and a base of area A = 56cm^2.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 38 [FMLA]` | `V=Ah/3` | `A? \| 0.` | [D] above number. (Recall volume of a pyramid.) |
| `56 [EXE]` | `V=Ah/3` | `h? \| 0.` | [D]. (Enter value for A.) |
| `7 [EXE]` | `V=Ah/3` | `V= \| 130.6666667` | [D]; no [Disp]. (Enter value for h.) |

- Remarks: none.

## 39. Volume of a Circular Cone (printed p. 120)
- Formula: V = (1/3)*π*r^2*h   (r, h ≧ 0)
- Variables: r is radius of base, h is height (text inside the box); V: volume.
- Purpose: This equation is used to determine the volume of a circular cone when the radius of its base and its height are known.
- Example: Determine the volume of a circular cone with a height of h = 9cm and a base of radius r = 2cm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 39 [FMLA]` | `V=πr²h/3` | `r? \| 0.` | [D] above number. (Recall volume of a circular cone.) |
| `2 [EXE]` | `V=πr²h/3` | `h? \| 0.` | [D]. (Enter value for r.) |
| `9 [EXE]` | `V=πr²h/3` | `V= \| 37.69911184` | [D]; no [Disp]. (Enter value for h.) |

- Remarks: none.

## 40. Lateral Area of a Circular Cone (printed p. 121)
- Formula: S_0 = π*r*ℓ   (r, ℓ ≧ 0)
- Variables: r is radius of base, ℓ is generatrix (text inside the box); S_0: lateral area.
- Purpose: This equation is used to determine the lateral area of a circular cone when the radius of its base and its generatrix are known.
- Example: Determine the lateral area of a circular cone with a generatrix of ℓ = 6cm and a base of radius r = 3cm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 40 [FMLA]` | `S0=πrl` | `r? \| 0.` | [D] above number. `0` after S is subscript-size; `l` = ℓ glyph (full-height l with foot). (Recall lateral area of a circular cone.) |
| `3 [EXE]` | `S0=πrl` | `l? \| 0.` | [D]. (Enter value for r.) |
| `6 [EXE]` | `S0=πrl` | `S0= \| 56.54866776` | [D]; no [Disp]. (Enter value for ℓ.) |

- Remarks: none.

## 41. Acceleration (printed p. 122)
- Formula: a = (v_2 - v_1) / (t_2 - t_1)   (t_2 > t_1 ≧ 0)
- Variables: v_2 is velocity for time t_2, v_1 is velocity for time t_1 (text inside the box); a: acceleration.
- Purpose: This equation is used to determine the average acceleration between two points in time when the velocities are known for the two different points in time.
- Example: Determine the average acceleration when the speed is v_1 = 64 km/h at t_1 = 2:00, and v_2 = 72 km/h at t_2 = 2:15.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 41 [FMLA]` | `a=(v2-v1)/(t2-` | `v2? \| 0.` | [D] above number; → at right end of upper line. (Recall acceleration.) |
| `72 [EXE]` | `a=(v2-v1)/(t2-` | `v1? \| 0.` | [D]; →. (Enter value for v2.) |
| `64 [EXE]` | `a=(v2-v1)/(t2-` | `t2? \| 0.` | [D]; →. (Enter value for v1.) |
| `2.25 [EXE]` | `a=(v2-v1)/(t2-` | `t1? \| 0.` | [D]; →. (Enter value for t2. Here 2:15 is entered as 2.25.) |
| `2 [EXE]` | `a=(v2-v1)/(t2-` | `a= \| 32.` | [D]; →; no [Disp]. (Enter value for t1.) |

- Remarks: 2:15 is entered as 2.25 (decimal hours); input order v2, v1, t2, t1.

## 42. Distance of Advance (printed p. 123)
- Formula: S = v_0*t + (1/2)*a*t^2   (t ≧ 0)
- Variables: v_0 is initial velocity, a is acceleration and t is time (text inside the box); S: distance.
- Purpose: This equation is used to determine the distance advanced in t seconds when the initial velocity and acceleration are known.
- Example: Determine the distance advanced by a mass in t = 5 seconds when the initial velocity is v_0 = 12 cm/s and the acceleration is a = 3cm/s^2.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 42 [FMLA]` | `S=v0t+at²/2` | `v0? \| 0.` | [D] above number; `0` after v is subscript-size. (Recall distance of advance.) |
| `12 [EXE]` | `S=v0t+at²/2` | `t? \| 0.` | [D]. (Enter value for v0.) |
| `5 [EXE]` | `S=v0t+at²/2` | `a? \| 0.` | [D]. (Enter value for t.) |
| `3 [EXE]` | `S=v0t+at²/2` | `S= \| 97.5` | [D]; no [Disp]. (Enter value for a.) |

- Remarks: input order v0, t, a.

## 43. Distance of Drop (printed p. 124)
- Formula: S = v_0*t + (1/2)*g*t^2   (t ≧ 0)
- Variables: v_0 is initial velocity, g is gravitational acceleration (text inside the box); t: time (seconds); S: distance of drop.
- Purpose: This equation is used to determine the distance of drop in t seconds when the initial velocity is known.
- Example: Determine the distance of drop in t = 4 seconds when the initial velocity is v_0 = 26m/s.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 43 [FMLA]` | `S=v0t+gt²/2` | `v0? \| 0.` | [D] above number; `g` is printed bold (built-in constant g, not an input variable). (Recall distance of drop.) |
| `26 [EXE]` | `S=v0t+gt²/2` | `t? \| 0.` | [D]. (Enter value for v0.) |
| `4 [EXE]` | `S=v0t+gt²/2` | `S= \| 182.4532` | [D]; no [Disp]. (Enter value for t.) |

- Remarks: g is not prompted; it is the built-in scientific constant (the result implies g = 9.80665: 26*4 + 9.80665*16/2 = 182.4532).
