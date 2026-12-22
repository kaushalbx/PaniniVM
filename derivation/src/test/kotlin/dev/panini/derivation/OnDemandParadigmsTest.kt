package dev.panini.derivation

import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.vyakaranam.lexicon.PratipadikaEntry
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class OnDemandParadigmsTest {
    @Test fun `a word brings in only the paradigms it may come from`() {
        val lexicon = OnDemandParadigms(KrdantaBhavaPratipadikas.entries())
        assertEquals(0, lexicon.cached)
        val gatya = lexicon.forms("गत्या").single()
        assertEquals("गति", gatya.entry.text); assertEquals(Vibhakti.TRTIYA, gatya.request.vibhakti); assertEquals(Linga.STRI, gatya.request.linga)
        assertTrue(lexicon.forms("कृतयः").any { it.entry.text == "कृति" && it.request.vacana == Vacana.BAHUVACANA })
        assertTrue(lexicon.forms("हसितेन").any { it.entry.text == "हसित" })
        assertTrue(lexicon.cached < 40, "derived ${lexicon.cached} paradigms")
        assertTrue(lexicon.forms("गत्यै३").isEmpty()); assertTrue(lexicon.forms("कृतिः").none { it.entry.text == "कृत" })
    }

    @Test fun `a kṛt stem with an upasarga is derived when a word may be one`() {
        val prefixed = PrefixedKrdantas()
        val lexicon = DerivedVisargaLexicon.build(listOf(PratipadikaEntry("राम", setOf(Linga.PUMS))), onDemand = prefixed.participles(), prefixed = prefixed)
        for (word in listOf("उपस्थितः", "प्रबुद्धः", "विवादः", "व्याप्तिः", "उक्तः", "प्रेरितः", "उद्धृतः", "अभिषिक्तः"))
            assertTrue(lexicon.nominalCandidates(word).any { it.pada.visargaSource == VisargaSource.ESTABLISHED_RU }, word)
        // Not derivable from a root, an upasarga and one of these affixes.
        for (word in listOf("वानरः", "नृपतिः", "उपाध्यायानीः")) assertTrue(lexicon.nominalCandidates(word).isEmpty(), word)
    }

    @Test fun `ordinary nouns come from a published list and the gerundives and causative participles from their roots`() {
        val nouns = OnDemandParadigms(ShabdaPratipadikas.entries())
        for (word in listOf("नृपः", "विष्णोः", "वह्निना", "वारिणी", "मधुनः", "नद्यै", "मालायाः", "कर्मणा", "राज्ञे")) assertTrue(nouns.forms(word).isNotEmpty(), word)
        assertTrue(nouns.forms("नृपैष").isEmpty())
        val roots = OnDemandParadigms(PrefixedKrdantas().participles())
        for (word in listOf("कार्यम्", "लभ्यः", "देयम्", "दर्शितः")) assertTrue(roots.forms(word).isNotEmpty(), word)
        assertTrue(roots.forms("हन्यः").isEmpty())
    }

    @Test fun `the cache stays within its bound`() {
        val lexicon = OnDemandParadigms(listOf("राम", "देव", "नर").map { PratipadikaEntry(it, setOf(Linga.PUMS)) }, maxCached = 2)
        listOf("रामः", "देवेन", "नरात्", "रामस्य").forEach { assertEquals(1, lexicon.forms(it).size, it) }
        assertTrue(lexicon.cached <= 2)
    }

    @Test fun `the derived lexicon reads them beside its own`() {
        val lexicon = DerivedVisargaLexicon.build(listOf(PratipadikaEntry("राम", setOf(Linga.PUMS))), onDemand = listOf(PratipadikaEntry("मति", setOf(Linga.STRI))))
        assertEquals(1, lexicon.nominalCandidates("रामः").size)
        assertEquals(VisargaSource.ESTABLISHED_RU, lexicon.nominalCandidates("मतिः").single().pada.visargaSource)
        assertTrue("मतिः" !in lexicon.nominalSurfaces)
    }
}
