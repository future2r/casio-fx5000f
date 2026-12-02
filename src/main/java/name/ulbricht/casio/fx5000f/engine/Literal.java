package name.ulbricht.casio.fx5000f.engine;

import java.math.BigDecimal;

/// A displayed result taken over into a new calculation, as when an operator key is pressed right
/// after a result: the input line then starts with the value as it was displayed.
///
/// @param value the value
/// @param text  the value as shown on the upper display
public record Literal(BigDecimal value, String text) implements Step {
}
