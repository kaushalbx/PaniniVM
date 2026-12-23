package dev.panini.execution

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class OlderKeptResultsTest {
    private val declare = "सङ्ख्या + सुँ षष् + जस् भू + लोट् + तिप् ।\nक्रम + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n"

    private fun warnings(source: String) = PrakriyaScriptValidator.validate(source).filter { it.code == OlderKeptResults.CODE }

    @Test fun `the older way to keep a result is a warning whose fix is the shorter form`() {
        val older = "ततः फल + अम् क्रम + ङि स्था + णिच्"
        val source = declare + "सङ्ख्या + अम् क्रम + ङि नि + क्षिप् + लोट् + सिप् $older + लोट् + सिप् ।"
        val found = warnings(source).single()
        assertEquals(PrakriyaDiagnosticSeverity.WARNING, found.severity)
        assertEquals(older, source.substring(found.span.start, found.span.endExclusive))
        assertEquals("ततः क्रम + ङि स्था + णिच्", found.replacement)
        val fixed = source.replaceRange(found.span.start, found.span.endExclusive, found.replacement!!)
        assertEquals(emptyList(), warnings(fixed))
        assertEquals(PaniniVM().evalScript(source).last().toString().substringBefore("trace"),
            PaniniVM().evalScript(fixed).last().toString().substringBefore("trace"))
    }

    @Test fun `the older पूर्वस्य परस्य एका is a warning`() {
        val source = "गणित + ङस् रन्ध्र + ल्युट् + ङस् पूर्व + ङस् पर + ङस् एका + सुँ डुकृञ् + लोट् + सिप् ।"
        val found = PrakriyaScriptValidator.validate(source).filter { it.code == OlderPurvaparaOrders.CODE }
        assertEquals(1, found.size, PrakriyaScriptValidator.validate(source).toString())
        assertEquals(PrakriyaDiagnosticSeverity.WARNING, found.single().severity)
    }

    @Test fun `the examples use the preferred form`() {
        val files = File("examples").walkTopDown().filter { it.isFile && it.extension == "pvm" }.toList()
        assertTrue(files.size > 50, files.size.toString())
        val codes = setOf(OlderKeptResults.CODE, OlderPurvaparaOrders.CODE, OlderFrames.LAST_MEMBER, OlderFrames.SLICE, OlderFrames.ARGUMENT_LABEL)
        val older = files.flatMap { file -> PrakriyaScriptValidator.validate(file.readText()).filter { it.code in codes }.map { "${file.name}: ${it.code}" } }
        assertTrue(older.isEmpty(), older.toString())
    }
}
