package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** prime_check, list_reverse, stack and count_matching print the same in both backends. */
class SmallAlgorithmExamplesTest {
    private fun example(name: String) = File("examples/algorithms/$name.pvm").readText(Charsets.UTF_8)

    private fun interpreted(source: String): List<String> {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.all { it is ExecutionResult.Success }, results.filterIsInstance<ExecutionResult.Failure>().toString())
        return results.filterIsInstance<ExecutionResult.Success>().map { it.value }
    }

    private fun compiledLast(source: String, name: String): String {
        @Suppress("UNCHECKED_CAST")
        val values = BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>
        return values.getValue("LastResult").toDisplayText()
    }

    private fun check(source: String, name: String, expectedLast: String) {
        assertEquals(expectedLast, interpreted(source).last())
        assertEquals(expectedLast, compiledLast(source, name))
    }

    @Test fun `thirteen is prime`() = check(example("prime_check"), "PrimeThirteen", "सत्यम्")

    @Test fun `fifteen is not prime`() = check(
        example("prime_check").replace("त्रि + दशन् + शस् लक्ष्य", "पञ्चन् + दशन् + शस् लक्ष्य"), "PrimeFifteen", "असत्यम्")

    @Test fun `both reversals agree`() {
        val printed = interpreted(example("list_reverse")).filter { it.startsWith("[") }
        assertEquals(listOf("[चतुर्, त्रि, द्वि, एक]", "[चतुर्, त्रि, द्वि, एक]"), printed.takeLast(2))
        assertEquals("[चतुर्, त्रि, द्वि, एक]", compiledLast(example("list_reverse"), "ListReverse"))
    }

    @Test fun `the stack pops its last push`() {
        val printed = interpreted(example("stack"))
        // Each field read is itself a result, so the popped value comes before the reading of the rest.
        assertEquals(listOf("सप्तन्", "सप्तन्", "[पञ्चन्]", "[पञ्चन्]"), printed.takeLast(4))
        assertEquals("[पञ्चन्]", compiledLast(example("stack"), "StackPop"))
    }

    @Test fun `three members are even`() = check(example("count_matching"), "CountMatching", "त्रीणि")
}
