package dev.panini.derivation

import dev.panini.core.Linga
import dev.panini.vyakaranam.lexicon.PratipadikaEntry
import kotlin.test.*

/** Words a lexicon has no list for and derives when asked: taddhitas, compounds with them, adverbs in शस्, participles in शतृ and शानच्. */
class WordsMadeForAskingTest {
    companion object {
        private val prefixed by lazy { PrefixedKrdantas() }
        private val lexicon by lazy { DerivedVisargaLexicon.build(listOf(PratipadikaEntry("बाल", emptySet()), PratipadikaEntry("राम", setOf(Linga.PUMS)), PratipadikaEntry("रघु", setOf(Linga.PUMS))),
            onDemand = prefixed.participles() + ShabdaPratipadikas.entries() + KrdantaBhavaPratipadikas.entries() + GhanPratipadikas.entries() + PratyaharaNamePratipadikas.entries() + TaughtAdjectives.entries() + NipatanaPratipadikas.entries() + DhatuPratyayaNamePratipadikas.wordNames() + DhatuPratyayaNamePratipadikas.entries(), prefixed = prefixed, compounds = true, avyayaRequests = DeclaredAvyayaDerivations.requests) }
    }

    private fun proved(vararg words: String) = assertEquals(emptyList(), words.filter { w -> lexicon.padaCandidates(w).none { it.pada.visargaSource == VisargaSource.ESTABLISHED_RU } })

    @Test fun `a stem listed without its gender takes the list that gives it`() = proved("बालः")

    @Test fun `taddhita stems, each in the sense of its sutra`() {
        proved("शाब्दः", "राघवः", "धनिकः", "क्षणिकः", "वन्यः", "प्रामाणिकः")
        proved("शाब्दबोधः", "तत्पुरुषः")
    }

    @Test fun `adverbs in sas`() {
        proved("बहुशः", "अल्पशः", "पादशः")
        assertTrue(lexicon.padaCandidates("रामशः").isEmpty())
    }

    @Test fun `participles and their negations`() = proved("भुञ्जानः", "कुर्वन्तः", "गच्छतः", "क्रियमाणः", "अनिच्छतः", "प्रवर्तमानः", "मुग्धः", "मूढः", "त्याज्यः")

    @Test fun `no num after a doubled root (7_1_78)`() {
        proved("ददतः", "जाग्रतः", "जुह्वतः")
        for (word in listOf("ददन्तः", "जाग्रन्तः")) assertTrue(lexicon.nominalCandidates(word).isEmpty(), word)
        assertTrue(lexicon.nominalCandidates("कुर्वन्तः").isNotEmpty())
    }

    @Test fun `feminine and neuter participles`() {
        proved("गच्छन्त्यः", "प्रभवन्तः", "प्रभवन्त्यः", "क्रियमाणाः", "प्रवर्तमानाः")
        for (word in listOf("तुदतीम्", "तुदन्तीम्", "कुर्वत्या", "क्रियमाणायै", "भवन्ति")) assertTrue(lexicon.nominalCandidates(word).isNotEmpty(), word)
        assertTrue(lexicon.nominalCandidates("गच्छतीम्").isEmpty())
    }

    @Test fun `neuters in as, feminines in a stop and sat`() = proved("यशः", "शिरः", "स्रोतः", "समिधः", "सरितः", "सन्तः")

    @Test fun `words with sut, with cvi and with a gati`() {
        // 6.1.137; उपकार in any other sense.
        proved("संस्कारः", "संस्कृतः", "परिष्कारः", "उपस्कारः", "उपकारः")
        proved("स्वीकारः", "पुरस्कारः", "नमस्कारः", "संन्यासः")
    }

    @Test fun `compounds of a name in a stop, and with a negation`() = proved("एकाचः", "बह्वचः", "अनेकाचः", "प्रागभावः")

    @Test fun `habit words and future participles`() {
        proved("विदुरः", "लुब्धः", "कठोरः", "करिष्यन्तः", "करिष्यमाणः", "गमिष्यन्तः", "चोरयिष्यन्तः")
        for (word in listOf("करिष्यतीम्", "करिष्यन्तीम्")) assertTrue(lexicon.nominalCandidates(word).isNotEmpty(), word)
        // ओरन् (Uṇādi 1.64) has न्, not ण्, so 7.2.116 does not lengthen the vowel.
        val taught = TaughtAdjectives.entries().map { it.text }
        assertTrue("कठोर" in taught && "काठोर" !in taught)
    }

