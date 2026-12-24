package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** Every example ends with the same result in the interpreter and the compiler. */
class ExampleParityTest {
    // Random draws and a stop marker (NaturalScriptStopTest) differ by design; an unapproved effect fails
    // differently in each (NeedsApproval, a refused call), as SmallAlgorithmExamplesTest checks.
    // io_demo reads input: with no host the interpreter gets a placeholder, a compiled main reads standard input.
    private val apart = setOf("dice_opposite_face", "lotto_guesser", "random_demo", "two_sum", "external_demo", "io_demo")

    @Test fun `examples agree in both backends`() {
        val files = File("examples").walkTopDown().filter { it.extension == "pvm" && it.nameWithoutExtension !in apart }.sorted().toList()
        assertTrue(files.size > 80)
        val differences = files.mapIndexedNotNull { index, file ->
            val source = file.readText(Charsets.UTF_8)
            val results = PaniniVM().evalScript(source)
            // A loop's typed result is its परिणाम record (§12.3), which the compiler keeps; its display string is only the outcome.
            val interpreted = (results.last() as? ExecutionResult.Success)?.let { last ->
                (last.typedValue as? SanskritValue.Rupa)?.takeIf { last.loopOutcome != null }?.toDisplayText() ?: last.value
            } ?: results.last().toString()
            @Suppress("UNCHECKED_CAST")
            val compiled = runCatching {
                (BytecodeCompiler.compileAndLoad(source, "ExampleParity$index").getMethod("execute").invoke(null)
                    as Map<String, SanskritValue>).getValue("LastResult").toDisplayText()
            }.getOrElse { "${(it.cause ?: it).message}" }
            "${file.path}: $interpreted ≠ $compiled".takeIf { interpreted != compiled }
        }
        assertEquals(emptyList(), differences)
    }

    /** What an example prints, line by line: the interpreter's console results and the compiled program's standard output. */
    @Test fun `examples print the same lines in both backends`() {
        val files = File("examples").walkTopDown().filter { it.extension == "pvm" && it.nameWithoutExtension !in apart }.sorted().toList()
        val differences = files.mapIndexedNotNull { index, file ->
            val source = file.readText(Charsets.UTF_8)
            val interpreted = PaniniVM().evalScript(source).filterIsInstance<ExecutionResult.Success>()
                .filter { it.outputKind == dev.panini.execution.OutputKind.CONSOLE }.flatMap { it.value.lines() }.map(String::trim).filter(String::isNotEmpty)
            val compiled = PaniniRuntime.captureConsole {
                runCatching { BytecodeCompiler.compileAndLoad(source, "ExamplePrints$index").getMethod("execute").invoke(null) }
            }.second.flatMap { it.lines() }.map(String::trim).filter(String::isNotEmpty)
            "${file.path}: $interpreted ≠ $compiled".takeIf { interpreted != compiled }
        }
        assertEquals(emptyList(), differences)
    }
}
