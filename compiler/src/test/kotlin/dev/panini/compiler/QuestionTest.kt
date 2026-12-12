package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** कति, कः and के asked of a list are answered by printing, the same in both backends. */
class QuestionTest {
    private val list = "एक + सुँ सप्तन् + जस् नवन् + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n"
    private var next = 0

    private fun assertPrints(expected: List<String>, source: String) {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it !is ExecutionResult.Success }, "$results")
        assertEquals(expected, results.filterIsInstance<ExecutionResult.Success>()
            .filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }, "interpreter")
        assertEquals(expected, PaniniRuntime.captureConsole<Any?> {
            BytecodeCompiler.compileAndLoad(source, "Question${next++}").getMethod("execute").invoke(null)
        }.second, "compiler")
    }

    @Test fun `कति counts the members that fit`() {
        assertPrints(listOf("द्वे"), list + "सूची + ङि किम् + डति + जस् पञ्चन् + भ्यस् अधिक + जस् असँ + लट् + झि ।")
        assertPrints(listOf("शून्यम्"), list + "सूची + ङि किम् + डति + जस् दशन् + भ्यस् अधिक + जस् असँ + लट् + झि ।")
    }

    @Test fun `कः names the one member that fits`() =
        assertPrints(listOf("एक"), list + "सूची + ङि किम् + सुँ पञ्चन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् ।")

    @Test fun `के names every member that fits`() =
        assertPrints(listOf("[सप्तन्, नवन्]"), list + "सूची + ङि किम् + जस् पञ्चन् + भ्यस् अधिक + जस् असँ + लट् + झि ।")

    @Test fun `कति elsewhere is an error, not a crash`() {
        assertTrue(PaniniVM().evalScript("किम् + डति + शस् मुद्र् + णिच् + लोट् + सिप् ।").last() is ExecutionResult.Failure)
    }
}
