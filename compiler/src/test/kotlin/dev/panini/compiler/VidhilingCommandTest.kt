package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import dev.panini.execution.PvmUktiSadhaka
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

/** 3.3.161 विधि…लिङ्: विधिलिङ् commands an action as लोट् does (3.3.162 लोट् च), active or passive, in both backends. */
class VidhilingCommandTest {
    private fun run(source: String) = PaniniVM().evalScript(source).also { results ->
        results.firstOrNull { it !is ExecutionResult.Success }?.let { error(it.toString()) }
    }.filterIsInstance<ExecutionResult.Success>()

    private fun compiled(source: String, name: String) =
        BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<*, *>

    @Test fun `vidhiling calculates`() {
        for ((index, case) in listOf(
            "एक + अम् द्वि + औट् च युज् + णिच् + लिङ् + तिप् ।" to 3L,
            "एक + अम् द्वि + औट् च युज् + णिच् + लिङ् + सिप् ।" to 3L,
            "एक + सुँ द्वि + औ च युज् + णिच् + यक् + लिङ् + आताम् ।" to 3L,
            "द्वि + औ त्रि + जस् च गुण + णिच् + यक् + लिङ् + झ ।" to 6L).withIndex()) {
            val (source, value) = case
            assertEquals(value, assertIs<SanskritValue.Sankhya>(run(source).last().typedValue, source).value, source)
            assertEquals(value, assertIs<SanskritValue.Sankhya>(compiled(source, "Vidhiling$index")["LastResult"], source).value, source)
        }
    }

    @Test fun `vidhiling prints and stores`() {
        val source = "पञ्चन् + शस् राशि + ङि स्था + णिच् + लिङ् + तिप् ।\nराशि + सुँ मुद्र् + णिच् + यक् + लिङ् + त ।"
        assertEquals(listOf("पञ्चन्"), run(source).filter { it.outputKind == OutputKind.CONSOLE }.map { it.value })
        compiled(source, "VidhilingStore")
    }

    @Test fun `a procedure is called in vidhiling`() {
        val source = "गणन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\nप्रथम + टाप् + अम् सङ्ख्या + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n"
        for ((index, call) in listOf("द्वि + औट् गणन + टा डुकृञ् + लिङ् + सिप् ।", "द्वि + औ गणन + टा डुकृञ् + यक् + लिङ् + आताम् ।").withIndex()) {
            assertEquals(listOf("द्वि"), run(source + call).filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }, call)
            compiled(source + call, "VidhilingCall$index")
        }
    }

    @Test fun `a negated vidhiling does not act`() {
        val results = PaniniVM().evalScript("एक + सुँ न मुद्र् + णिच् + यक् + लिङ् + त ।")
        assertTrue(results.filterIsInstance<ExecutionResult.Success>().none { it.outputKind == OutputKind.CONSOLE }, results.toString())
    }

    @Test fun `vidhiling passives render`() {
        assertEquals("एकं द्वे च योज्येयाताम् ।", PvmUktiSadhaka().sadhayaScript("एक + सुँ द्वि + औ च युज् + णिच् + यक् + लिङ् + आताम् ।").trim())
    }
}
