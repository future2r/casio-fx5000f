/// The calculator logic without user interface: keys, input line, evaluation and display contents.
///
/// [Calculator] is the entry point. The way of a key press through the package:
///
/// - [Keyboard], [Modifiers] and [KeyTokens] find out what the key means.
/// - [Worksheet] changes its state accordingly, with [InputLine] and [FormulaMemories].
/// - [Execution] and [Program] carry out an input line or formula statement by statement.
/// - [Processor] carries out a statement, with [Evaluator], [BaseNEvaluator] and [Statistics].
/// - [Display] shows the result, written by [Formatter] and [Radix].
///
/// The built-in formulas come from the [FormulaLibrary]; [Memory] is what is kept between two runs.
package name.ulbricht.casio.fx5000f.engine;
