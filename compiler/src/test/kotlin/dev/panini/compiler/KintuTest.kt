package dev.panini.compiler

import dev.panini.execution.*
import kotlin.test.*

/** किन्तु between two sentences: both are done, in order, by the interpreter and by a compiled program. */
class KintuTest {
    private val source = "सप्तन् + शस् मुद्र् + णिच् + लोट् + सिप् किन्तु नवन् + शस् मुद्र् + णिच् + लोट् + सिप् ।"

    @Test fun `the interpreter does both`() {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
        assertEquals(listOf("सप्तन्", "नवन्"), results.filterIsInstance<ExecutionResult.Success>().filter { it.outputKind == OutputKind.CONSOLE }.map { it.value })
    }

    @Test fun `a compiled program does both`() {
        val generated = BytecodeCompiler.compileAndLoad(source, "KintuProgram")
        @Suppress("UNCHECKED_CAST") val values = generated.getMethod("execute").invoke(null) as Map<String, SanskritValue>
        assertEquals("नवन्", values.getValue("LastResult").toDisplayText())
    }
}
