package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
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

    private fun fixed(source: String, code: String): String {
        val found = PrakriyaScriptValidator.validate(source).single { it.code == code }
        return found.corrections.sortedByDescending { it.span.start }
            .fold(source) { text, fix -> text.replaceRange(fix.span.start, fix.span.endExclusive, fix.replacement) }
    }

    @Test
    fun `a stray तदा is a warning whose fix drops it`() {
        val source = "तदा एक + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("एक + अम् मुद्र् + णिच् + लोट् + सिप् ।", fixed(source, "TADA_WITHOUT_YADI"))
    }

    @Test
    fun `the retired loop exit वि + स्था is an error whose fix removes वि`() {
        val loop = "एक + सुँ द्वि + औ इति सूची + सुँ असँ + लट् + तिप् ।\nसूची + ङस् सदस्य + अम् प्रति "
        assertEquals("${loop}स्था + लोट् + सिप् ।", fixed("${loop}वि + स्था + लोट् + सिप् ।", NaturalLoopStop.RETIRED_CODE))
        val result = PaniniVM().evalScript("${loop}वि + स्था + लोट् + सिप् ।").last()
        assertEquals(NaturalLoopStop.RETIRED_CODE, assertIs<ExecutionResult.Failure>(result).diagnostic?.code)
    }

    @Test
    fun `a case the construction fixes is corrected to that ending`() {
        val tail = " तद् + ङस् + लुक् - उत्तर + टाप् + भिस् सङ्ख्या + भिस् युज् + णिच् + लोट् + सिप् ।"
        val right = "सूची + ङस् एकैक + टाप् + अम् सङ्ख्या + अम्$tail"
        assertEquals(right, fixed("सूची + ङि एकैक + टाप् + अम् सङ्ख्या + अम्$tail", "COLLECTION_SOURCE_CASE"))
        assertEquals(right, fixed("सूची + ङस् एकैक + टाप् + अम् सङ्ख्या + सुँ$tail", "CURRENT_MEMBER_CASE"))
    }

    @Test
    fun `a doubled पुनः is an error whose fix keeps one`() {
        val source = "एक + अम् पुनः पुनः मुद्र् + णिच् + लोट् + सिप् ।"
        val result = fixed(source, "REPEATED_PUNAH_MARKER")
        assertEquals(1, Regex("पुनः").findAll(result).count(), result)
        assertTrue(PrakriyaScriptValidator.validate(result).none { it.code == "REPEATED_PUNAH_MARKER" })
    }

    @Test
    fun `a loop whose body never names what its condition reads is a warning`() {
        val start = "शून्य + अम् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\n"
        val stuck = start + "यावत् अङ्क + सुँ पञ्चन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तावत् एक + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertTrue(PrakriyaScriptValidator.validate(stuck).any { it.code == UnchangingLoops.CODE })
        val moving = start + "यावत् अङ्क + सुँ पञ्चन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तावत् अङ्क + अम् एक + अम् च युज् + णिच् + क्त्वा अङ्क + ङि स्था + णिच् + लोट् + सिप् ।"
        assertTrue(PrakriyaScriptValidator.validate(moving).none { it.code == UnchangingLoops.CODE })
    }
}
