package dev.panini.derivation

import dev.panini.core.SamasaType
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** Whole words said twice, from the Kāśikā on 8.1.1–8.1.15. */
class DvirvacanaTest {
    /** sūtra | word | accented vowel | stem | kind | sense | forms, those with the doubling first */
    @Test fun `the examples of the Kashika`() {
        val wrong = """
            8.1.4|पचति|0|पचति|TINANTA|NITYA|पचतिपचति
            8.1.4|भुक्त्वा|1|भुक्त्वा|NIPATA|NITYA|भुक्त्वाभुक्त्वा
            8.1.4|भोजम्|0|भोजम्|NIPATA|NITYA|भोजम्भोजम्
            8.1.4|ग्रामः|0|ग्राम|SUBANTA|VIPSA|ग्रामोग्रामः
            8.1.4|जनपदः|0|जनपद|SUBANTA|VIPSA|जनपदोजनपदः
            8.1.4|वृक्षम्|1|वृक्ष|SUBANTA|VIPSA|वृक्षव्ँवृक्षम्
            8.1.5|परि|0|परि|GATI|VARJANA|परिपरि परि
            8.1.6|प्र|0|प्र|GATI|PADAPURANA|प्रप्र
            8.1.6|सम्|0|सम्|GATI|PADAPURANA|संसम्
            8.1.6|उप|0|उप|GATI|PADAPURANA|उपोप
            8.1.7|उपरि|1|उपरि|NIPATA|SAMIPYA|उपर्युपरि
            8.1.7|अधि|0|अधि|NIPATA|SAMIPYA|अध्यधि
            8.1.7|अधः|1|अधस्|NIPATA|SAMIPYA|अधोऽधः
            8.1.8|माणवक|0|माणवक|AMANTRITA|SAMMATI|माणवक३माणवक माणवकमाणवक
            8.2.95|चौर|0|चौर|AMANTRITA|BHARTSANA|चौरचौर३ चौर३चौर
            8.1.12|लुनीहि|2|लुनीहि|TINANTA|KRIYASAMABHIHARA|लुनीहिलुनीहि
            8.1.12|कतरा|1|कतर|SUBANTA|SAMPRADHARANA|कतराकतरा
            8.1.9|एकम्|0|एक|SUBANTA|VIPSA|एकैकम्
            8.1.9|एकया|1|एक|SUBANTA|VIPSA|एकैकया
            8.1.10|गतः|1|गत|SUBANTA|ABADHA|गतगतः
            8.1.10|नष्टा|1|नष्ट|SUBANTA|ABADHA|नष्टनष्टा
            8.1.11|पटुः|1|पटु|SUBANTA|PRAKARA|पटुपटुः
            8.1.12|मृद्वी|1|मृदु|SUBANTA|PRAKARA|मृदुमृद्वी
            8.1.11|कालिका|1|कालक|SUBANTA|PRAKARA|कालककालिका
            8.1.12|मूले|0|मूल|SUBANTA|ANUPURVYA|मूलेमूले
            8.1.12|अहिः|0|अहि|SUBANTA|CAPALA|अहिरहिः
            8.1.12|अन्यम्|1|अन्य|SUBANTA|KARMAVYATIHARA|अन्योऽन्यम्
            8.1.12|इतरम्|0|इतर|SUBANTA|KARMAVYATIHARA|इतरेतरम्
            8.1.13|प्रियेण|1|प्रिय|SUBANTA|AKRCCHRA|प्रियप्रियेण प्रियेण
            8.1.14|यथा|1|यथा|NIPATA|YATHASVA|यथायथम्
            8.1.15|द्वौ|0|द्वि|SUBANTA|RAHASYA|द्वन्द्वम्
        """.trimIndent().lines().filter { it.isNotBlank() }.mapNotNull { row ->
            val c = row.split("|")
            val forms = double(c[1], c[2].toInt(), c[3], VakyaWordKind.valueOf(c[4]), DvirvacanaSense.valueOf(c[5]))
            val found = forms.map { it.surface }.distinct()
            if (found == c[6].split(" ") && forms.any { form -> form.applications.any { it.sutra == c[0] } }) null else "$row -> $found"
        }
        assertEquals("", wrong.joinToString("\n"))
    }

    private fun double(word: String, udatta: Int, stem: String, kind: VakyaWordKind, sense: DvirvacanaSense) = DvirvacanaEngine().all(
        AccentedWord.of(word, udatta, VisargaSource.S.takeIf { word.endsWith("ः") }), DvirvacanaStep(stem, kind, sense))

    @Test fun `a pluta vowel is not joined to the next`() = assertEquals(listOf("अभिरूपक३ अभिरूपक", "अभिरूपकाभिरूपक"),
        double("अभिरूपक", 0, "अभिरूपक", VakyaWordKind.AMANTRITA, DvirvacanaSense.KOPA).map { it.surface })

    @Test fun `the accent of the pair`() {
        fun marked(word: String, udatta: Int, stem: String, sense: DvirvacanaSense) = double(word, udatta, stem, VakyaWordKind.SUBANTA, sense).first().marked()
        assertEquals("पच॑तिपचति", marked("पचति", 0, "पचति", DvirvacanaSense.NITYA))
        assertEquals("चौर॑चौ॒र३", double("चौर", 0, "चौर", VakyaWordKind.AMANTRITA, DvirvacanaSense.BHARTSANA).first().marked())
        assertEquals("मा॒ण॒व॒क॑३माणवक", double("माणवक", 0, "माणवक", VakyaWordKind.AMANTRITA, DvirvacanaSense.SAMMATI).first().marked())
        assertEquals("ग॒तग॑तः", marked("गतः", 1, "गत", DvirvacanaSense.ABADHA))
        assertEquals("प॒टु॒प॒टुः", marked("पटुः", 1, "पटु", DvirvacanaSense.PRAKARA))
        assertEquals("एकै॑कम्", marked("एकम्", 0, "एक", DvirvacanaSense.VIPSA))
    }

    @Test fun `no rule doubles a word in a sense it does not have`() {
        assertTrue(double("परि", 0, "परि", VakyaWordKind.GATI, DvirvacanaSense.PADAPURANA).isEmpty())
        assertTrue(double("उपरि", 1, "उपरि", VakyaWordKind.NIPATA, DvirvacanaSense.VARJANA).isEmpty())
    }

    @Test fun `a member praised by kashthadi loses its accent`() {
        val form = WordAccent().compound("काष्ठाध्यापक", AccentedWord.of("काष्ठ", 0), "अध्यापक", SamasaType.KARMADHARAYA, senses = setOf(SamasaSense.PUJANA)).first()
        assertEquals("काष्ठा॑ध्यापक", form.marked())
        assertEquals(listOf("8.1.67", "6.1.158"), form.applications.map { it.sutra })
    }
}
