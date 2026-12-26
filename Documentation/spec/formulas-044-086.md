# CASIO fx-1000F/fx-5000F Formula Library, formulas 44-86

Conventions: In all displays of this range a small boxed "D" (angle-mode indicator, degrees) is printed above the right end of the lower line (above the last digit of the number) unless noted otherwise; it is listed in Notes as "boxed D above number". `[AC]` is printed as an inverted (white on black) AC key. In upper lines the constant "G" etc. may be printed in a bolder dot pattern; this is noted where seen.

## 44. Law of Universal Gravitation (printed p. 125)
- Formula: F = G * M * m / r^2   (M, m, r > 0)
- Variables: M and m are mass, r is distance between two objects, G is universal gravitation constant
- Purpose: Used to determine the universal gravitation acting between two objects when the mass of each object and the distance between the two objects are known.
- Example: Determine the universal gravitation acting between two objects of masses M = 12kg and m = 8kg, when the distance between the masses is r = 6m.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 44 [FMLA]` | `F=GMm/r²` | `M? \| 0.` | boxed D above number; "G" printed in bold dot pattern (constant); (Recall law of universal gravitation.) |
| `12 [EXE]` | `F=GMm/r²` | `m? \| 0.` | boxed D above number; (Enter value for M.) |
| `8 [EXE]` | `F=GMm/r²` | `r? \| 0.` | boxed D above number; (Enter value for m.) |
| `6 [EXE]` | `F=GMm/r²` | `F= \| 1.7792^-10` | boxed D above number; (Enter value for r.) |

- Remarks: none.

## 45. Cycle of Circular Motion (1) (printed p. 126)
- Formula: T = 2π / ω   (ω ≠ 0)
- Variables: ω is angular velocity
- Purpose: Used to determine the cycle of circular motion when the angular velocity is known.
- Example: Determine the cycle of circular motion for movement at an angular velocity of ω = 2 radians/s.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 45 [FMLA]` | `T=2π/ω` | `ω? \|` | boxed D at right (no number "0." is printed in this box); (Recall cycle of circular motion (1).) |
| `2 [EXE]` | `T=2π/ω` | `T= \| 3.141592654` | boxed D above number; (Enter value for ω.) |

- Remarks: none.

## 46. Cycle of Circular Motion (2) (printed p. 127)
- Formula: T = 2π * r / v   (v ≠ 0)
- Variables: r is radius of circular motion, v is velocity of motion
- Purpose: Used to determine the cycle of circular motion when the radius and velocity of the motion are known.
- Example: Determine the cycle of circular motion for movement around a radius of r = 12cm at a velocity of v = 4cm/s.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 46 [FMLA]` | `T=2πr/v` | `r? \| 0.` | boxed D above number; (Recall cycle of circular motion (2).) |
| `12 [EXE]` | `T=2πr/v` | `v? \| 0.` | boxed D above number; (Enter value for r.) |
| `4 [EXE]` | `T=2πr/v` | `T= \| 18.84955592` | boxed D above number; (Enter value for v.) |

- Remarks: none. (Scan: text at left edge of this page partly overprinted by a bleed-through of the previous page; the words "and" and "at" are partly hidden.)

## 47. Cycle of Circular Motion (3) (printed p. 128)
- Formula: T = 1 / f   (f > 0)
- Variables: f is frequency
- Purpose: Used to determine the cycle of circular motion when the frequency of the motion is known.
- Example: Determine the cycle of circular motion when its frequency is f = 13.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 47 [FMLA]` | `T=1/f` | `f? \| 0.` | boxed D above number; (Recall cycle of circular motion (3).) |
| `13 [EXE]` | `T=1/f` | `T= \| 0.076923076` | boxed D above number; (Enter value for f.) |

- Remarks: none.

## 48. Simple Harmonic Motion (1) (printed p. 129)
- Formula: x = r * sin θ   (r > 0)
- Variables: r is amplitude, θ is phase
- Purpose: Used to determine the displacement when the oscillation amplitude and phase are known.
- Example: Determine the displacement for an amplitude of r = 4.2cm and a phase of θ = 30 degrees.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | (no display shown) | (Degree) |
| `[AC] 48 [FMLA]` | `x=rsin θ` | `r? \| 0.` | boxed D above number; "sin" printed as a bold function token; (Recall simple harmonic motion (1).) |
| `4.2 [EXE]` | `x=rsin θ` | `θ? \| 0.` | boxed D above number; (Enter value for r.) |
| `30 [EXE]` | `x=rsin θ` | `x= \| 2.1` | boxed D above number; (Enter value for θ.) |

- Remarks: none.

## 49. Simple Harmonic Motion (2) (printed p. 130)
- Formula: x = r * sin(ω * t)   (r > 0)
- Variables: r is amplitude, ω is angular velocity, t is time
- Purpose: Used to determine the displacement when the amplitude of simple harmonic motion, time and angular velocity are known.
- Example: Determine the displacement for a simple harmonic motion with an amplitude of r = 5cm, time t = 3s and an angular velocity of ω = 30 radians/s.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [5] [EXE]` | (no display shown) | (no display shown) | (Radian) |
| `[AC] 49 [FMLA]` | `x=rsin ωt` | `r? \| 0.` | boxed R (radian indicator) above number; "sin" bold function token; (Recall simple harmonic motion (2).) |
| `5 [EXE]` | `x=rsin ωt` | `ω? \| 0.` | boxed R above number; (Enter value for r.) |
| `30 [EXE]` | `x=rsin ωt` | `t? \| 0.` | boxed R above number; (Enter value for ω.) |
| `3 [EXE]` | `x=rsin ωt` | `x= \| 4.469983319` | boxed R above number; (Enter value for t.) |

- Remarks: Requires radian mode (MODE 5).

## 50. Cycle of Spring Pendulum (printed p. 131)
- Formula: T = 2π * sqrt(m / k)   (m > 0, k > 0)
- Variables: m is mass, k is spring constant
- Purpose: Used to determine the simple oscillation cycle when the mass of the weight and the spring constant are known.
- Example: Determine the simple oscillation cycle for a spring with a constant of k = 3.6 N/m with a weight of mass m = 12kg attached to its end.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 50 [FMLA]` | `T=2π√(m/k)` | `m? \| 0.` | boxed D above number; (Recall cycle of spring pendulum.) |
| `12 [EXE]` | `T=2π√(m/k)` | `k? \| 0.` | boxed D above number; (Enter value for m.) |
| `3.6 [EXE]` | `T=2π√(m/k)` | `T= \| 11.47147442` | boxed D above number; (Enter value for k.) |

