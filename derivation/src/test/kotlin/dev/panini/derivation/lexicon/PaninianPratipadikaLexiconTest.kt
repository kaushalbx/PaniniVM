package dev.panini.linganushasanam

import dev.panini.derivation.lexicon.PaninianPratipadikaLexicon
import dev.panini.core.Linga
import dev.panini.core.NominalCategory
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PaninianPratipadikaLexiconTest {
    @Test
    fun `does not invent noncanonical gender provenance`() {
        val entry = requireNotNull(PaninianPratipadikaLexicon.findPratipadika("विद्वस्"))
        assertEquals(emptySet(), entry.linga)
        assertEquals(emptySet(), entry.lingaRuleIds)
        // Liṅgānuśāsana 152 असन्तो द्व्यच्कः: मनः is neuter.
        assertEquals(setOf(dev.panini.core.Linga.NAPUMSAKA), PaninianPratipadikaLexicon.findPratipadika("मनस्")?.linga)
    }

    @Test
    fun `gets gana membership from ganapatha`() {
        val entry = requireNotNull(PaninianPratipadikaLexicon.findPratipadika("तद्"))
        assertTrue("सर्वादिः" in entry.ganaNames)
    }

    @Test
    fun `preserves base lexical semantics while adding grammatical metadata`() {
        val entry = requireNotNull(PaninianPratipadikaLexicon.findPratipadika("गुण"))
        assertTrue(NominalCategory.TECHNICAL_SAMJNA in entry.categories)
        assertTrue(entry.ganaNames.isNotEmpty())
    }

    @Test
    fun `attested corpus stems receive gender only in linganushasanam layer`() {
        for ((text, rule) in mapOf(
            "घट" to "64",
            "पुत्र" to "156",
            "दोष" to "93",
            "गुरु" to "57",
            "हेतु" to "57",
        )) {
            val entry = requireNotNull(PaninianPratipadikaLexicon.findPratipadika(text))
            assertEquals(setOf(Linga.PUMS), entry.linga)
            assertEquals(setOf(rule), entry.lingaRuleIds)
        }
    }

    @Test
    fun `vijaya receives masculine gender from authentic rule 37 provenance`() {
        val entry = requireNotNull(PaninianPratipadikaLexicon.findPratipadika("विजय"))
        assertEquals(setOf(Linga.PUMS), entry.linga)
        assertEquals("अच्", entry.lingaPratyaya)
        assertEquals(setOf("37"), entry.lingaRuleIds)
    }
}