    @Test fun `words that are spoken of`() {
        proved("इदमः", "अदसः", "किमः", "तदः", "एतदः", "अस्मदः", "नञः", "ब्रुवः", "भियः", "श्यः", "व्यः")
        // The pronoun itself keeps its own forms.
        assertEquals("अस्य", SubantaEngine().derive(SubantaDerivationRequest("इदम्", dev.panini.core.Vibhakti.SASTHI, dev.panini.core.Vacana.EKAVACANA)).final.surface)
    }

    @Test fun `two adverbs in tasil said together`() {
        proved("इतस्ततः")
        assertEquals(setOf("इतस्ततो गच्छति"), SandhiSequenceEvaluator(lexicon = lexicon).evaluate(listOf("इतस्ततः", "गच्छति")).map { it.surface.replace("तोग", "तो ग") }.toSet())
    }

    @Test fun `words given ready made`() = proved("कारस्करः", "हरिश्चन्द्रः", "कपिष्ठलः", "क्षुब्धः", "दरिद्रः", "शोभनः", "वशंवदः", "परन्तपः", "जनमेजयः", "उद्घनः")

    @Test fun `compounds with a prefix, and of another thing's gender`() {
        proved("विमलः", "विवशः", "निर्धनः", "स्वल्पः")
        proved("प्रियदर्शनः", "महातेजाः", "दशग्रीवः", "हयग्रीवः", "जितेन्द्रियः", "उग्रसेनः")
    }

    @Test fun `asthi, dadhi, sakthi and akshi (7_1_75)`() {
        fun form(stem: String, affix: dev.panini.core.SupAffix) = SubantaEngine().deriveAll(SubantaDerivationRequest(stem, affix.vibhakti, affix.vacana, Linga.NAPUMSAKA)).map { it.final.surface }.filter { 'ँ' !in it && "ब्भ" !in it } // without the options of 8.4.57 and 8.4.47
        for ((stem, forms) in mapOf("दधि" to "दध्ना दध्ने दध्नः दध्नाम्", "अस्थि" to "अस्थ्ना अस्थ्ने अस्थ्नः अस्थ्नाम्", "सक्थि" to "सक्थ्ना सक्थ्ने सक्थ्नः सक्थ्नाम्", "अक्षि" to "अक्ष्णा अक्ष्णे अक्ष्णः अक्ष्णाम्"))
            assertEquals(forms.split(' '), listOf(dev.panini.core.SupAffix.TA, dev.panini.core.SupAffix.NGE, dev.panini.core.SupAffix.NGAS, dev.panini.core.SupAffix.AM_6).map { form(stem, it).first() })
        assertEquals(setOf("दध्नि", "दधनि"), form("दधि", dev.panini.core.SupAffix.NGI).toSet())
        assertEquals(listOf("दधिनी"), form("दधि", dev.panini.core.SupAffix.AU))
        assertEquals(listOf("दधिभ्याम्"), form("दधि", dev.panini.core.SupAffix.BHYAM_3))
        proved("दध्नः", "अक्ष्णः")
    }

    @Test fun `what no member accounts for stays unproved`() = assertEquals(emptyList(), listOf("घझपः", "ठणफः", "छजढः", "खघथः").filter { lexicon.padaCandidates(it).isNotEmpty() })

    @Test fun `a visarga from r is never read as one from s`() {
        // अन्तः and प्रातः may also be अन्त, the end, and प्रात, filled; पुनः has no other reading.
        assertTrue(lexicon.padaCandidates("पुनः").none { it.pada.visargaSource == VisargaSource.ESTABLISHED_RU })
    }

    @Test fun `lists of prefixes and names by a mute letter`() {
        proved("टितः", "ट्वितः", "षितः", "समग्रः")
        assertTrue(lexicon.padaCandidates("निव्यभिभ्यः").isNotEmpty())
    }

    @Test fun `neuters in is and us`() {
        for (word in listOf("हविषा", "हवींषि", "धनुषः", "चक्षुषी")) assertTrue(lexicon.padaCandidates(word).isNotEmpty(), word)
        assertTrue(lexicon.padaCandidates("हविसा").isEmpty())
    }

    @Test fun `a particle in o keeps apart (1_1_15)`() {
        val heard = SandhiSequenceEvaluator().evaluate(listOf("आहो", "उताहो")).map { it.surface }
        assertTrue("आहो उताहो" in heard, heard.toString())
    }

    @Test fun `a nasal before la keeps the chandrabindu (8_4_60)`() {
        val heard = SandhiSequenceEvaluator().evaluate(listOf("तान्", "लोकान्"), alternatives = true).map { it.surface }
        assertTrue("ताँल्लोकान्" in heard, heard.toString())
    }
}
