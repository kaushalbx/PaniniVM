package dev.panini.execution

import dev.panini.analysis.FrameKarakaResolution
import dev.panini.core.Karaka
import dev.panini.execution.binding.VyakaranamExecutionAdapter
import dev.panini.vyakaranam.parser.PaniniParser
import kotlin.test.*

/** Purpose with तुमुन् (3.3.10) and the apādānas of 1.4.24–1.4.31; the examples are the Kāśikā's or close to them. */
class PurposeAndSourceClauseTest {
    private fun said(source: String) = PvmUktiSadhaka().certify("$source ।").joinToString(" ") { it.surface }
    private fun frame(source: String) = requireNotNull(VyakaranamExecutionAdapter.analyzeGrammar(PaniniParser().parse("$source ।"))).also {
        assertTrue(it.blockingDiagnostics.isEmpty(), "$source ${it.blockingDiagnostics}") }.frames.single()

    @Test fun `each ablative has its own sutra`() {
        for ((source, sentence, sutra) in listOf(
            Triple("वृक्ष + ङसिँ पत्र + जस् पतॢँ + लट् + झि", "वृक्षात् पत्राणि पतन्ति", "1.4.24"),
            Triple("पर्वत + ङसिँ राम + सुँ अव + रुहँ + लट् + तिप्", "पर्वतात् रामः अवरोहति", "1.4.24"),
            Triple("चोर + ङसिँ राम + सुँ ञिभी + लट् + तिप्", "चोरात् रामः बिभेति", "1.4.25"),
            Triple("चोर + ङसिँ राम + सुँ सीता + अम् रक्षँ + लट् + तिप्", "चोरात् रामः सीताम् रक्षति", "1.4.25"),
            Triple("चोर + ङसिँ राम + सुँ उद् + ओँविजीँ + शः + लट् + त", "चोरात् रामः उद्विजते", "1.4.25"),
            Triple("अध्ययन + ङसिँ राम + सुँ परा + जि + लट् + त", "अध्ययनात् रामः पराजयते", "1.4.26"),
            Triple("यव + ङसिँ राम + सुँ गो + अम् वृञ् + णिच् + लट् + तिप्", "यवात् रामः गाम् वारयति", "1.4.27"),
            Triple("उपाध्याय + ङसिँ राम + सुँ नि + ली + श्यन् + लट् + त", "उपाध्यायात् रामः निलीयते", "1.4.28"),
            Triple("उपाध्याय + ङसिँ राम + सुँ अधि + इङ् + लट् + त", "उपाध्यायात् रामः अधीते", "1.4.29"),
            Triple("गोमय + ङसिँ वृश्चिक + सुँ जनीँ + लट् + त", "गोमयात् वृश्चिकः जायते", "1.4.30"),
            Triple("हिमवत् + ङसिँ गङ्गा + सुँ प्र + भू + लट् + तिप्", "हिमवतः गङ्गा प्रभवति", "1.4.31"),
        )) {
            assertEquals(sentence, said(source))
            val source1 = frame(source).relations.first()
            assertEquals(Karaka.APADANA, (source1.resolution as? FrameKarakaResolution.Resolved)?.karaka, source)
            assertEquals(listOf(sutra, "2.3.28"), source1.evidence.map { it.sutra }, source)
        }
    }

    @Test fun `the one who hides is the agent, and the one hidden from is the source`() {
        val source = "उपाध्याय + ङसिँ राम + सुँ अन्तर् + डुधाञ् + लट् + त"
        assertEquals("उपाध्यायात् रामः अन्तर्धत्ते", said(source))
        assertEquals(listOf(Karaka.APADANA, Karaka.KARTR), frame(source).relations.map { (it.resolution as? FrameKarakaResolution.Resolved)?.karaka })
    }

    @Test fun `an adjective takes the gender of its noun`() {
        for ((source, sentence) in listOf(
            "वृक्ष + ङसिँ शुष्क + जस् पत्र + जस् पतॢँ + लट् + झि" to "वृक्षात् शुष्काणि पत्राणि पतन्ति",
            "शुष्क + सुँ लता + सुँ असँ + लट् + तिप्" to "शुष्का लता अस्ति",
            "सुन्दर + सुँ नदी + सुँ असँ + लट् + तिप्" to "सुन्दरी नदी अस्ति",
            "शुष्क + अम् पत्र + अम् पठ् + लोट् + सिप्" to "शुष्कम् पत्रम् पठ",
        )) assertEquals(sentence, said(source))
    }

    @Test fun `an infinitive takes its own object and all of a coordinated one`() {
        fun printed(source: String) = PaniniVM().evalScript("$source ।").last().let { (it as? ExecutionResult.Success)?.trace?.first { line -> line.startsWith("Printed") } ?: "$it" }
        assertEquals("Printed 'पञ्चन्'.", printed("द्वि + औट् त्रि + शस् च युज् + णिच् + तुमुँन् पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप्"))
        assertEquals("Printed 'पञ्चन्'.", printed("द्वि + औट् च त्रि + शस् च युज् + णिच् + तुमुँन् पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप्"))
        assertEquals("Printed 'पञ्चन्'.", printed("द्वि + औट् युज् + णिच् + तुमुँन् पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप्"))
    }

    @Test fun `one object between two actions stays an error`() {
        for (source in listOf("युज् + णिच् + तुमुँन् द्वि + औट् मुद्र् + णिच् + लोट् + सिप्", "द्वि + औट् त्रि + शस् च युज् + णिच् + तुमुँन् मुद्र् + णिच् + लोट् + सिप्"))
            assertContains((PaniniVM().evalScript("$source ।").last() as ExecutionResult.Failure).message, "AMBIGUOUS_ATTACHMENT")
    }

    @Test fun `purpose sentences are said with the right roots`() {
        assertEquals("रामः जलम् पातुम् नदीम् गच्छति", said("राम + सुँ जल + अम् पा + तुमुँन् नदी + अम् गमॢँ + लट् + तिप्"))
        assertEquals("रामः पठितुम् शक्नोति", said("राम + सुँ पठ् + तुमुँन् शक् + लट् + तिप्"))
        assertEquals("रामः योद्धुम् इच्छति", said("राम + सुँ युध् + तुमुँन् इष् + लट् + तिप्"))
    }

    @Test fun `an upasarga gives the root its pada`() {
        assertEquals("रामः शत्रून् विजयते", said("राम + सुँ शत्रु + शस् वि + जि + लट् + त"))
        assertEquals("रामः विरमति", said("राम + सुँ वि + रम् + लट् + तिप्"))
        assertEquals("रामः सन्तिष्ठते", said("राम + सुँ सम् + स्था + लट् + त"))
    }
}
