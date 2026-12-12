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

/** यः यः … तं तम् (8.1.4 नित्यवीप्सयोः): the main clause is done for each member that fits. */
class DistributiveRelativeTest {
    private val list = "एक + सुँ सप्तन् + जस् नवन् + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n"
    private val each = "सूची + ङि यद् + सुँ यद् + सुँ पञ्चन् + भ्यस् अधिक + सुँ असँ + लट् + तिप्"
    private val print = "मुद्र् + णिच् + लोट् + सिप्"
    private var programs = 0

    private fun printed(source: String): List<String> {
        val results = PaniniVM().evalScript(source)
        results.firstOrNull { it !is ExecutionResult.Success }?.let { error(it.toString()) }
        return results.filterIsInstance<ExecutionResult.Success>().filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }
    }

    private fun compiled(source: String): String? = ((BytecodeCompiler.compileAndLoad(source, "DistributiveRelative${programs++}")
        .getMethod("execute").invoke(null) as Map<*, *>)["LastResult"] as SanskritValue?)?.toDisplayText()

    @Test fun `the main clause is done for each member that fits`() {
        val source = "$list$each तद् + अम् तद् + अम् $print ।"
        assertEquals(listOf("सप्तन्", "नवन्"), printed(source))
        assertEquals("नवन्", compiled(source))
    }

    @Test fun `each result adds to the last`() {
        val source = "${list}शून्य + अम् योग + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "$each योग + अम् तद् + अम् तद् + अम् च युज् + णिच् + क्त्वा योग + ङि स्था + णिच् + लोट् + सिप् ।\nयोग + अम् $print ।"
        assertEquals(listOf("षोडश"), printed(source))
        assertEquals("षोडश", compiled(source))
    }

    @Test fun `no member fitting runs nothing`() {
        val source = "${list}एक + अम् $print ।\nसूची + ङि यद् + सुँ यद् + सुँ दशन् + भ्यस् अधिक + सुँ असँ + लट् + तिप् तद् + अम् तद् + अम् $print ।"
        assertEquals(listOf("एक"), printed(source))
        assertEquals("एक", compiled(source))
    }

    @Test fun `tistha after other actions leaves the loop`() {
        val add = "च युज् + णिच् + क्त्वा योग + ङि स्था + णिच् + क्त्वा स्था + लोट् + सिप् ।"
        for ((loop, sum) in listOf("$each योग + अम् तद् + अम् तद् + अम् $add" to "सप्त",
            "सूची + ङस् सदस्य + अम् प्रति योग + अम् सदस्य + अम् $add" to "एकम्")) {
            val source = "${list}शून्य + अम् योग + ङि स्था + णिच् + लोट् + सिप् ।\n$loop\nयोग + अम् $print ।"
            assertEquals(listOf(sum), printed(source), loop)
            assertEquals(sum, compiled(source), loop)
        }
    }

    @Test fun `both pronouns are doubled, in the singular`() {
        fun message(source: String) = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last()).message
        assertTrue("doubled together" in message("$list$each तद् + अम् $print ।"))
        assertTrue("doubled together" in message("${list}सूची + ङि यद् + सुँ पञ्चन् + भ्यस् अधिक + सुँ असँ + लट् + तिप् तद् + अम् तद् + अम् $print ।"))
        assertTrue("in the singular" in message("${list}सूची + ङि यद् + जस् यद् + जस् पञ्चन् + भ्यस् अधिक + जस् असँ + लट् + झि तद् + शस् तद् + शस् $print ।"))
    }

    @Test fun `it renders with both pronouns doubled`() {
        val rendered = PvmUktiSadhaka().sadhayaScript("$each तद् + अम् तद् + अम् $print ।").trim()
        assertEquals("सूच्यां यः यः पञ्चभ्यः अधिकः अस्ति तं तं मुद्रय ।", rendered)
    }
}
