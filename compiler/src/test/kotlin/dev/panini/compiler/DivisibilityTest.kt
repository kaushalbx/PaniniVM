package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** विभाज्य (वि + भज् + णिच् + यत्) with an instrumental divisor, in every place a predicate stands, in both backends. */
class DivisibilityTest {
    private val range = "एक + ङसिँ दशन् + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।\n"
    private var next = 0

    private fun assertPrints(expected: List<String>, source: String) {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it !is ExecutionResult.Success }, "$results")
        assertEquals(expected, results.filterIsInstance<ExecutionResult.Success>()
            .filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }, "interpreter")
        assertEquals(expected, PaniniRuntime.captureConsole<Any?> {
            BytecodeCompiler.compileAndLoad(source, "Divisibility${next++}").getMethod("execute").invoke(null)
        }.second, "compiler")
    }

    @Test fun `divisible members are selected, counted and named`() = assertPrints(
        listOf("[त्रीणि, षट्, नव]", "पञ्च", "[द्वे, चत्वारि, षट्, अष्ट, दश]"), range +
            "सीमा + ङि यद् + जस् त्रि + भिस् वि + भज् + णिच् + यत् + जस् असँ + लट् + झि तद् + शस् मुद्र् + णिच् + लोट् + सिप् ।\n" +
            "सीमा + ङि किम् + डति + जस् द्वि + भ्याम् वि + भज् + णिच् + यत् + जस् असँ + लट् + झि ।\n" +
            "सीमा + ङि किम् + जस् द्वि + भ्याम् वि + भज् + णिच् + यत् + जस् असँ + लट् + झि ।")

    @Test fun `in a condition and a self test`() = assertPrints(listOf("सत्यम्"),
        "यदि नवन् + जस् त्रि + भिस् वि + भज् + णिच् + यत् + जस् असँ + लट् + झि तर्हि सत्य + अम् मुद्र् + णिच् + लोट् + सिप् ।\n" +
            "सप्तन् + जस् त्रि + भिस् वि + भज् + णिच् + यत् + जस् न भू + लिङ् + झि ।")

    @Test fun `a self test that does not hold fails`() {
        assertTrue(PaniniVM().evalScript("सप्तन् + जस् त्रि + भिस् वि + भज् + णिच् + यत् + जस् भू + लिङ् + झि ।").last() is ExecutionResult.Failure)
    }
}
