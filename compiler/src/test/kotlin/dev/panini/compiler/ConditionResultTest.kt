package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

/** A condition is judged, not performed: फल in its branch is the result of the action before the condition. */
class ConditionResultTest {
    private fun program(start: String) = """
        $start + शस् एक + अम् च युज् + णिच् + लोट् + सिप् ।
        यदि फल + सुँ षष् + भिस् सम + सुँ असँ + लट् + तिप्
        तर्हि फल + अम् एक + अम् च युज् + णिच् + लोट् + सिप्
        अन्यथा यदि फल + सुँ षष् + भ्यस् न्यून + सुँ असँ + लट् + तिप्
        तर्हि फल + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप्
        अन्यथा फल + अम् एक + अम् च वि + युज् + णिच् + लोट् + सिप्
        ततः अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
        अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।
    """.trimIndent()

    @Test fun `each branch reads the number the condition tested, in both backends`() {
        listOf(Triple("पञ्चन्", 7L, "सप्त"), Triple("त्रि", 6L, "षट्"), Triple("सप्तन्", 7L, "सप्त")).forEachIndexed { index, (start, value, word) ->
            val source = program(start)
            val results = PaniniVM().evalScript(source)
            assertEquals(word, assertIs<ExecutionResult.Success>(results.last(), "$start: $results").value.toString(), start)
            val loaded = BytecodeCompiler.compileAndLoad(source, "ConditionResult${index}").getMethod("execute").invoke(null) as Map<*, *>
            assertEquals(value, assertIs<dev.panini.execution.SanskritValue.Sankhya>(loaded["अङ्क"]).value, start)
        }
    }

    @Test fun `a conditional that runs no branch leaves asatya in both backends`() {
        val source = """
पञ्चन् + शस् एक + अम् च युज् + णिच् + लोट् + सिप् ।
यदि फल + सुँ एक + टा सम + सुँ असँ + लट् + तिप् तर्हि एक + अम् मुद्र् + णिच् + लोट् + सिप् ।
फल + अम् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।
        """.trimIndent()
        val results = PaniniVM().evalScript(source)
        assertEquals("असत्यम्", assertIs<ExecutionResult.Success>(results.last(), results.toString()).value)
        val loaded = BytecodeCompiler.compileAndLoad(source, "ConditionNoBranch").getMethod("execute").invoke(null) as Map<*, *>
        assertEquals(false, assertIs<dev.panini.execution.SanskritValue.Satya>(loaded["अङ्क"]).boolean)
    }
}
