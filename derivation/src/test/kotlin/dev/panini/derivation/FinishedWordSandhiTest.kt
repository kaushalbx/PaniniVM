package dev.panini.derivation

import dev.panini.core.Linga
import dev.panini.vyakaranam.lexicon.PratipadikaEntry
import kotlin.test.*

/** What a joining may and may not do to a word that comes to it finished, and which stems a word may be a form of. */
class FinishedWordSandhiTest {
    private val engine = SandhiEngine()
    private fun all(left: String, right: String) = engine.joinAll(left, right).map(engine::render).toSet()

    @Test fun `the inside of a finished word is not derived again (8_4_2, 8_4_40, 8_4_41, 8_3_24)`() {
        assertTrue("आप्रपदं प्राप्नोति".replace(" ", "") in all("आप्रपदम्", "प्राप्नोति"))
        assertTrue(all("आप्रपदम्", "प्राप्नोति").none { "प्णो" in it })
        assertTrue(all("च", "पूर्वनिपाते").none { "णि" in it })
        assertTrue(all("न", "षट्स्वस्रादिभ्यः").none { "ष्व" in it })
        assertTrue(all("कुसीदात्", "ठन्कनौ").none { "ङ्क" in it || "ंक" in it })
    }

    @Test fun `what the joining itself changes is still open to the rules`() {
        assertTrue("तच्छिवः" in all("तत्", "शिवः") || "तच्शिवः" in all("तत्", "शिवः"))
        assertTrue("तट्टीका" in all("तत्", "टीका"))
    }

    @Test fun `an anusvara inside a finished word may stay or take the class nasal (8_4_59)`() {
        assertEquals(setOf("नसंगतिः", "नसङ्गतिः"), all("न", "संगतिः").filter { "छ" !in it }.toSet())
        assertEquals("नसंगतिः", engine.join("न", "संगतिः").let(engine::render))
    }

    @Test fun `after any vowel but a and aa both sources of a visarga meet every sound alike`() {
        fun joined(word: String, next: String, source: VisargaSource) = engine.joinAll(
            SandhiEngine.Pada(DerivationTerm("l", word, TermKind.PRATIPADIKA), visargaSource = source),
            SandhiEngine.Pada(DerivationTerm("r", next, TermKind.PRATIPADIKA))).map(engine::render).toSet()
        for (word in listOf("मुनिः", "गुरुः", "श्रीः", "वधूः", "कवेः", "गुरोः", "गौः", "तैः"))
            for (next in listOf("अत्र", "इह", "एति", "गच्छति", "चरति", "टीका", "तरति", "नयति", "पचति", "मम", "याति", "रमते", "लभते", "वदति", "शेते", "षट्", "सः", "हसति", "क्षमः"))
                assertEquals(joined(word, next, VisargaSource.S), joined(word, next, VisargaSource.R), "$word + $next")
        assertNotEquals(joined("पुनः", "अत्र", VisargaSource.S), joined("पुनः", "अत्र", VisargaSource.R))
    }

    @Test fun `tasi follows any ablative of apadana, tasil the pronouns (5_4_45, 5_3_7)`() {
        fun derived(stem: String) = TaddhitaEngine().derive(TaddhitaDerivationRequest(stem, DerivationalMeaning.APADANA))
        for ((stem, word) in listOf("ग्राम" to "ग्रामतः", "चोर" to "चोरतः", "अध्ययन" to "अध्ययनतः", "भूमि" to "भूमितः"))
            derived(stem).let { result -> assertEquals(word, result.final.surface); assertTrue(result.applications.any { it.sutra == "5.4.45" }) }
        derived("तद्").let { result -> assertEquals("ततः", result.final.surface); assertTrue(result.applications.any { it.sutra == "5.3.7" }) }
    }

    @Test fun `a compound or a negation is found through its known members only`() {
        val both = setOf(Linga.PUMS)
        val stems = CompoundStems(listOf("शरण", "आगत", "भाव", "गर्ग", "आदि", "अग्नि", "युवन्", "उपलब्धि").map { PratipadikaEntry(it, both) })
        fun stemsOf(word: String) = stems.stemsFor(word).map { it.text }
        assertTrue("शरणागत" in stemsOf("शरणागतः"))
        assertTrue("अभाव" in stemsOf("अभावः"))
        assertTrue("अनुपलब्धि" in stemsOf("अनुपलब्धिः"))
        assertTrue("गर्गादि" in stemsOf("गर्गादिभ्यः"))
        assertTrue("अग्न्यादि" in stemsOf("अग्न्यादिभ्यः"))
        assertTrue("युवराज" in stemsOf("युवराजः"))
        assertEquals(emptyList(), stemsOf("पुनः"))
        assertEquals(emptyList(), stemsOf("घटागतः"))
    }

    @Test fun `a word in another licensed spelling is proved by the derived form and keeps its own`() {
        for ((written, derived) in listOf("संदेहः" to "सन्देहः", "कर्त्तव्यः" to "कर्तव्यः", "अर्द्धः" to "अर्धः", "भिक्षाऽऽदिः" to "भिक्षादिः", "संयोगः" to "संयोगः"))
            assertEquals(derived, DerivedVisargaLexicon.plainSpelling(written))
        val lexicon = DerivedVisargaLexicon.build(listOf(PratipadikaEntry("सन्देह", setOf(Linga.PUMS))), onDemand = listOf(PratipadikaEntry("गुण", setOf(Linga.PUMS))), compounds = true)
        val words = SandhiSequenceEvaluator(lexicon = lexicon).evaluate(listOf("संदेहः", "अपि"), alternatives = true, soundsOnly = true).map { it.surface }
        assertTrue("संदेहोऽपि" in words, words.toString())
    }
}