- Remarks: none.

## 51. Simple Pendulum (1) (printed p. 132)
- Formula: F = -m * g * sin θ   (m > 0)
- Variables: m is mass of weight, θ is the angle of deflection from perpendicular, g is gravitational acceleration. (A diagram in the box shows a pendulum deflected by θ, with the force F tangential and the weight mg pointing down, angle θ between them.)
- Purpose: Used to determine the movement force of a weight when its mass and the angle of deflection θ are known.
- Example: Determine the movement force of a weight with a mass of m = 34kg forming a simple pendulum with an angle of deflection of θ = 48 degrees.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | (no display shown) | (Degree) |
| `[AC] 51 [FMLA]` | `F=-mgsin θ` | `m? \| 0.` | boxed D above number; "g" is the dot-matrix g glyph (looks like a 9), "sin" bold function token; (Recall simple pendulum (1).) |
| `34 [EXE]` | `F=-mgsin θ` | `θ? \| 0.` | boxed D above number; (Enter value for m.) |
| `48 [EXE]` | `F=-mgsin θ` | `F= \| -247.7838809` | boxed D above number; the minus sign is printed directly against/overlapping the small "=" (no gap); (Enter value for θ.) |

- Remarks: none.

## 52. Simple Pendulum (2) (printed p. 133)
- Formula: F = -(m * g / ℓ) * x   (ℓ > 0, m > 0)
- Variables: m is mass of weight, ℓ is length of string, x is location of weight, g is gravitational acceleration. (Diagram: pendulum hanging from O, displaced horizontally by x from the vertical through H, force F and weight mg.)
- Purpose: Used to determine the movement force of a weight when its mass, the length of the string, and the position of the mass are known.
- Example: Determine the movement force of a weight with a mass of m = 28kg forming a simple pendulum with a string of length ℓ = 1.5m, when the weight is at position x = 1.2m.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 52 [FMLA]` | `F=-mgx/ℓ` | `m? \| 0.` | boxed D above number; "g" = 9-shaped dot-matrix g; "ℓ" = dot-matrix script-ell glyph that looks like "l"/"1"; (Recall simple pendulum (2).) |
| `28 [EXE]` | `F=-mgx/ℓ` | `x? \| 0.` | boxed D above number; (Enter value for m.) |
| `1.2 [EXE]` | `F=-mgx/ℓ` | `ℓ? \| 0.` | boxed D above number; (Enter value for x.) |
| `1.5 [EXE]` | `F=-mgx/ℓ` | `F= \| -219.66896` | boxed D above number; (Enter value for ℓ.) |

- Remarks: Input order is m, x, ℓ (not the order of the formula).

## 53. Cycle of Simple Pendulum (printed p. 134)
- Formula: T = 2π * sqrt(ℓ / g)   (ℓ > 0)
- Variables: ℓ is length of string, g is gravitational acceleration
- Purpose: Used to determine the cycle of a simple pendulum when the length of the string is known.
- Example: Determine the cycle of a simple pendulum with a string ℓ = 1.8 meters long.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 53 [FMLA]` | `T=2π√(ℓ/g)` | `ℓ? \| 0.` | boxed D above number; "g" printed bold (constant g); ℓ = script-ell glyph resembling "l"; (Recall cycle of simple pendulum.) |
| `1.8 [EXE]` | `T=2π√(ℓ/g)` | `T= \| 2.691880541` | boxed D above number; (Enter value for ℓ.) |

- Remarks: none.

## 54. Centrifugal Force (1) (printed p. 135)
- Formula: F = m * r * ω^2   (m, r, ω > 0)
- Variables: m is mass, r is radius, ω is angular velocity
- Purpose: Used to determine the centrifugal force for an object moving in a circular pattern when the mass, radius and angular velocity are known.
- Example: Determine the centrifugal force for an object with a mass of m = 4.2kg, moving at an angular velocity of ω = 0.8 radians/s, in a circular pattern with a radius of r = 1.6m.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 54 [FMLA]` | `F=mrω²` | `m? \| 0.` | boxed D above number; (Recall centrifugal force (1).) |
| `4.2 [EXE]` | `F=mrω²` | `r? \| 0.` | boxed D above number; (Enter value for m.) |
| `1.6 [EXE]` | `F=mrω²` | `ω? \| 0.` | boxed D above number; (Enter value for r.) |
| `0.8 [EXE]` | `F=mrω²` | `F= \| 4.3008` | boxed D above number; (Enter value for ω.) |

- Remarks: none.

## 55. Centrifugal Force (2) (printed p. 136)
- Formula: F = m * v^2 / r   (r, m, v > 0)
- Variables: m is mass, v is velocity, r is radius
- Purpose: Used to determine the centrifugal force for an object moving in a circular pattern when the mass, radius and velocity are known.
- Example: Determine the centrifugal force for an object with a mass of m = 60kg, moving at a velocity of v = 1.4m/s, in a circular pattern with a radius of r = 3m.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 55 [FMLA]` | `F=mv²/r` | `m? \| 0.` | boxed D above number; (Recall centrifugal force (2).) |
| `60 [EXE]` | `F=mv²/r` | `v? \| 0.` | boxed D above number; (Enter value for m.) |
| `1.4 [EXE]` | `F=mv²/r` | `r? \| 0.` | boxed D above number; (Enter value for v.) |
| `3 [EXE]` | `F=mv²/r` | `F= \| 39.2` | boxed D above number; (Enter value for r.) |

