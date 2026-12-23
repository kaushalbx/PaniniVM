package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.PvmUktiSadhaka
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** लिट् and लुङ् take no यक्, so their passive is an ātmanepada ending with the patient in the nominative (3.4.69, 1.3.13). */
class PassiveRecallTest {
    private val added = "द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\nचतुर् + शस् पञ्चन् + शस् च युज् + णिच् + लोट् + सिप् ।\n"

    private fun compiledLast(source: String, name: String): String {
        @Suppress("UNCHECKED_CAST")
        val values = BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>
        return values.getValue("LastResult").toDisplayText()
    }

    @Test fun `a passive perfect or aorist recalls an earlier action in both backends`() {
        for ((verb, name) in listOf("युज् + णिच् + लिट् + झ" to "PassivePerfectRecall", "युज् + णिच् + लुङ् + झ" to "PassiveAoristRecall")) {
            val source = added + "द्वि + औ त्रि + जस् च $verb ।\n"
            val results = PaniniVM().evalScript(source)
            assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
            assertEquals("पञ्च", (results.last() as ExecutionResult.Success).value)
            assertEquals("पञ्च", compiledLast(source, name))
        }
    }

    @Test fun `a plain root not taught in the ātmanepada alone is recalled in the passive too`() {
        val base = "सङ्ख्या + सुँ षष् + जस् भू + लोट् + तिप् ।\nक्रम + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\nसङ्ख्या + अम् क्रम + ङि नि + क्षिप् + लोट् + सिप् ।\n"
        for ((index, recall) in listOf("सङ्ख्या + सुँ क्रम + ङि नि + क्षिप् + लिट् + त", "सङ्ख्या + सुँ क्रम + ङि नि + क्षिप् + लुङ् + त",
                "सङ्ख्या + अम् क्रम + ङि नि + क्षिप् + लिट् + तिप्").withIndex()) {
            val source = base + "$recall ।\n"
            val results = PaniniVM().evalScript(source)
            assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
            assertEquals("[षष्]", (results.last() as ExecutionResult.Success).value)
            assertEquals("[षष्]", compiledLast(source, "PlainRootRecall$index"))
        }
    }

    @Test fun `a future sentence is an error, since it runs nothing`() {
        val failure = PaniniVM().evalScript("एक + सुँ मुद्र् + णिच् + लृट् + त ।").single() as ExecutionResult.Failure
        assertEquals("FUTURE_STATEMENT", failure.diagnostic?.code)
    }

    @Test fun `the passive periphrastic perfect takes ātmanepada in every auxiliary`() {
        val passive = PvmUktiSadhaka().certify("द्वि + औ त्रि + जस् च युज् + णिच् + लिट् + झ ।").last()
        assertEquals("योजयाञ्चक्रिरे", passive.surface)
        assertEquals(listOf("योजयाम्बभूविरे", "योजयामासिरे"), passive.alternatives)
    }
}
