package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

/** A passive main verb after क्त्वा (3.4.21 needs one agent, not one voice), and causative passives by 1.4.52. */
class PassivePriorActionTest {
    @Suppress("UNCHECKED_CAST")
    private fun compiled(source: String, name: String) =
        BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>

    private fun printed(source: String) = PaniniVM().evalScript(source).also { results ->
        results.filterIsInstance<ExecutionResult.Failure>().firstOrNull()?.let { error(it.toString()) }
    }.filterIsInstance<ExecutionResult.Success>().filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }

    @Test fun `a passive display prints the prior result`() {
        assertEquals(listOf("त्रीणि"), printed("एक + अम् द्वि + औट् च युज् + णिच् + क्त्वा मुद्र् + यक् + लोट् + त ।"))
        assertEquals(listOf("त्रीणि"), printed("एक + अम् द्वि + औट् च युज् + णिच् + क्त्वा फल + सुँ मुद्र् + यक् + लोट् + त ।"))
    }

    @Test fun `a passive patient that is written is kept`() =
        assertEquals(listOf("पञ्चन्"), printed("एक + अम् द्वि + औट् च युज् + णिच् + क्त्वा पञ्चन् + जस् राम + टा मुद्र् + यक् + लोट् + झ ।"))

    @Test fun `a passive placing keeps the prior result`() {
        val source = "चतुर् + शस् त्रि + शस् च युज् + णिच् + क्त्वा राशि + ङि स्था + णिच् + यक् + लोट् + त ।\n" +
            "राशि + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।"
        val result = PaniniVM().evalScript(source).last()
        assertEquals(8L, assertIs<SanskritValue.Sankhya>(assertIs<ExecutionResult.Success>(result, result.toString()).typedValue).value)
        assertEquals(8L, assertIs<SanskritValue.Sankhya>(compiled(source, "PassivePlacing").getValue("LastResult")).value)
    }

    @Test fun `the causee of a causative passive is its object`() {
        // 1.4.52: स्था is akarmaka, so its causee is the karman the passive expresses.
        val source = "एक + सुँ राशि + ङि स्था + णिच् + यक् + लोट् + त ।\nराशि + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।"
        val result = PaniniVM().evalScript(source).last()
        assertEquals(3L, assertIs<SanskritValue.Sankhya>(assertIs<ExecutionResult.Success>(result, result.toString()).typedValue).value)
        assertEquals(listOf("एक"), printed("एक + सुँ मुद्र् + णिच् + यक् + लोट् + त ।"))
    }
}