- Remarks: none.

## 56. Potential Energy (printed p. 137)
- Formula: U_P = m * g * h   (m, h > 0)
- Variables: m is mass, h is height, g is gravitational acceleration.
- Purpose: Used to determine the potential energy for an object when its mass and height (potential) are known.
- Example: Determine the potential energy for an object with a mass of m = 3kg at a height (potential) of h = 5m from the ground.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 56 [FMLA]` | `U_P=mgh` | `m? \| 0.` | boxed D above number; "U_P" is U followed by a small (half-height) capital P; "g" bold 9-shaped glyph (constant); (Recall potential energy.) |
| `3 [EXE]` | `U_P=mgh` | `h? \| 0.` | boxed D above number; (Enter value for m.) |
| `5 [EXE]` | `U_P=mgh` | `U_P= \| 147.09975` | boxed D above number; the result label is "U" + small "P" + small "="; (Enter value for h.) |

- Remarks: none.

## 57. Kinetic Energy (printed p. 138)
- Formula: U_k = (1/2) * m * v^2   (m, v > 0)
- Variables: m is mass, v is velocity
- Purpose: Used to determine the kinetic energy for an object when its mass and velocity are known.
- Example: Determine the kinetic energy for an object with a mass of m = 8kg and a velocity of v = 2m/s.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 57 [FMLA]` | `U_k=mv²/2` | `m? \| 0.` | boxed D above number; "U_k" is U followed by a small (half-height) k; (Recall kinetic energy.) |
| `8 [EXE]` | `U_k=mv²/2` | `v? \| 0.` | boxed D above number; (Enter value for m.) |
| `2 [EXE]` | `U_k=mv²/2` | `U_k= \| 16.` | boxed D above number; (Enter value for v.) |

- Remarks: none.

## 58. Elastic Energy (printed p. 139)
- Formula: U_P = (1/2) * k * x^2   (k, x > 0)
- Variables: k is elastic constant, x is elongated length
- Purpose: Used to determine the elastic energy for an object when the elastic constant and elongated length are known.
- Example: Determine the elastic energy for an object with an elastic constant of k = 1.8 N/m and a elongated length of x = 0.4 meters.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 58 [FMLA]` | `U_P=kx²/2` | `k? \| 0.` | boxed D above number; "U_P" = U + small capital P; (Recall elastic energy.) |
| `1.8 [EXE]` | `U_P=kx²/2` | `x? \| 0.` | boxed D above number; (Enter value for k.) |
| `0.4 [EXE]` | `U_P=kx²/2` | `U_P= \| 0.144` | boxed D above number; (Enter value for x.) |

- Remarks: none.

## 59. Energy of Rotational Body (printed p. 140)
- Formula: E = (1/2) * I * ω^2   (I, ω > 0)
- Variables: I is moment of inertia, ω is angular velocity
- Purpose: Used to determine the energy of a rotational body when its moment of inertia and angular velocity are known.
- Example: Determine the energy of a rotational body with a moment of inertia of I = 2.2 kg·m^2 and an angular velocity of ω = 3.8 radians/s.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 59 [FMLA]` | `E=Iω²/2` | `I? \| 0.` | boxed D above number; "I" is a serifed capital I; (Recall energy of rotational body.) |
| `2.2 [EXE]` | `E=Iω²/2` | `ω? \| 0.` | boxed D above number; (Enter value for I.) |
| `3.8 [EXE]` | `E=Iω²/2` | `E= \| 15.884` | boxed D above number; (Enter value for ω.) |

- Remarks: none.

## 60. Sound Intensity (printed p. 141)
- Formula: I = P / (4π * r^2)   (r > 0)
- Variables: P is output from sound source, r is distance from sound source.
- Purpose: Used to determine the sound intensity when the output and distance from the sound source are known.
- Example: Determine the sound intensity for an output of P = 2.5 × 10^-3 W at a distance of r = 2m from the sound source.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 60 [FMLA]` | `I=P/4πr²` | `P? \| 0.` | boxed D above number; (Recall sound intensity.) |
| `2.5 [EXP] [(-)] 3 [EXE]` | `I=P/4πr²` | `r? \| 0.` | boxed D above number; (Enter value for P.) |
| `2 [EXE]` | `I=P/4πr²` | `I= \| 4.973591972^-05` | boxed D above number; exponent "-05" printed small and raised at right; (Enter value for r.) |

- Remarks: none.

## 61. Velocity of Wave Transmitted by a Chord (printed p. 142)
- Formula: v = sqrt(T / σ)   (T, σ > 0)
- Variables: T is tensile strength of chord, σ is linear density (= mass per 1cm of chord)
- Purpose: Used to determine the velocity of a wave transmitted by a chord when the tensile strength of the chord and the mass per 1cm of chord are known.
- Example: Determine the velocity of a wave transmitted by a chord with a tensile strength of T = 2.4 dyn and a linear density of σ = 2g/cm.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 61 [FMLA]` | `v=√(T/σ)` | `T? \| 0.` | boxed D above number; σ is shown as a dot-matrix sigma glyph resembling "ó"/"d" with a tail; (Recall velocity of wave transmitted by a chord.) |
| `2.4 [EXE]` | `v=√(T/σ)` | `σ? \| 0.` | boxed D above number; (Enter value for T.) |
| `2 [EXE]` | `v=√(T/σ)` | `v= \| 1.095445115` | boxed D above number; (Enter value for σ.) |

- Remarks: none.

