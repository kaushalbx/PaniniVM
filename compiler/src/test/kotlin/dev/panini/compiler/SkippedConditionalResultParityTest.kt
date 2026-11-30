package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals

/** A यदि with no अन्यथा whose condition fails runs no branch; both backends then end on असत्यम्. */
class SkippedConditionalResultParityTest {
    private var counter = 0
    private val print5 = "पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् ।\n"

    private fun lastOfBoth(source: String): Pair<String, String> {
        val interpreted = (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value
        @Suppress("UNCHECKED_CAST")
        val compiled = (BytecodeCompiler.compileAndLoad(source, "SkippedConditional${counter++}").getMethod("execute")
            .invoke(null) as Map<String, SanskritValue>).getValue("LastResult").toDisplayText()
        return interpreted to compiled
    }

    @Test fun `a false order comparison leaves asatyam, not the earlier result`() = assertEquals("असत्यम्" to "असत्यम्",
        lastOfBoth(print5 + "यदि शून्य + सुँ शून्य + ङसिँ न्यून + सुँ असँ + लट् + तिप् तर्हि सप्तन् + शस् मुद्र् + णिच् + लोट् + सिप् ।"))

    @Test fun `a false negated equality leaves asatyam, not the affirmative value`() = assertEquals("असत्यम्" to "असत्यम्",
        lastOfBoth(print5 + "यदि शून्य + सुँ शून्य + टा सम + सुँ न असँ + लट् + तिप् तर्हि सप्तन् + शस् मुद्र् + णिच् + लोट् + सिप् ।"))

    @Test fun `a true condition still ends on its branch`() = assertEquals("सप्तन्" to "सप्तन्",
        lastOfBoth(print5 + "यदि एक + सुँ शून्य + ङसिँ न्यून + सुँ न असँ + लट् + तिप् तर्हि सप्तन् + शस् मुद्र् + णिच् + लोट् + सिप् ।"))
}
