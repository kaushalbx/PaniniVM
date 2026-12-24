package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals

/** मा … भूत् (3.3.175, §19.14) is checked after each stage of a ततः chain, in both backends. */
class ProhibitionStagesTest {
    private val rule = "अङ्क + सुँ सप्तन् + जस् भू + लोट् + तिप् ।\nमा अङ्क + सुँ शून्य + ङसिँ न्यून + सुँ भू + लुङ् + तिप् ।\n"
    private fun less(number: String) = "अङ्क + ङसिँ $number अप + णीञ् + लोट् + सिप्"
    private fun more(number: String) = "अङ्क + ङि $number युज् + णिच् + लोट् + सिप्"

    private fun interpreted(source: String) = PaniniVM().evalScript(source).last()
    private fun compiled(source: String, name: String): Result<SanskritValue> = runCatching {
        @Suppress("UNCHECKED_CAST")
        (BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>).getValue("LastResult")
    }

    private fun breaks(source: String, name: String) {
        assertEquals("PROHIBITED", (interpreted(source) as? ExecutionResult.Failure)?.diagnostic?.code, interpreted(source).toString())
        val failure = compiled(source, name)
        assertEquals("PROHIBITED", (failure.exceptionOrNull()?.cause as? CompiledPaniniExecutionException)?.diagnostic?.code, failure.toString())
    }

    private fun holds(source: String, name: String, expected: String) {
        assertEquals(expected, (interpreted(source) as? ExecutionResult.Success)?.value, interpreted(source).toString())
        assertEquals(expected, compiled(source, name).getOrThrow().toDisplayText())
    }

    @Test fun `a value broken and mended within one chain is seen`() =
        breaks(rule + "${less("दशन् + शस्")} ततः ${more("दशन् + शस्")} ।\n", "BrokenAndMended")

    @Test fun `a chain that keeps the prohibition goes on and passes its results`() {
        holds(rule + "${less("द्वि + औट्")} ततः ${more("त्रि + शस्")} ।\n", "Kept", "अष्ट")
        holds(rule + "${less("द्वि + औट्")} ततः फल + अम् मुद्र् + णिच् + लोट् + सिप् ।\n", "KeptPiped", "पञ्च")
    }
}
