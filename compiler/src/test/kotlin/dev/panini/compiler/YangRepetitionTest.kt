package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** यङ् (3.1.22 क्रियासमभिहारे) repeats an action of a one-syllable, consonant-initial root on its own result until it settles. */
class YangRepetitionTest {
    private val list = "क्रम + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n" +
        listOf("द्वि + औट्", "त्रि + शस्", "चतुर् + शस्").joinToString("") { "$it क्रम + ङि नि + क्षिप् + लोट् + सिप् ततः क्रम + ङि स्था + णिच् + लोट् + सिप् ।\n" }

    @Test fun `a filter in यङ् runs until the list stops changing, in both backends`() {
        val source = list + "क्रम + अम् यु + टा वि + वृजीँ + यङ् + लोट् + थास् ।\n"
        val last = PaniniVM().evalScript(source).last()
        assertTrue(last is ExecutionResult.Success, last.toString())
        assertEquals("[द्वि, चतुर्]", last.value)
        @Suppress("UNCHECKED_CAST")
        val compiled = BytecodeCompiler.compileAndLoad(source, "YangFilter").getMethod("execute").invoke(null) as Map<String, SanskritValue>
        assertEquals("[द्वि, चतुर्]", compiled.getValue("LastResult").toDisplayText())
    }
}
