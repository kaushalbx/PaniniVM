package dev.panini.derivation

import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.dhatupatha.DhatuPatha
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** क्विप् (3.2.76, 3.2.178) and नङ् (3.3.90, 3.3.91): the forms the Kāśikā gives under these sūtras, 6.1.71, 6.3.116, 6.4.15–40 and 8.2.29–72. */
class KvipFormsTest {
    private val krdanta = KrdantaEngine()
    private val subanta = SubantaEngine()

    private fun id(root: String) = DhatuPatha.all.first { it.upadesha == root }.id
    private fun stem(root: String, upasargas: List<String> = emptyList(), upapada: String? = null, meaning: DerivationalMeaning? = null,
        affix: String = "क्विप्") = (krdanta.deriveSourceStem(id(root), affix, upasargas = upasargas, upapada = upapada, meaning = meaning)
            as KrdantaSourceStem.Productive).surface

    private fun nominative(root: String, vacana: Vacana, stem: String = stem(root)) = subanta.deriveAll(SubantaDerivationRequest(stem,
        Vibhakti.PRATHAMA, vacana, Linga.PUMS, sourceDhatuId = id(root), sourceSuffixUpadeshas = setOf("क्विप्"))).map { it.final.surface }.toSet()

    @Test fun `the stem is the root, and its pada-final changes come with सुप्`() {
        val forms = """
            प्रछँ प्राट् प्राशौ|विछँ विट् विशौ|दिवुँ द्यूः द्युवौ|ज्वरँ जूः जूरौ|स्रिवुँ स्रूः स्रुवौ|अवँ ऊः उवौ|मुर्छाँ मूः मुरौ|धुर्वीँ धूः धुरौ|
            स्रन्सुँ स्रत् स्रसौ|ध्वन्सुँ ध्वत् ध्वसौ|भ्रन्शुँ भ्रट् भ्रशौ|टुभ्राजृँ भ्राट् भ्राजौ|भासृँ भाः भासौ|युजिँर् युङ् युञ्जौ|छिदिँर् छित् छिदौ|
            वचँ वाक् वाचौ|श्रिञ् श्रीः श्रियौ|डुकृञ् कृत् कृतौ|षुञ् सुत् सुतौ|गमॢँ गत् गतौ|व्यधँ वित् विधौ|ओँव्रस्चूँ वृट् वृश्चौ|भ्रस्जँ भृट् भृज्जौ|
            दुहँ धुक् दुहौ|बुधँ भुत् बुधौ|गुहूँ घुट् गुहौ|लिहँ लिट् लिहौ|णहँ नत् नहौ|शमुँ शान् शामौ|तमुँ तान् तामौ
        """.split("|").map { it.trim().split(" ") }
        for ((root, singular, dual) in forms) {
            assertTrue(singular in nominative(root, Vacana.EKAVACANA), "$root: ${nominative(root, Vacana.EKAVACANA)}, not $singular")
            assertTrue(dual in nominative(root, Vacana.DVIVACANA), "$root: ${nominative(root, Vacana.DVIVACANA)}, not $dual")
        }
    }

    @Test fun `8_2_33 gives द्रुह् and मुह् two forms`() {
        assertTrue(nominative("द्रुहँ", Vacana.EKAVACANA).containsAll(setOf("ध्रुक्", "ध्रुट्")))
        assertTrue(nominative("मुहँ", Vacana.EKAVACANA).containsAll(setOf("मुक्", "मुट्")))
    }

    @Test fun `a word before the stem joins it, and 6_3_116 lengthens its vowel`() {
        assertEquals("विद्युत्", stem("द्युतँ", listOf("वि")))
        assertEquals("संयत्", stem("यमँ", listOf("सम्")))
        assertEquals("परीतत्", stem("तनुँ", listOf("परि")))
        assertEquals("परीणह्", stem("णहँ", listOf("परि")))
        assertEquals("उपानह्", stem("णहँ", listOf("उप")))
        assertEquals("नीवृत्", stem("वृतुँ", listOf("नि")))
        assertEquals("प्रावृष्", stem("वृषुँ", listOf("प्र")))
        assertEquals("मर्माविध्", stem("व्यधँ", upapada = "मर्म"))
        assertEquals("उखास्रस्", stem("स्रन्सुँ", upapada = "उखा"))
        assertEquals("अग्निचित्", stem("चिञ्", upapada = "अग्नि"))
        assertEquals("उपनिषद्", stem("षदॢँ", listOf("उप", "नि")))
        assertEquals(setOf("कामधुक्", "कामधुग्"), nominative("दुहँ", Vacana.EKAVACANA, "कामदुह्"))
    }

    @Test fun `the vārttikas on 3_2_178 hold where the speaker states the habit or the upapada`() {
        val habit = DerivationalMeaning.TACCHILYA
        assertEquals(listOf("दिद्युत्", "जगत्", "जुहू", "ददृत्", "धी"),
            listOf("द्युतँ", "गमॢँ", "हु", "दॄ", "ध्यै").map { stem(it, meaning = habit) })
        assertEquals("द्युत्", stem("द्युतँ"))
        assertEquals("आयतस्तू", stem("ष्टुञ्", upapada = "आयत"))
        assertEquals("कटप्रू", stem("प्रुङ्", upapada = "कट"))
        assertEquals("अग्रेगू", stem("गमॢँ", upapada = "अग्रे"))
        assertEquals("ग्रावस्तुत्", stem("ष्टुञ्", upapada = "ग्राव"))
    }

    @Test fun `नङ् and नन् take no इट्, and 6_4_19 reads the nasal`() {
        assertEquals(listOf("यज्ञ", "याच्ञ", "यत्न", "विश्न", "प्रश्न", "रक्ष्ण"),
            listOf("यजँ", "टुयाचृँ", "यतीँ", "विछँ", "प्रछँ", "रक्षँ").map { stem(it, affix = "नङ्") })
        assertEquals("स्वप्न", stem("ञिष्वपँ", affix = "नन्"))
    }
}
