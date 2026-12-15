package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** अङ्कः पञ्च भवतु, अङ्कम् एकेन वर्धय, अङ्कात् एकम् अपनय. */
class NaturalUpdateTest {
    private var next = 0
    private val show = { word: String -> "$word + अम् मुद्र् + णिच् + लोट् + सिप् ।" }
    private val be = "भू + लोट् + तिप् ।\n"
    private val grow = "वृधुँ + णिच् + लोट् + सिप् ।\n"
    private val take = "अप + णीञ् + लोट् + सिप् ।\n"

    private fun assertPrints(expected: List<String>, source: String) {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it !is ExecutionResult.Success }, "$results")
        assertEquals(expected, results.filterIsInstance<ExecutionResult.Success>()
            .filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }, "interpreter")
        assertEquals(expected, PaniniRuntime.captureConsole<Any?> {
            BytecodeCompiler.compileAndLoad(source, "NaturalUpdate${next++}").getMethod("execute").invoke(null) }.second, "compiler")
    }

    @Test fun `a name is let be a value`() {
        assertPrints(listOf("पञ्चन्"), "अङ्क + सुँ पञ्चन् + जस् $be${show("अङ्क")}")
        assertPrints(listOf("पञ्चन्"), "पञ्चन् + जस् अङ्क + सुँ $be${show("अङ्क")}")
        assertPrints(listOf("पञ्चन्"), "अङ्क + सुँ पञ्चन् + जस् असँ + लोट् + तिप् ।\n${show("अङ्क")}")
        assertPrints(listOf("राम"), "मित्र + सुँ राम + सुँ $be${show("मित्र")}")
    }

    @Test fun `a name is let be another's value or a phrase`() {
        val start = "वाम + सुँ त्रि + जस् $be"
        assertPrints(listOf("त्रि"), "${start}दक्षिण + सुँ वाम + सुँ $be${show("दक्षिण")}")
        assertPrints(listOf("पञ्च"), "${start}दक्षिण + सुँ वाम + ङस् द्वि + ओस् च योग + सुँ $be${show("दक्षिण")}")
        assertPrints(listOf("षट्"), "${start}दक्षिण + सुँ वाम + ङस् द्वि-गुण + सुँ $be${show("दक्षिण")}")
    }

    @Test fun `a truth is let be`() = assertPrints(listOf("एक"), "स्थिर + सुँ असत्य + सुँ $be" +
        "यदि स्थिर + सुँ न असँ + लट् + तिप् तर्हि ${show("एक")}")

    @Test fun `a number grows and shrinks`() {
        val start = "अङ्क + सुँ पञ्चन् + जस् $be"
        assertPrints(listOf("षट्"), "${start}अङ्क + अम् एक + टा $grow${show("अङ्क")}")
        assertPrints(listOf("अष्ट"), "${start}त्रि + भिस् अङ्क + अम् $grow${show("अङ्क")}")
        assertPrints(listOf("त्रीणि"), "${start}अङ्क + ङसिँ द्वि + औट् $take${show("अङ्क")}")
        assertPrints(listOf("दश"), "${start}अङ्क + अम् अङ्क + टा $grow${show("अङ्क")}".replace("अङ्क + अम् अङ्क + टा", "परिमाण + सुँ अङ्क + सुँ भू + लोट् + तिप् ।\nअङ्क + अम् परिमाण + टा"))
    }

    @Test fun `it stands in loops branches and after a prior action`() {
        assertPrints(listOf("एकम्", "द्वे", "त्रीणि"), "अङ्क + सुँ शून्य + सुँ ${be}यावत् अङ्क + सुँ त्रि + भ्यस् न्यून + सुँ असँ + लट् + तिप् " +
            "तावत् अथ अङ्क + अम् एक + टा $grow${show("अङ्क")} इति ।")
        assertPrints(listOf("त्रि"), "अङ्क + सुँ पञ्चन् + जस् ${be}यदि अङ्क + सुँ शून्य + ङसिँ अधिक + सुँ असँ + लट् + तिप् तर्हि अङ्क + सुँ त्रि + जस् $be${show("अङ्क")}")
        assertPrints(listOf("सप्त"), "अङ्क + सुँ पञ्चन् + जस् ${be}अङ्क + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् च अङ्क + अम् एक + टा $grow${show("अङ्क")}")
    }
}
