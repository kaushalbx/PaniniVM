package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

/** दत्तसूच्यां न्यूनतमः compared (सम, न्यून, अधिक) with a number or a named value, in both backends. */
class SuperlativeComparisonTest {
    private val header = """
        पञ्चन् + जस् एक + सुँ चतुर् + जस् इति
        दत्तसूची + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।
        त्रि + शस् सीमा + ङि स्था + णिच् + लोट् + सिप् ।
        शून्य + अम् निर्णय + ङि स्था + णिच् + लोट् + सिप् ।
    """.trimIndent()

    private fun program(condition: String) =
        "$header\nयदि $condition तर्हि एक + अम् निर्णय + ङि स्था + णिच् + लोट् + सिप् ।\nनिर्णय + अम् मुद्र् + णिच् + लोट् + सिप् ।"

    private fun interpreted(source: String) =
        assertIs<ExecutionResult.Success>(PaniniVM().evalScript(source).last()).value

    private fun compiled(source: String, name: String): Long {
        @Suppress("UNCHECKED_CAST")
        val values = BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>
        return assertIs<SanskritValue.Sankhya>(values["निर्णय"], values.keys.toString()).value
    }

    @Test fun `superlatives of a named list compare in both backends`() {
        val cases = listOf(
            "दत्तसूची + सुप् न्यून + तमप् + सुँ एक + टा सम + सुँ असँ + लट् + तिप्" to 1L,
            "दत्तसूची + सुप् न्यून + तमप् + सुँ सीमा + ङसिँ न्यून + सुँ असँ + लट् + तिप्" to 1L,
            "दत्तसूची + सुप् अधिक + तमप् + सुँ सीमा + ङसिँ अधिक + सुँ असँ + लट् + तिप्" to 1L,
            "दत्तसूची + सुप् अधिक + तमप् + सुँ सीमा + टा सम + सुँ असँ + लट् + तिप्" to 0L,
            "दत्तसूची + सुप् न्यून + तमप् + सुँ द्वि + भ्याम् न्यून + सुँ असँ + लट् + तिप्" to 1L,
        )
        cases.forEachIndexed { index, (condition, expected) ->
            val source = program(condition)
            assertEquals(if (expected == 1L) "एक" else "शून्य", interpreted(source), condition)
            assertEquals(expected, compiled(source, "SuperlativeComparison$index"), condition)
        }
    }
}
