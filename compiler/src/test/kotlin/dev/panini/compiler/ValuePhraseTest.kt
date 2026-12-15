package dev.panini.compiler

import dev.panini.execution.CollectionDiagnostics
import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

/** Noun phrases that name a value, in any case of a sentence. */
class ValuePhraseTest {
    private val list = "त्रि + जस् पञ्चन् + जस् एक + सुँ इति दत्तसूची + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n"
    private val show = "मुद्र् + णिच् + लोट् + सिप्"
    private val place = "स्था + णिच् + लोट् + सिप् ।\n"
    private var next = 0

    private fun compiled(source: String) = PaniniRuntime.captureConsole<Any?> {
        BytecodeCompiler.compileAndLoad(source, "ValuePhrase${next++}").getMethod("execute").invoke(null)
    }.second

    private fun assertPrints(expected: List<String>, source: String) {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it !is ExecutionResult.Success }, "$results")
        assertEquals(expected, results.filterIsInstance<ExecutionResult.Success>()
            .filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }, "interpreter")
        assertEquals(expected, compiled(source), "compiler")
    }

    @Test fun `a member is named by its place`() {
        assertPrints(listOf("त्रि"), list + "दत्तसूची + ङस् प्रथम + अम् सदस्य + अम् $show ।")
        assertPrints(listOf("एक"), list + "दत्तसूची + ङस् अन्तिम + अम् सदस्य + अम् $show ।")
        assertPrints(listOf("पञ्चन्"), list + "द्वि + औट् क्रम + ङि $place" + "दत्तसूची + ङस् क्रम + ङि सदस्य + अम् $show ।")
    }

    @Test fun `members are compared within a condition`() {
        val test = { first: String, second: String -> list + "यदि दत्तसूची + ङस् $first + सुँ सदस्य + सुँ दत्तसूची + ङस् " +
            "$second + ङसिँ सदस्य + ङसिँ अधिक + सुँ असँ + लट् + तिप् तर्हि एक + अम् $show अन्यथा शून्य + अम् $show ।" }
        assertPrints(listOf("एक"), test("प्रथम", "अन्तिम"))
        assertPrints(listOf("शून्य"), test("अन्तिम", "प्रथम"))
    }

    @Test fun `a loop condition works its phrase out each time`() = assertPrints(listOf("त्रीणि"),
        list + "एक + अम् क्रम + ङि $place" +
            "यावत् दत्तसूची + ङस् क्रम + ङि सदस्य + सुँ एक + ङसिँ अधिक + सुँ असँ + लट् + तिप् " +
            "तावत् क्रम + अम् एक + अम् च युज् + णिच् + क्त्वा क्रम + ङि ${place}क्रम + अम् $show ।")

    @Test fun `sums products and multiples stand in a sentence`() {
        assertPrints(listOf("पञ्च"), "द्वि + ओस् त्रि + आम् च योग + अम् $show ।")
        assertPrints(listOf("षट्"), "द्वि + ओस् त्रि + आम् च घात + अम् $show ।")
        assertPrints(listOf("दश"), "पञ्चन् + शस् अङ्क + ङि ${place}अङ्क + ङस् द्वि-गुण + अम् $show ।")
        assertPrints(listOf("एक"), "द्वि + औट् अङ्क + ङि ${place}यदि अङ्क + ङस् त्रि + आम् च योग + सुँ पञ्चन् + भिस् सम + सुँ असँ + लट् + तिप् तर्हि एक + अम् $show ।")
    }

    @Test fun `the test of a member may hold a phrase`() {
        val more = { quantifier: String -> list + "यदि दत्तसूची + ङस् $quantifier अङ्क + सुँ एक + ङस् एक + ङस् च योग + ङसिँ अधिक + सुँ असँ + लट् + तिप् " +
            "तर्हि एक + अम् $show अन्यथा शून्य + अम् $show ।" }
        assertPrints(listOf("एक"), more("कश्चित्"))
        assertPrints(listOf("शून्य"), more("एकैकः"))
        assertPrints(listOf("[पञ्चन्]"), list + "दत्तसूची + ङि यद् + जस् दत्तसूची + ङस् प्रथम + ङसिँ सदस्य + ङसिँ अधिक + जस् असँ + लट् + झि तद् + शस् $show ।")
    }

    @Test fun `a phrase may be joined to another object`() {
        assertPrints(listOf("चत्वारि"), "त्रि + शस् अङ्क + ङि ${place}अङ्क + ङस् पञ्चन् + आम् च योग + अम् द्वि + औट् च वि + भज् + णिच् + लोट् + सिप् ततः $show ।")
        assertPrints(listOf("षोडश"), "त्रि + शस् अङ्क + ङि ${place}अङ्क + ङस् पञ्चन् + आम् च घात + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ततः $show ।")
    }

    @Test fun `word order does not matter where one reading is possible`() {
        assertPrints(listOf("दश"), "पञ्चन् + शस् अङ्क + ङि ${place}द्वि-गुण + अम् अङ्क + ङस् $show ।")
        assertPrints(listOf("त्रि"), list + "सदस्य + अम् प्रथम + अम् दत्तसूची + ङस् $show ।")
    }

    @Test fun `a phrase is worked out after the action before it`() = assertPrints(listOf("अष्ट"),
        "द्वि + औट् अङ्क + ङि $place" + "त्रि + शस् अङ्क + ङि स्था + णिच् + क्त्वा अङ्क + ङस् पञ्चन् + आम् च योग + अम् $show ।")

    @Test fun `a place that is not there fails alike`() {
        val source = list + "दत्तसूची + ङस् नवन् + म + अम् सदस्य + अम् $show ।"
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last())
        assertEquals(CollectionDiagnostics.POSITION_OUT_OF_RANGE, failure.diagnostic?.code, failure.message)
        var error: Throwable? = runCatching { compiled(source) }.exceptionOrNull()
        while (error != null && error !is CompiledPaniniExecutionException) error = error.cause
        assertEquals(CollectionDiagnostics.POSITION_OUT_OF_RANGE, assertIs<CompiledPaniniExecutionException>(error).diagnostic?.code)
    }
}
