package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import dev.panini.execution.PvmUktiSadhaka
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

/** कर्मणि and भावे sentences do what their active counterparts do, in both backends. */
class PassiveSentenceTest {
    private fun printed(source: String) = PaniniVM().evalScript(source).also { results ->
        results.firstOrNull { it !is ExecutionResult.Success }?.let { error(it.toString()) }
    }.filterIsInstance<ExecutionResult.Success>().filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }

    private fun compiled(source: String, name: String) =
        BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<*, *>

    @Test fun `coordinated patients are the objects`() {
        for ((index, case) in listOf("एक + सुँ द्वि + औ च युज् + णिच् + यक् + लोट् + आताम् ।" to 3L,
            "द्वि + औ त्रि + जस् च गुण + णिच् + यक् + लोट् + झ ।" to 6L,
            "पञ्चन् + जस् त्रि + जस् च वि + युज् + णिच् + यक् + लोट् + झ ।" to 2L).withIndex()) {
            val (source, value) = case
            val result = assertIs<ExecutionResult.Success>(PaniniVM().evalScript(source).last(), source)
            assertEquals(value, assertIs<SanskritValue.Sankhya>(result.typedValue).value, source)
            assertEquals(value, assertIs<SanskritValue.Sankhya>(compiled(source, "PassivePatients$index")["LastResult"]).value, source)
        }
    }

    private val procedure = "गणन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
        "प्रथम + टाप् + अम् सङ्ख्या + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n"

    @Test fun `a procedure is called in the passive`() {
        for ((index, call) in listOf("द्वि + औ गणन + टा डुकृञ् + यक् + लोट् + आताम् ।", "द्वि + ओस् गणन + सुँ डुकृञ् + यक् + लोट् + त ।").withIndex()) {
            assertEquals(listOf("द्वि"), printed(procedure + call), call)
            assertEquals("द्वि", assertIs<SanskritValue.Shabda>(compiled(procedure + call, "PassiveCall$index")["LastResult"]).text, call)
        }
    }

    @Test fun `viramyatam stops the script`() {
        val source = "एक + अम् मुद्र् + णिच् + लोट् + सिप् ।\nवि + रमुँ + यक् + लोट् + त ।\nद्वि + औट् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals(listOf("एक"), printed(source))
        assertEquals("एक", assertIs<SanskritValue.Shabda>(compiled(source, "PassiveStop")["LastResult"]).text)
    }

    @Test fun `sthiyatam leaves the loop`() {
        val source = "यावत् एक + सुँ द्वि + भ्याम् न्यून + सुँ असँ + लट् + तिप् तावत् स्था + यक् + लोट् + त । एक + सुँ मुद्र् + यक् + लोट् + त ।"
        assertEquals(listOf("एक"), printed(source))
        compiled(source, "PassiveLoopStop")
    }

    @Test fun `passives render by their sutras`() {
        val rendered = PvmUktiSadhaka().sadhayaScript(procedure + "द्वि + औ त्रि + जस् च युज् + णिच् + यक् + लोट् + झ ।\n" +
            "द्वि + औ गणन + टा डुकृञ् + यक् + लोट् + आताम् ।\nवि + रमुँ + यक् + लोट् + त ।\nस्था + यक् + लोट् + त ।")
        assertEquals(listOf("द्वे त्रीणि च योज्यन्ताम् ।", "द्वे गणनेन क्रियेताम् ।", "विरम्यताम् ।", "स्थीयताम् ।"), rendered.trim().lines().takeLast(4))
    }
}
