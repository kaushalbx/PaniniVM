package dev.panini.derivation.lexicon

import dev.panini.core.Linga
import dev.panini.derivation.GhanPratipadikas
import dev.panini.derivation.KrdantaEngine
import dev.panini.derivation.KrdantaSourceStem
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

/** Genders sourced from a derivation, a gaṇa, or a named Liṅgānuśāsana sūtra, never from the default. */
class SourcedNounGenderTest {
    private fun derived(root: String, affix: String, vararg upasargas: String): String {
        val stem = KrdantaEngine().deriveSourceStem(root, affix, upasargas = upasargas.toList())
        assertTrue(stem is KrdantaSourceStem.Productive, "$root + $affix: $stem")
        return stem.surface
    }

    @Test fun `stated krt formations derive forward`() {
        assertEquals("घात", derived("हन्", "घञ्"))            // 7.3.32 न् → त्, 7.3.54 ह् → घ्
        assertEquals("वर्ग", derived("वृज्", "घञ्"))
        assertEquals("सङ्ग्रह", derived("ग्रह्", "अप्", "सम्"))   // 3.3.58
        assertEquals("सम्भव", derived("भू", "अप्", "सम्"))      // 3.3.57
        assertEquals("निश्चय", derived("चि", "अप्", "निस्"))     // 3.3.58
        assertEquals("आवृत्ति", derived("वृत्", "क्तिन्", "आङ्"))  // 3.3.94, no इट् by 7.2.9
        assertEquals("कृति", derived("कृ", "क्तिन्"))
        KrdantaLingaAttestations.formations.forEach { assertNotNull(KrdantaLingaAttestations.find(it.stem), it.stem) }
    }

    @Test fun `the ghan inventory derives ghata, not hana`() {
        val stems = GhanPratipadikas.entries().map { it.text }.toSet()
        assertTrue("घात" in stems)
        assertTrue("हान" !in stems)
    }

    @Test fun `derived nouns take their gender from the affix rule`() {
        for ((stem, linga, rule) in listOf(
            Triple("योग", Linga.PUMS, "36"), Triple("घात", Linga.PUMS, "36"), Triple("वर्ग", Linga.PUMS, "36"),
            Triple("विभाग", Linga.PUMS, "36"), Triple("निवेश", Linga.PUMS, "36"),
            Triple("सङ्ग्रह", Linga.PUMS, "36"), Triple("सम्भव", Linga.PUMS, "36"),
            Triple("आवृत्ति", Linga.STRI, "9"),
        )) {
            val entry = assertNotNull(PaninianPratipadikaLexicon.findPratipadika(stem), stem)
            assertEquals(setOf(linga), entry.linga, stem)
            assertEquals(setOf(rule), entry.lingaRuleIds, stem)
        }
    }

    @Test fun `declared formations and named stems resolve through their sutras`() {
        for ((stem, lingas, rule) in listOf(
            Triple("स्वरत्व", setOf(Linga.NAPUMSAKA), "121"), Triple("लम्ब", setOf(Linga.PUMS), "37"),
            Triple("आदि", setOf(Linga.PUMS), "41"), Triple("भुज", setOf(Linga.PUMS), "43"),
        )) {
            val entry = assertNotNull(PaninianPratipadikaLexicon.findPratipadika(stem), stem)
            assertEquals(lingas, entry.linga, stem)
            assertEquals(setOf(rule), entry.lingaRuleIds, stem)
        }
    }

    @Test fun `a gana whose sutra states gender supplies it`() {
        val kosha = assertNotNull(PaninianPratipadikaLexicon.findPratipadika("कोश"))
        assertEquals(setOf(Linga.PUMS, Linga.NAPUMSAKA), kosha.linga)
        assertTrue("2.4.31" in kosha.lingaRuleIds)
    }
}
