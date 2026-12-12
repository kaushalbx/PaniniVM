package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** A value phrase among paired objects is worked out before any place changes, the same in both backends. */
class PairedPhraseTest {
    @Test fun `one step of Euclid places the divisor and the remainder together`() {
        val source = "अष्टन् + चत्वारिंशत् + अम् अष्टन् + दशन् + शस् च भाज्य + ङि भाजक + ङि च यथासङ्ख्यम् स्था + णिच् + लोट् + सिप् ।\n" +
            "भाजक + अम् भाज्य + ङस् भाजक + ङस् च शेष + अम् च भाज्य + ङि भाजक + ङि च यथासङ्ख्यम् स्था + णिच् + लोट् + सिप् ।\n" +
            "भाज्य + अम् मुद्र् + णिच् + लोट् + सिप् ।\nभाजक + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it !is ExecutionResult.Success }, "$results")
        val printed = results.filterIsInstance<ExecutionResult.Success>().filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }
        assertEquals(listOf("अष्टादशन्", "द्वादश"), printed, "interpreter")
        assertEquals(printed, PaniniRuntime.captureConsole<Any?> {
            BytecodeCompiler.compileAndLoad(source, "PairedPhrase").getMethod("execute").invoke(null) }.second, "compiler")
    }
}
