package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.ShouldStatement
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

/** योगः पञ्चभिः समः भवेत्: a विधिलिङ् statement tests the program. */
class ShouldStatementTest {
    private var next = 0
    private val sum = "द्वि + ओस् त्रि + आम् च योग + सुँ"
    private val be = "भू + लिङ् + तिप् ।"

    private fun compiled(source: String): Throwable? = runCatching {
        PaniniRuntime.captureConsole<Any?> { BytecodeCompiler.compileAndLoad(source, "Should${next++}").getMethod("execute").invoke(null) }
    }.exceptionOrNull()?.let { thrown -> generateSequence(thrown) { it.cause }.firstOrNull { it is CompiledPaniniExecutionException } ?: thrown }

    private fun assertHolds(source: String) {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.all { it is ExecutionResult.Success }, "$results")
        assertEquals(null, compiled(source))
    }

    private fun assertFailsIn(source: String) {
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last())
        assertEquals(ShouldStatement.CODE, failure.diagnostic?.code, failure.message)
        val error = assertIs<CompiledPaniniExecutionException>(compiled(source))
        assertEquals(ShouldStatement.CODE, error.diagnostic?.code)
        assertEquals(failure.message, error.message)
    }

    @Test fun `what holds passes in silence`() {
        assertHolds("$sum पञ्चन् + भिस् सम + सुँ $be")
        assertHolds("$sum चतुर् + भ्यस् अधिक + सुँ असँ + लिङ् + तिप् ।")
        assertHolds("$sum चतुर् + भिस् सम + सुँ न $be")
    }

    @Test fun `what does not hold fails alike in both backends`() {
        assertFailsIn("$sum चतुर् + भिस् सम + सुँ $be")
        assertFailsIn("$sum पञ्चन् + भिस् सम + सुँ न $be")
    }

    @Test fun `it follows the program's values, also in a block`() = assertHolds(
        "एक + अम् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\nयावत् अङ्क + सुँ त्रि + भ्यस् न्यून + सुँ असँ + लट् + तिप् तावत् अथ " +
            "अङ्क + सुँ त्रि + भ्यस् न्यून + सुँ $be अङ्क + अम् एक + अम् च युज् + णिच् + क्त्वा अङ्क + ङि स्था + णिच् + लोट् + सिप् । इति ।\n" +
            "अङ्क + सुँ त्रि + भिस् सम + सुँ $be")

    @Test fun `अन्यथा may catch it`() = assertHolds("$sum चतुर् + भिस् सम + सुँ ${be.removeSuffix("।")} अन्यथा एक + अम् मुद्र् + णिच् + लोट् + सिप् ।")
}
