package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class EditorAssistanceTest {
    private val procedure = "योग + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
        "वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
        "दक्षिण + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n"

    private fun names(source: String) = LocalNames.at(source, source.length).parameters.map { it.nameStem }

    @Test
    fun `an unfinished procedure offers its inputs while its body is typed`() {
        assertEquals(listOf("वाम", "दक्षिण"), names(procedure + "वा"))
        assertEquals(listOf("वाम", "दक्षिण"), names(procedure + "वाम + अम् मुद्र् + णिच् + लोट् + सिप् ।\nद"))
    }

    @Test
    fun `inputs are not offered outside the procedure`() {
        assertEquals(emptyList(), names(procedure + "वाम + अम् मुद्र् + णिच् + लोट् + सिप् ॥\nवा"))
        assertEquals(emptyList(), names(""))
    }

    @Test
    fun `the fields of a declared record are offered`() {
        val source = "अवस्था + सुँ प्रयत्न-सङ्ख्या + सुँ च अनुमानपरिणाम + ङस् क्षेत्र + जस् असँ + लट् + झि । अ"
        assertEquals(listOf("अवस्था", "प्रयत्न-सङ्ख्या"), LocalNames.at(source, source.length).fields.map { it.name })
    }

    @Test
    fun `a gana vikarana after a sanadi affix is a coded error whose fix drops it`() {
        val source = "एक + अम् युज् + णिच् + श्ना + लोट् + सिप् ।"
        val found = PrakriyaScriptValidator.validate(source).single { it.code == "SANADI_VIKARANA" }
        val fix = found.corrections.single()
        assertEquals("एक + अम् युज् + णिच् + लोट् + सिप् ।", source.replaceRange(fix.span.start, fix.span.endExclusive, fix.replacement))
        assertTrue(PrakriyaScriptValidator.validate("एक + अम् युज् + णिच् + लोट् + सिप् ।").none { it.code == "SANADI_VIKARANA" })
        assertTrue(PrakriyaScriptValidator.validate("एक + सुँ युज् + णिच् + यक् + लोट् + त ।").none { it.code == "SANADI_VIKARANA" })
    }
}