## 62. Doppler Effect (printed p. 143)
- Formula: f = f_0 * (v - u) / (v - v_0)   (v ≠ v_0, f_0 > 0, (v - u)/(v - v_0) > 0)
- Variables: f_0 is oscillation frequency of sound source, v is acoustic velocity, u is speed of movement of observer, v_0 is speed of sound source
- Purpose: Used to determine the oscillation frequency of a sound heard by an observer moving in the same direction as the sound source when the source oscillation frequency and acoustic velocity, as well as the speeds of the sound source and observer are known.
- Example: Determine the oscillation frequency heard by an observer moving at a speed of u = 8m/s in the same direction as a sound source moving at a speed of v_0 = 12m/s. The oscillation frequency of the source is f_0 = 522Hz/s, and the acoustic velocity is v = 340m/s (15 degrees C air temperature).
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 62 [FMLA]` | `f=f0(v-u)/(v-v` | `f0? \| 0.` | boxed D above number; → at the right end of the display, between upper and lower line (formula continues beyond display width); upper line cut off at display width; (Recall doppler effect.) |
| `522 [EXE]` | `f=f0(v-u)/(v-v` | `v? \| 0.` | boxed D above number; → at right end; (Enter value for f0.) |
| `340 [EXE]` | `f=f0(v-u)/(v-v` | `u? \| 0.` | boxed D above number; → at right end; (Enter value for v.) |
| `8 [EXE]` | `f=f0(v-u)/(v-v` | `v0? \| 0.` | boxed D above number; → at right end; the "v0?" label starts one position further left than the other labels; (Enter value for u.) |
| `12 [EXE]` | `f=f0(v-u)/(v-v` | `f= \| 528.3658537` | boxed D above number; → at right end; (Enter value for v0.) |

- Remarks: none.

## 63. Relative Index of Refraction (printed p. 144)
- Formula: n = sin i / sin r   (i, r > 0)
- Variables: i is angle of incidence, r is angle of refraction. (Diagram: a ray hits the boundary between medium I (top) and medium II (bottom); i measured from the normal in I, r from the normal in II.)
- Purpose: Used to determine the relative angle index of refraction for medium II relative to medium I when the angle of incidence and angle of refraction are known when a light enters medium II from medium I.
- Example: Determine the relative index of refraction for an angle of incidence i = 62 degrees, and an angle of refraction r = 48 degrees.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | (no display shown) | (Degree) |
| `[AC] 63 [FMLA]` | `n=sin i/sin r` | `i? \| 0.` | boxed D above number (directly under the final "r" of the upper line); both "sin" bold function tokens; (Recall relative index of refraction.) |
| `62 [EXE]` | `n=sin i/sin r` | `r? \| 0.` | boxed D above number; (Enter value for i.) |
| `48 [EXE]` | `n=sin i/sin r` | `n= \| 1.188123179` | boxed D above number; (Enter value for r.) |

- Remarks: none.

## 64. Critical Angle of Incidence (printed p. 145)
- Formula: sin ic = 1 / n_12   (1 ≤ n_12), i.e. ic = sin^-1(1 / n_12)
- Variables: n_12 is relative index of refraction of medium II relative to I
- Purpose: Used to determine the critical angle of incidence at which refracted rays cease to exist (becoming total reflection) when the relative index of refraction of medium II relative to I is known.
- Example: Determine the critical angle of incidence when the relative index of refraction is n = 1.33.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | (no display shown) | (Degree) |
| `[AC] 64 [FMLA]` | `ic=sin⁻¹ (1/n)` | `n? \| 0.` | boxed D above number; "c" of "ic" printed as a small capital-like C; "sin⁻¹" is a bold function token with raised "-1", followed by a blank cell before "("; (Recall critical angle of incidence.) |
| `1.33 [EXE]` | `ic=sin⁻¹ (1/n)` | `ic= \| 48.75346663` | boxed D above number; (Enter value for n.) |

- Remarks: The display uses "n" for n_12.

## 65. Equation of State of Ideal Gas (1) (printed p. 146)
- Formula: P = n * R * T / V   (n, T, V > 0)
- Variables: n is number of mols, T is absolute temperature, V is volume, R is gas constant
- Purpose: Used to determine pressure for a gas when its number of mols, absolute temperature and volume are known.
- Example: Determine the pressure of a n = 3 mol gas with an absolute temperature of T = 280K and a volume of V = 5m^3.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 65 [FMLA]` | `P=nRT/V` | `n? \| 0.` | boxed D above number; "R" printed bold (gas constant); the "V" glyph has a rounded bottom (resembles "U"); (Recall equation of state of ideal gas (1).) |
| `3 [EXE]` | `P=nRT/V` | `T? \| 0.` | boxed D above number; (Enter value for n.) |
| `280 [EXE]` | `P=nRT/V` | `V? \| 0.` | boxed D above number; (Enter value for T.) |
| `5 [EXE]` | `P=nRT/V` | `P= \| 1396.82088` | boxed D above number; (Enter value for V.) |

- Remarks: none.

## 66. Equation of State of Ideal Gas (2) (printed p. 147)
- Formula: V = n * R * T / P   (n, T, P > 0)
- Variables: n is number of mols, T is absolute temperature, P is pressure, R is gas constant
- Purpose: Used to determine volume for a gas when its number of mols, absolute temperature and pressure are known.
- Example: Determine the volume of a n = 2 mol gas with an absolute temperature of T = 242K and a pressure of P = 30 N/m^2.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 66 [FMLA]` | `V=nRT/P` | `n? \| 0.` | boxed D above number; "R" bold; "V" glyph with rounded bottom (resembles "U"); (Recall equation of state of ideal gas (2).) |
| `2 [EXE]` | `V=nRT/P` | `T? \| 0.` | boxed D above number; (Enter value for n.) |
| `242 [EXE]` | `V=nRT/P` | `P? \| 0.` | boxed D above number; (Enter value for T.) |
| `30 [EXE]` | `V=nRT/P` | `V= \| 134.139148` | boxed D above number; (Enter value for P.) |

- Remarks: none.

## 67. Equation of State of Ideal Gas (3) (printed p. 148)
- Formula: T = P * V / (n * R)   (P, V, n > 0)
- Variables: n is number of mols, P is pressure, V is volume, R is gas constant
- Purpose: Used to determine absolute temperature for a gas when its number of mols, pressure, and volume are known.
- Example: Determine the absolute temperature of a n = 3 mol gas with a pressure of P = 24 N/m^2 and volume of V = 8 m^3.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 67 [FMLA]` | `T=PV/nR` | `P? \| 0.` | boxed D above number; "R" bold; (Recall equation of state of ideal gas (3).) |
| `24 [EXE]` | `T=PV/nR` | `V? \| 0.` | boxed D above number; (Enter value for P.) |
| `8 [EXE]` | `T=PV/nR` | `n? \| 0.` | boxed D above number; (Enter value for V.) |
| `3 [EXE]` | `T=PV/nR` | `T= \| 7.697479436` | boxed D above number; (Enter value for n.) |

- Remarks: none.

## 68. Equation of State of Ideal Gas (4) (printed p. 149)
- Formula: n = P * V / (R * T)   (P, V, T > 0)
- Variables: P is pressure, V is volume, T is absolute temperature, R is gas constant
- Purpose: Used to determine the number of mols for a gas when its pressure, volume, and absolute temperature are known.
- Example: Determine the number of mols of a gas with a pressure of P = 32 N/m^2, a volume of V = 6 m^3, and an absolute temperature of T = 246K.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 68 [FMLA]` | `n=PV/RT` | `P? \| 0.` | boxed D above number; "R" bold; (Recall equation of state of ideal gas (4).) |
| `32 [EXE]` | `n=PV/RT` | `V? \| 0.` | boxed D above number; (Enter value for P.) |
| `6 [EXE]` | `n=PV/RT` | `T? \| 0.` | boxed D above number; (Enter value for V.) |
| `246 [EXE]` | `n=PV/RT` | `n= \| 0.0938717` | boxed D above number; (Enter value for T.) |

- Remarks: none.

## 69. Quantity of Heat (printed p. 150)
- Formula: Q = m * c * T   (no condition printed)
- Variables: m is mass, c is specific heat, T is temperature.
- Purpose: Used to determine the quantity of heat required to raise the temperature of an object T degrees C when the mass and specific heat of the object are known.
- Example: Determine the quantity of heat required to raise wood with a mass of m = 460g and specific heat of c = 0.6cal/deg·g by T = 10 degrees C.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 69 [FMLA]` | `Q=mcT` | `m? \| 0.` | boxed D above number; "c" is a squarish small-capital-like C glyph; (Recall quantity of heat.) |
| `460 [EXE]` | `Q=mcT` | `c? \| 0.` | boxed D above number; (Enter value for m.) |
| `0.6 [EXE]` | `Q=mcT` | `T? \| 0.` | boxed D above number; (Enter value for c.) |
| `10 [EXE]` | `Q=mcT` | `Q= \| 2760.` | boxed D above number; (Enter value for T.) |

- Remarks: none.

## 70. Coulomb's Law (printed p. 151)
- Formula: F = (1 / (4π * ε_0)) * Q * q / r^2   (r > 0)
- Variables: Q and q are sizes of two electric charges, r is distance between charges, ε_0 is permittivity.
- Purpose: Used to determine the motive force between two electric charges when the size of the charges and the distance between them are known.
- Example: Determine the motive force between two electric charges of sizes Q = 3 × 10^-5 C (Coulombs) and q = 2 × 10^-5 C, with a distance of r = 0.5m between the charges.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 70 [FMLA]` | `F=(1/4πε0)xQq/` | `Q? \| 0.` | boxed D above number; → at right end between the lines (formula continues); upper line cut off at display width; "ε" bold, followed by a small "0" (ε0 = constant); "x" is the multiplication sign; "q" is the dot-matrix q (looks like a mirrored 9 / "ᑫ"); (Recall Coulomb's law.) |
| `3 [EXP] [(-)] 5 [EXE]` | `F=(1/4πε0)xQq/` | `q? \| 0.` | boxed D above number; → at right end; (Enter value for Q.) |
| `2 [EXP] [(-)] 5 [EXE]` | `F=(1/4πε0)xQq/` | `r? \| 0.` | boxed D above number; → at right end; (Enter value for q.) |
| `0.5 [EXE]` | `F=(1/4πε0)xQq/` | `F= \| 21.57012429` | boxed D above number; → at right end; (Enter value for r.) |

- Remarks: none.

## 71. Magnetic Force (printed p. 152)
- Formula: F = i * B * ℓ * sin θ   (ℓ > 0, 0° ≤ |θ| ≤ 90°)
- Variables: F is motive force of conductor, i is current flowing through conductor, B is magnetic flux density, ℓ is length of conductor, θ is angle formed by conductor and magnetic field
- Purpose: Used to determine the motive force for a current flowing in a conductor which is caused within a magnetic field of uniform magnetic flux density.
- Example: Determine the motive force of a conductor when a current of i = 4A flows through a conductor of length ℓ = 1.2m. The angle between the conductor and a uniform magnetic field with a magnetic flux density of B = 0.7T is θ = 30 degrees.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[MODE] [4] [EXE]` | (no display shown) | (no display shown) | (Degree) |
| `[AC] 71 [FMLA]` | `F=iBℓsin θ` | `i? \| 0.` | boxed D above number; ℓ = script-ell glyph resembling "l"; "sin" bold function token; (Recall magnetic force.) |
| `4 [EXE]` | `F=iBℓsin θ` | `B? \| 0.` | boxed D above number; (Enter value for i.) |
| `0.7 [EXE]` | `F=iBℓsin θ` | `ℓ? \| 0.` | boxed D above number; (Enter value for B.) |
| `1.2 [EXE]` | `F=iBℓsin θ` | `θ? \| 0.` | boxed D above number; (Enter value for ℓ.) |
| `30 [EXE]` | `F=iBℓsin θ` | `F= \| 1.68` | boxed D above number; (Enter value for θ.) |

- Remarks: none.

## 72. Resistance of a Conductor (printed p. 153)
- Formula: R = ρ * ℓ / S   (S, ℓ, ρ > 0)
- Variables: ℓ is length of conductor, S is cross sectional area of conductor, ρ is resistance of material from which conductor is formed
- Purpose: Used to determine the resistance of a conductor when the length and cross sectional area, as well as the resistance of the material from which the conductor is made are known.
- Example: Determine the resistance of copper wire for a length of ℓ = 20m and cross sectional area of S = 1.6mm^2 (1.6 × 10^-6 m^2). (The resistance of copper wire is ρ = 1.72 × 10^-8 ohm·m.)
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 72 [FMLA]` | `R=ρℓ/S` | `ρ? \| 0.` | boxed D above number; ρ is a dot-matrix rho glyph resembling "P"/"ρ"; ℓ = script-ell glyph resembling "l"; (Recall resistance of a conductor.) |
| `1.72 [EXP] [(-)] 8 [EXE]` | `R=ρℓ/S` | `ℓ? \| 0.` | boxed D above number; (Enter value for ρ.) |
| `20 [EXE]` | `R=ρℓ/S` | `S? \| 0.` | boxed D above number; (Enter value for ℓ.) |
| `1.6 [EXP] [(-)] 6 [EXE]` | `R=ρℓ/S` | `R= \| 0.215` | boxed D above number; (Enter value for S.) |

- Remarks: none.

## 73. Frequency of Electric Oscillation (printed p. 154)
- Formula: f = 1 / (2π * sqrt(L * C))   (L, C > 0)
- Variables: L is self-inductance, C is electric capacity
- Purpose: Used to determine the harmonic oscillation frequency of a circuit when the self-inductance and electric capacity of the condensor are known.
- Example: Determine the harmonic oscillation frequency of a circuit with self-inductance L = 60mH (millihenry), and an electric capacity of C = 90pF.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 73 [FMLA]` | `f=1/2π√(LC)` | `L? \| 0.` | boxed D above number; (Recall frequency of electric oscillation.) |
| `60 [EXP] [(-)] 3 [EXE]` | `f=1/2π√(LC)` | `C? \| 0.` | boxed D above number; (Enter value for L.) |
| `90 [EXP] [(-)] 12 [EXE]` | `f=1/2π√(LC)` | `f= \| 68489.38267` | boxed D above number; (Enter value for C.) |
| `[ENG]` | `f=1/2π√(LC)` | `f= \| 68.48938267^03` | boxed D above number; exponent "03" printed small and raised at right (engineering notation); no explanation text in the left column |

- Remarks: Pressing [ENG] converts the result to engineering notation.

## 74. Average Gaseous Molecular Speed (printed p. 155)
- Formula: v = sqrt(3 * R * T / M)   (M, T > 0)
- Variables: T is absolute temperature, M is molecular weight, R is gas constant
- Purpose: Used to determine average gaseous molecular speed for a gas when its temperature and molecular weight are known.
- Example: Determine the average gaseous molecular speed for oxygen which has a molecular weight of M = 32 × 10^-3 kg/mol and atmospheric temperature of 15 degrees C (absolute temperature T = 288.2K).
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 74 [FMLA]` | `v=√(3RT/M)` | `T? \| 0.` | boxed D above number; "R" bold (gas constant); (Recall average gaseous molecular speed.) |
| `288.2 [EXE]` | `v=√(3RT/M)` | `M? \| 0.` | boxed D above number; (Enter value for T.) |
| `32 [EXP] [(-)] 3 [EXE]` | `v=√(3RT/M)` | `v= \| 473.9672617` | boxed D above number; (Enter value for M.) |

- Remarks: none.

## 75. Electronic Kinetic Energy in Magnetic Field (printed p. 156)
- Formula: T = (1/2) * m * v^2 = (1/2) * (q^2 * B^2 / m) * R^2   (m > 0, B > 0, R > 0)
- Variables: T is kinetic energy, q is electron charge, B is magnetic flux density, m is electron mass, R is radius of circular motion
- Purpose: Used to determine the electronic kinetic energy when the radius of circular motion of the electrons determined by the magnetic flux density of the magnetic field is known.
- Example: Determine the kinetic energy of electrons moving in a circle with a radius of R = 1.2 × 10^-1 m, within a magnetic field with a magnetic flux density of B = 0.8 Wb/m^2 (Wb = Weber).
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 75 [FMLA]` | `T=q²B²R²/2m` | `q? \| 0.` | boxed D above number; "q" is the dot-matrix q (mirrored-9 shape); (Recall electronic kinetic energy in magnetic field.) |
| `[ALPHA] [CONST] [e] [EXE]` | `T=q²B²R²/2m` | `B? \| 0.` | boxed D above number; the third key is printed as a key with an encircled/bold "e" (elementary charge constant); (Enter elementary charge.) |
| `0.8 [EXE]` | `T=q²B²R²/2m` | `R? \| 0.` | boxed D above number; (Enter value for B.) |
| `1.2 [EXP] [(-)] 1 [EXE]` | `T=q²B²R²/2m` | `m? \| 0.` | boxed D above number; (Enter value for R.) |
| `[ALPHA] [CONST] [me] [EXE]` | `T=q²B²R²/2m` | `T= \| 1.298505846^-10` | boxed D above number; exponent "-10" small and raised; the third key is labelled "me" (electron mass constant); (Enter electron mass.) |

- Remarks: q and m are entered from the built-in constants (elementary charge e, electron mass me) via [ALPHA] [CONST].

## 76. Strength of Electric Field (printed p. 157)
- Formula: E = Q / (4π * ε_0 * r^2)   (= 9 × 10^9 * Q / r^2)   (r > 0)
- Variables: Q is quantity of electricity, r is distance from electric charge
- Purpose: Used to determine the strength of an electric field at a given distance from the electric charge when the quantity of the electricity is known.
- Example: Determine the strength of an electric field at a point which is r = 20cm distant from the electric charge when the quantity of the electricity is Q = 3 × 10^-7 C.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 76 [FMLA]` | `E=Q/4πε0r²` | `Q? \| 0.` | boxed D above number; "ε" bold followed by small "0" (ε0 constant), with blank-looking gaps around "0"; (Recall strength of electric field.) |
| `3 [EXP] [(-)] 7 [EXE]` | `E=Q/4πε0r²` | `r? \| 0.` | boxed D above number; (Enter value for Q.) |
| `0.2 [EXE]` | `E=Q/4πε0r²` | `E= \| 67406.6384` | boxed D above number; (Enter value for r.) |
| `[ENG]` | `E=Q/4πε0r²` | `E= \| 67.4066384^03` | boxed D above number; exponent "03" small and raised (engineering notation); no explanation text in the left column |

- Remarks: The example enters r = 20cm as 0.2 (m). [ENG] converts to engineering notation.

## 77. Energy Density Stored in Electrostatic Field (1) (printed p. 158)
- Formula: W = (1/2) * E * D   (E, D > 0)
- Variables: E is electric field, D is electric flux density
- Purpose: Used to determine the electric energy in a system which includes an electric substance when the strength of the electric field and the electric flux density are known.
- Example: Determine the energy density stored in an electrostatic field when the electric field with an electric flux density of D = 8 × 10^-5 C/m^2 in an electric field of E = 200V/m.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 77 [FMLA]` | `W=ED/2` | `E? \| 0.` | boxed D above number; "W" is a rounded dot-matrix W (looks like "ω"/"w"); (Recall energy density stored in electrostatic field (1).) |
| `200 [EXE]` | `W=ED/2` | `D? \| 0.` | boxed D above number; (Enter value for E.) |
| `8 [EXP] [(-)] 5 [EXE]` | `W=ED/2` | `W= \| 8.^-03` | boxed D above number; mantissa "8." with exponent "-03" small and raised; (Enter value for D.) |

- Remarks: none.

## 78. Energy Density Stored in Electrostatic Field (2) (printed p. 159)
- Formula: W = (1/2) * ε * E^2   (ε, E > 0)
- Variables: E is electric field, ε is permittivity
- Purpose: Used to determine the electric energy in a system which includes an electric substance when permittivity of the dielectric substance and the strength of the electric field are known.
- Example: Determine the electric energy density for mica with permittivity of ε = 6.2 × 10^-11 F/m within an electric field of E = 200 V/m.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 78 [FMLA]` | `W=εE²/2` | `ε? \| 0.` | boxed D above number; "W" rounded dot-matrix W; "ε" normal-weight epsilon (variable, not bold); (Recall energy density stored in electrostatic field (2).) |
| `6.2 [EXP] [(-)] 11 [EXE]` | `W=εE²/2` | `E? \| 0.` | boxed D above number; (Enter value for ε.) |
| `200 [EXE]` | `W=εE²/2` | `W= \| 1.24^-06` | boxed D above number; exponent "-06" small and raised; (Enter value for E.) |

- Remarks: none.

## 79. Energy Stored in Electrostatic Capacity (1) (printed p. 160)
- Formula: W = (1/2) * C * V^2   (no condition printed)
- Variables: C is electrostatic capacity, V is electric potential difference
- Purpose: Used to determine the energy stored in a conductor when the electrostatic capacity and electric potential difference of the conductor are known.
- Example: Determine the energy stored in a conductor with an electrostatic capacity of C = 6μF, and an electric potential difference of V = 700V.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 79 [FMLA]` | `W=CV²/2` | `C? \| 0.` | boxed D above number; "V" glyph with rounded bottom (resembles "U"); (Recall energy stored in electrostatic capacity (1).) |
| `6 [EXP] [(-)] 6 [EXE]` | `W=CV²/2` | `V? \| 0.` | boxed D above number; (Enter value for C.) |
| `700 [EXE]` | `W=CV²/2` | `W= \| 1.47` | boxed D above number; (Enter value for V.) |

- Remarks: none.

## 80. Energy Stored in Electrostatic Capacity (2) (printed p. 161)
- Formula: W = (1/2) * Q^2 / C   (C > 0)
- Variables: C is electrostatic capacity, Q is quantity of electricity
- Purpose: Used to determine the energy stored in a conductor when the quantity of electricity stored in the conductor and the electrostatic capacity are known.
- Example: Determine the energy stored in a conductor for a quantity of electricity Q = 4 × 10^-7 C and electrostatic capacity of C = 1.6μF.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 80 [FMLA]` | `W=Q²/2C` | `Q? \| 0.` | boxed D above number; (Recall energy stored in electrostatic capacity (2).) |
| `4 [EXP] [(-)] 7 [EXE]` | `W=Q²/2C` | `C? \| 0.` | boxed D above number; (Enter value for Q.) |
| `1.6 [EXP] [(-)] 6 [EXE]` | `W=Q²/2C` | `W= \| 5.^-08` | boxed D above number; mantissa "5." with exponent "-08" small and raised; (Enter value for C.) |

- Remarks: none.

## 81. Energy Stored in Electrostatic Capacity (3) (printed p. 162)
- Formula: W = (1/2) * Q * V   (no condition printed)
- Variables: Q is capacity of electricity, V is potential difference
- Purpose: Used to determine the energy stored in a conductor when the capacity of electricity stored in the conductor and the potential difference are known.
- Example: Determine the energy stored in a conductor with for a capacity of electricity Q = 1.2 × 10^-5 C and potential difference of V = 70V.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 81 [FMLA]` | `W=QV/2` | `Q? \| 0.` | boxed D above number; "V" glyph with rounded bottom (resembles "U"); (Recall energy stored in electrostatic capacity (3).) |
| `1.2 [EXP] [(-)] 5 [EXE]` | `W=QV/2` | `V? \| 0.` | boxed D above number; (Enter value for Q.) |
| `70 [EXE]` | `W=QV/2` | `W= \| 4.2^-04` | boxed D above number; exponent "-04" small and raised; (Enter value for V.) |

- Remarks: none.

## 82. Force Exerting on Magnetic Pole (printed p. 163)
- Formula: F = m * H   (m, H > 0)
- Variables: m is magnetic charge, H is magnetic field strength
- Purpose: Used to determine the strength of a magnetic pole when the magnetic charge and magnetic field strength are known.
- Example: Determine the strength of a magnetic pole for a magnetic charge of m = 2 ampere-turn/m, and a magnetic field strength of H = 3 × 10^-3 Wb (Weber).
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 82 [FMLA]` | `F=mH` | `m? \| 0.` | boxed D above number; (Recall force exerting on magnetic pole.) |
| `2 [EXE]` | `F=mH` | `H? \| 0.` | boxed D above number; (Enter value for m.) |
| `3 [EXP] [(-)] 3 [EXE]` | `F=mH` | `F= \| 6.^-03` | boxed D above number; mantissa "6." with exponent "-03" small and raised; (Enter value for H.) |

- Remarks: none.

## 83. Magnetic Energy of Inductance (printed p. 164)
- Formula: W = (1/2) * L * I^2   (L, I > 0)
- Variables: L is self-inductance of coil, I is current flowing in coil
- Purpose: Used to determine the electromagnetic energy stored in a coil when the self-inductance of the coil and current are known.
- Example: Determine the electromagnetic energy stored in a coil when a current of I = 6A flows to a coil with a self-inductance of L = 0.07H.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 83 [FMLA]` | `W=LI²/2` | `L? \| 0.` | boxed D above number; "I" serifed capital I; (Recall magnetic energy of inductance.) |
| `0.07 [EXE]` | `W=LI²/2` | `I? \| 0.` | boxed D above number; (Enter value for L.) |
| `6 [EXE]` | `W=LI²/2` | `W= \| 1.26` | boxed D above number; (Enter value for I.) |

- Remarks: none.

## 84. Electrostatic Capacity between Parallel Plates (printed p. 165)
- Formula: C = ε * S / d   (S, d > 0)
- Variables: ε is dielectric constant, S is area of parallel plates, d is distance between parallel plates
- Purpose: Used to determine the electrostatic capacity stored between parallel plates when the dielectric constant of the material used in the plates, the area of parallel plates and the distance between the plates are known.
- Example: Determine the electrostatic capacity stored between parallel plates with a dielectric constant of 2, when the area of the plates is S = 50cm^2 (50 × 10^-4 m^2), and the distance between the two plates is d = 2 cm (2 × 10^-2 m).
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 84 [FMLA]` | `C=εS/d` | `ε? \| 0.` | boxed D above number; (Recall electrostatic capacity between parallel plates.) |
| `2 [ALPHA] [CONST] [ε0] [EXE]` | `C=εS/d` | `S? \| 0.` | boxed D above number; "[ε0]" is the key labelled ε with subscript 0 (permittivity of vacuum constant); i.e. 2 × ε0 is entered (implicit multiplication); (Enter value for ε.) |
| `50 [EXP] [(-)] 4 [EXE]` | `C=εS/d` | `d? \| 0.` | boxed D above number; (Enter value for S.) |
| `2 [EXP] [(-)] 2 [EXE]` | `C=εS/d` | `C= \| 4.427093909^-12` | boxed D above number; exponent "-12" small and raised; (Enter value for d.) |

- Remarks: ε is entered as dielectric constant 2 times the built-in constant ε0.

## 85. Impedance in LR Series Circuit (printed p. 166)
- Formula: Z = sqrt(R^2 + (2π * f * L)^2)   (= sqrt(R^2 + ω^2 * L^2))   (R, f, L > 0)
- Variables: R is resistance, f is frequency, L is inductance
- Purpose: Used to determine the impedance of an LR series circuit when the frequency, resistance and inductance are known.
- Example: Determine the impedance for an LR series circuit with resistance of R = 8 ohms and inductance of L = 0.05H, for a frequency of f = 50Hz.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 85 [FMLA]` | `Z=√(R²+(2πfL)²` | `R? \| 0.` | boxed D above number; → at right end between the lines (formula continues); upper line cut off at display width; (Recall impedance in LR series circuit.) |
| `8 [EXE]` | `Z=√(R²+(2πfL)²` | `f? \| 0.` | boxed D above number; → at right end; (Enter value for R.) |
| `50 [EXE]` | `Z=√(R²+(2πfL)²` | `L? \| 0.` | boxed D above number; → at right end; (Enter value for f.) |
| `0.05 [EXE]` | `Z=√(R²+(2πfL)²` | `Z= \| 17.62782204` | boxed D above number; → at right end; (Enter value for L.) |

- Remarks: none.

## 86. Impedance in RC Series Circuit (printed p. 167)
- Formula: Z = sqrt(R^2 + 1 / (2π * f * C)^2)   (= sqrt(R^2 + 1 / (ω^2 * C^2)))   (R, f, C > 0)
- Variables: R is resistance, f is frequency, C is electric capacity
- Purpose: Used to determine the impedance of an RC series circuit of frequency f when the resistance and electric capacity are known.
- Example: Determine the impedance for an RC series circuit with resistance of R = 12 ohms and electric capacity of C = 30μF (30 × 10^-6 F), for a frequency of f = 60Hz.
- Steps:

| Operation | Upper line | Lower line | Notes |
|---|---|---|---|
| `[AC] 86 [FMLA]` | `Z=√(R²+1/(2πfC` | `R? \| 0.` | boxed D above number; → at right end between the lines (formula continues); upper line cut off at display width; (Recall impedance in RC series circuit.) |
| `12 [EXE]` | `Z=√(R²+1/(2πfC` | `f? \| 0.` | boxed D above number; → at right end; (Enter value for R.) |
| `60 [EXE]` | `Z=√(R²+1/(2πfC` | `C? \| 0.` | boxed D above number; → at right end; (Enter value for f.) |
| `30 [EXP] [(-)] 6 [EXE]` | `Z=√(R²+1/(2πfC` | `Z= \| 89.22999812` | boxed D above number; → at right end; (Enter value for C.) |

- Remarks: none.
