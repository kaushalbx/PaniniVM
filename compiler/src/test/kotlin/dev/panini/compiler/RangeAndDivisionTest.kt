package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** A range read as the numbers it holds, and the remainder and quotient of a division, in both backends. */
class RangeAndDivisionTest {
    private val range = "एक + ङसिँ दशन् + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।\n"
    private val show = "मुद्र् + णिच् + लोट् + सिप्"
    private var next = 0

    private fun compiled(source: String) = PaniniRuntime.captureConsole<Any?> {
        BytecodeCompiler.compileAndLoad(source, "RangeDivision${next++}").getMethod("execute").invoke(null)
    }.second

    private fun printed(source: String): List<String> {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it !is ExecutionResult.Success }, "$results")
        return results.filterIsInstance<ExecutionResult.Success>().filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }
    }

    private fun assertPrints(expected: List<String>, source: String) {
        assertEquals(expected, printed(source), "interpreter")
        assertEquals(expected, compiled(source), "compiler")
    }

    @Test fun `the sum and product of a range`() {
        assertPrints(listOf("पञ्चपञ्चाशत्"), range + "सीमा + ङस् योग + अम् $show ।")
        assertPrints(listOf("चतुर्विंशतिः"), "एक + ङसिँ चतुर् + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।\n" +
            "सीमा + ङस् घात + अम् $show ।")
    }

    @Test fun `a range is visited member by member`() = assertPrints(listOf("एकम्", "द्वे", "त्रीणि"),
        "एक + ङसिँ त्रि + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।\n" +
            "सीमा + ङस् एकैक + अम् सङ्ख्या + अम् ग्रह् + क्त्वा सङ्ख्या + अम् $show ।")

    @Test fun `remainder and quotient`() {
        assertPrints(listOf("द्वे"), "सप्तन् + दशन् + आम् पञ्चन् + आम् च शेष + अम् $show ।")
        assertPrints(listOf("त्रीणि"), "सप्तन् + दशन् + आम् पञ्चन् + आम् च लब्धि + अम् $show ।")
    }

    @Test fun `a remainder by zero is an error`() {
        assertTrue(PaniniVM().evalScript("सप्तन् + आम् शून्य + ङस् च शेष + अम् $show ।").last() is ExecutionResult.Failure)
    }
}
