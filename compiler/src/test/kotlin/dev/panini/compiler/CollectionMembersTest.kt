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

/** A list, a group and a kośa are read alike by every form that visits members. */
class CollectionMembersTest {
    private val kosha = "कोश + ङस् राम + ङि दशन् + शस् स्था + णिच् + लोट् + सिप् " +
        "ततः फल + ङस् लता + ङि पञ्चन् + शस् स्था + णिच् + क्त्वा मूल्य-कोश + ङि स्था + णिच् + लोट् + सिप् ।\n"

    private fun interpreted(source: String) = PaniniVM().evalScript(source).also { results ->
        assertTrue(results.none { it is ExecutionResult.Failure }, "$results")
    }.filterIsInstance<ExecutionResult.Success>()

    @Suppress("UNCHECKED_CAST")
    private fun compiled(source: String, name: String) = PaniniRuntime.captureConsole<Map<String, SanskritValue>> {
        BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>
    }

    private fun assertPrints(expected: List<String>, source: String, name: String) {
        assertEquals(expected, interpreted(source).filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }, "interpreter")
        assertEquals(expected, compiled(source, name).second, "compiler")
    }

    private fun assertTruth(expected: Boolean, source: String, name: String) {
        assertEquals(expected, interpreted(source).last().conditionValue, "interpreter")
        assertEquals(SanskritValue.Satya(expected), compiled(source, name).first["LastResult"], "compiler")
    }

    @Test fun `प्रत्येकम् visits the keys of a kośa`() = assertPrints(listOf("राम", "लता"),
        kosha + "मूल्यकोश + ङस् पद + अम् प्रति पद + अम् मुद्र् + णिच् + लोट् + सिप् ।".replace("मूल्यकोश", "मूल्य-कोश"), "KoshaEach")

    @Test fun `कश्चित् and एकैकः test the keys of a kośa`() {
        val test = { word: String -> kosha + "मूल्य-कोश + ङस् $word पद + सुँ लता + टा सम + सुँ असँ + लट् + तिप् ।" }
        assertTruth(true, test("कश्चित्"), "KoshaAny")
        assertTruth(false, test("एकैकः"), "KoshaAll")
    }

    @Test fun `a word has no members, in both backends`() {
        val source = "राम + अम् जन + ङि स्था + णिच् + लोट् + सिप् ।\nजन + ङस् पद + अम् प्रति पद + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last())
        assertEquals(CollectionDiagnostics.NOT_A_COLLECTION, failure.diagnostic?.code, failure.message)
        var error: Throwable? = runCatching { compiled(source, "WordEach") }.exceptionOrNull()
        while (error != null && error !is CompiledPaniniExecutionException) error = error.cause
        assertEquals(CollectionDiagnostics.NOT_A_COLLECTION, assertIs<CompiledPaniniExecutionException>(error).diagnostic?.code)
    }
}
