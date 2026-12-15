package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import kotlin.test.Test
import kotlin.test.assertEquals

class LoopScriptStopTest {
    @Test
    fun `विरम in a यावत् loop ends the script in both backends`() {
        val source = "त्रि + कृत्वसुच् यावत् एक + सुँ एक + टा सम + सुँ असँ + लट् + तिप् तावत् " +
            "एक + अम् मुद्र् + णिच् + क्त्वा वि + रमुँ + लोट् + सिप् ।\nएक + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val interpreted = PaniniVM().evalScript(source).filterIsInstance<ExecutionResult.Success>()
            .filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }
        val compiled = PaniniRuntime.captureConsole<Any?> {
            BytecodeCompiler.compileAndLoad(source, "LoopScriptStop").getMethod("execute").invoke(null)
        }.second
        assertEquals(1, interpreted.size, "$interpreted")
        assertEquals(interpreted, compiled)
    }
}
