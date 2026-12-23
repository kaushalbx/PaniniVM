package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** Older case frames that still run (§16.1) are warnings, with the newer ending as the fix where only one ending differs. */
class OlderFramesTest {
    private val list = "त्रि + जस् अष्टन् + जस् एक + सुँ षष् + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n"
    private val procedure = "योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
        "वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
        "दक्षिण + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
        "परिणाम + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
        "वाम + अम् दक्षिण + अम् च युज् + णिच् + लोट् + सिप् ॥\n"

    private fun found(source: String, code: String) = PrakriyaScriptValidator.validate(source).filter { it.code == code }

    private fun fixed(source: String, warning: PrakriyaDiagnostic) =
        source.replaceRange(warning.span.start, warning.span.endExclusive, requireNotNull(warning.replacement))

    private fun lastValue(source: String) = (PaniniVM().evalScript(source).last() as ExecutionResult.Success).value

    @Test fun `the last member from an accusative collection is a warning whose fix is the genitive`() {
        val older = list + "सूची + अम् अन्तिम + अम् उद् + हृ + लोट् + सिप् ।"
        val warning = found(older, OlderFrames.LAST_MEMBER).single()
        assertEquals(PrakriyaDiagnosticSeverity.WARNING, warning.severity)
        val newer = fixed(older, warning)
        assertTrue(newer.endsWith("सूची + ङस् अन्तिम + अम् उद् + हृ + लोट् + सिप् ।"), newer)
        assertEquals(emptyList(), found(newer, OlderFrames.LAST_MEMBER))
        assertEquals(lastValue(older), lastValue(newer))
    }

    @Test fun `a slice with भज् and dative end is a warning`() {
        val warning = found(list + "सूची + अम् एक + टा एक + ङे भज् + लोट् + सिप् ।", OlderFrames.SLICE).single()
        assertEquals(PrakriyaDiagnosticSeverity.WARNING, warning.severity)
        assertEquals(null, warning.replacement)
    }

    @Test fun `a genitive argument label is a warning whose fix is the locative`() {
        val older = procedure + "दक्षिण + ङस् त्रि + शस् वाम + ङस् द्वि + औट् योजन + टा डुकृञ् + उ + लोट् + सिप् ।"
        val warnings = found(older, OlderFrames.ARGUMENT_LABEL)
        assertEquals(2, warnings.size, warnings.toString())
        var newer = older
        warnings.sortedByDescending { it.span.start }.forEach { newer = fixed(newer, it) }
        assertTrue(newer.endsWith("दक्षिण + ङि त्रि + शस् वाम + ङि द्वि + औट् योजन + टा डुकृञ् + उ + लोट् + सिप् ।"), newer)
        assertEquals(emptyList(), found(newer, OlderFrames.ARGUMENT_LABEL))
        assertEquals("पञ्च", lastValue(newer))
    }

    @Test fun `genitive objects of a procedure (2_3_65) are not labels`() {
        assertEquals(emptyList(), found(procedure + "द्वि + ओस् त्रि + आम् च योजन + अम् डुकृञ् + उ + लोट् + सिप् ।", OlderFrames.ARGUMENT_LABEL))
    }
}
