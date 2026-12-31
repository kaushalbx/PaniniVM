package dev.panini.execution

import dev.panini.vyakaranam.parser.PaniniParser
import dev.panini.vyakaranam.parser.PaniniSemanticDiagnosticCode
import dev.panini.vyakaranam.parser.PaniniSemanticException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

/** Numeral errors are typed, source-located diagnostics with a fix, never a crash. */
class NumeralDiagnosticsTest {
    @Test fun `a number is written by its upadesha`() {
        val vm = PaniniVM()
        for ((sounded, taught) in listOf("पञ्च" to "पञ्चन्", "षट्" to "षष्", "सप्त" to "सप्तन्", "अष्ट" to "अष्टन्", "दश" to "दशन्")) {
            val source = "$sounded + शस् मुद्र् + णिच् + लोट् + सिप् ।"
            val found = PrakriyaScriptValidator.validate(source).single { it.severity == PrakriyaDiagnosticSeverity.ERROR }
            assertEquals(listOf("SEGMENTED_NUMERAL", sounded, taught), listOf(found.code, found.offendingText, found.replacement))
            assertEquals(PaniniSemanticDiagnosticCode.SEGMENTED_NUMERAL, kotlin.test.assertFailsWith<PaniniSemanticException> { vm.eval(source) }.diagnostic.code)
            kotlin.test.assertIs<ExecutionResult.Success>(vm.eval(source.replaceFirst(sounded, taught)))
        }
        // The same before an affix that counts turns.
        assertEquals("पञ्चन्", PrakriyaScriptValidator.validate("पञ्च + कृत्वसुच् एक + अम् मुद्र् + णिच् + लोट् + सिप् ।").first().replacement)
    }

    @Test fun `nine is navan and nava is new`() {
        fun said(source: String) = PvmUktiSadhaka().certify(source).joinToString(" ") { it.surface }
        assertEquals("नव वस्त्राणि", said("नवन् + शस् वस्त्र + शस् ।"))
        assertEquals("नवानि वस्त्राणि", said("नव + शस् वस्त्र + शस् ।"))
        assertEquals("नवम् वस्त्रम्", said("नव + अम् वस्त्र + अम् ।"))
    }

    private fun failure(source: String): ExecutionResult.Failure =
        assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last())

    @Test fun `a primitive numeral in the wrong number is a parser diagnostic with its position`() {
        val source = "द्वि + सुँ मुद्र् + णिच् + लोट् + सिप् ।"
        val error = assertFailsWith<PaniniSemanticException> { PaniniParser().parse(source) }
        assertEquals(PaniniSemanticDiagnosticCode.NUMERAL_NUMBER_AGREEMENT, error.diagnostic.code)
        assertEquals("द्वि+सुँ", error.diagnostic.offendingText)
        assertEquals(0, error.diagnostic.span.start)
        assertTrue("dual" in error.diagnostic.message && "द्वि + औ" in error.diagnostic.message, error.diagnostic.message)

        val result = failure(source)
        assertEquals("NUMERAL_NUMBER_AGREEMENT", result.diagnostic?.code)
    }

    @Test fun `a segmented numeral in the wrong number is reported with a correction`() {
        val source = "एक + दशन् + अम् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।"
        val diagnostic = assertNotNull(failure(source).diagnostic)
        assertEquals("NUMERAL_NUMBER_AGREEMENT", diagnostic.code)
        assertTrue("plural" in diagnostic.message, diagnostic.message)
        val span = assertNotNull(diagnostic.span)
        assertEquals("एक + दशन् + अम्", source.substring(span.start, span.endExclusive))
        assertEquals("एक + दशन् + शस्", diagnostic.corrections.single().replacement)
    }

    @Test fun `the editor reports a segmented numeral in the wrong number before the script runs`() {
        val source = "एक + दशन् + अम् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।"
        val diagnostic = PrakriyaScriptValidator.validate(source).single { it.code == "NUMERAL_NUMBER_AGREEMENT" }
        assertEquals("एक + दशन् + अम्", source.substring(diagnostic.offset, diagnostic.offset + diagnostic.length))
        assertEquals("एक + दशन् + शस्", diagnostic.replacement)
        assertTrue(PrakriyaScriptValidator.validate("एक + दशन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।")
            .none { it.code == "NUMERAL_NUMBER_AGREEMENT" })
    }

    @Test fun `a one-word compound number names its segmented spelling`() {
        val diagnostic = assertNotNull(failure("त्रयोदशन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।").diagnostic)
        assertEquals(NumeralDiagnostics.SEGMENTED_NUMERAL, diagnostic.code)
        assertEquals("त्रयोदशन्", diagnostic.offendingText)
        assertTrue("त्रि + दशन्" in diagnostic.message, diagnostic.message)
    }
}
