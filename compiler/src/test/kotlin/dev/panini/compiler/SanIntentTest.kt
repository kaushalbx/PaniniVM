package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.PrakriyaDiagnosticSeverity
import dev.panini.execution.PrakriyaScriptValidator
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/** सन् is wishing to do (3.1.7): in लट् the action is stated as wished and runs nothing; it is done by writing it in लोट्. */
class SanIntentTest {
    private val add = "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n"
    private val wish = "चतुर् + शस् पञ्चन् + शस् च युज् + णिच् + सन् + लट् + तिप् ।\n"
    private val print = "फल + अम् मुद्र् + णिच् + लोट् + सिप् ।\n"

    private fun compiled(source: String, name: String): String {
        @Suppress("UNCHECKED_CAST")
        val values = BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>
        return values.getValue("LastResult").toDisplayText()
    }

    @Test fun `a wish in लट् runs nothing, in both backends`() {
        val source = add + wish + print
        val results = PaniniVM().evalScript(source)
        assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
        assertEquals("पञ्च", (results.last() as ExecutionResult.Success).value)
        assertEquals("पञ्च", compiled(source, "WishRunsNothing"))
    }

    @Test fun `a wish cannot be commanded`() {
        val source = "द्वि + औट् त्रि + शस् च युज् + णिच् + सन् + लोट् + सिप् ।\n"
        val failure = PaniniVM().evalScript(source).single()
        assertTrue(failure is ExecutionResult.Failure && failure.message.contains("इच्छा न आज्ञाप्यते"), failure.toString())
    }

    @Test fun `a wish never carried out is a warning, and doing it clears the warning`() {
        val undone = PrakriyaScriptValidator.validate(add + wish).filter { it.code == "INTENT_NOT_DONE" }
        assertEquals(1, undone.size, undone.toString())
        assertEquals(PrakriyaDiagnosticSeverity.WARNING, undone.single().severity)
        val done = wish + "चतुर् + शस् पञ्चन् + शस् च युज् + णिच् + लोट् + सिप् ।\n"
        assertFalse(PrakriyaScriptValidator.validate(done).any { it.code == "INTENT_NOT_DONE" })
    }
}
