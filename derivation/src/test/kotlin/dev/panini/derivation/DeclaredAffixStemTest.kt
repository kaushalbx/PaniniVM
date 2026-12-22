package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.Test
import kotlin.test.assertEquals

/** Stems supplied with the affix (and root) they were made with decline by the rules that name that affix. */
class DeclaredAffixStemTest {
    private val engine = SubantaEngine()

    private fun forms(stem: String, vibhakti: Vibhakti, vacana: Vacana, linga: Linga, affix: String, root: String? = null) =
        engine.deriveAll(SubantaDerivationRequest(stem, vibhakti, vacana, linga, sourceSuffixUpadeshas = setOf(affix), sourceDhatuId = root))
            .filter { r -> r.applications.none { it.sutra in setOf("8.4.46", "8.4.47", "8.4.57") } }.map { it.final.surface }.toSet()

    @Test fun `6_4_11 lengthens a stem in तृच्`() {
        assertEquals(setOf("कर्तारौ"), forms("कर्तृ", Vibhakti.PRATHAMA, Vacana.DVIVACANA, Linga.PUMS, "तृच्"))
        assertEquals(setOf("कर्तारम्"), forms("कर्तृ", Vibhakti.DVITIYA, Vacana.EKAVACANA, Linga.PUMS, "तृच्"))
    }

    @Test fun `8_2_62 gives a कवर्ग sound to a stem in क्विन्, also before a हलादि ending`() {
        assertEquals(setOf("दिक्", "दिग्"), forms("दिश्", Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.STRI, "क्विन्", "06.0003"))
        assertEquals(setOf("दिग्भिः"), forms("दिश्", Vibhakti.TRTIYA, Vacana.BAHUVACANA, Linga.STRI, "क्विन्", "06.0003"))
    }

    @Test fun `a stem stated to be a root declines as one`() {
        val cases = listOf(
            Triple("ग्रामणी", "01.1049", listOf(Vibhakti.PRATHAMA to Vacana.EKAVACANA to "ग्रामणीः", Vibhakti.PRATHAMA to Vacana.DVIVACANA to "ग्रामण्यौ", Vibhakti.SAPTAMI to Vacana.EKAVACANA to "ग्रामण्याम्")),
            Triple("स्वभू", "01.0001", listOf(Vibhakti.PRATHAMA to Vacana.DVIVACANA to "स्वभुवौ", Vibhakti.DVITIYA to Vacana.EKAVACANA to "स्वभुवम्")),
            Triple("सुधी", "01.1056", listOf(Vibhakti.PRATHAMA to Vacana.BAHUVACANA to "सुधियः")),
            Triple("खलपू", "09.0014", listOf(Vibhakti.PRATHAMA to Vacana.DVIVACANA to "खलप्वौ")),
            Triple("गोपा", "01.1074", listOf(Vibhakti.PRATHAMA to Vacana.EKAVACANA to "गोपाः", Vibhakti.PRATHAMA to Vacana.DVIVACANA to "गोपौ",
                Vibhakti.DVITIYA to Vacana.BAHUVACANA to "गोपः", Vibhakti.TRTIYA to Vacana.EKAVACANA to "गोपा", Vibhakti.SASTHI to Vacana.BAHUVACANA to "गोपाम्")))
        for ((stem, root, rows) in cases) for ((vv, form) in rows)
            assertEquals(setOf(form), forms(stem, vv.first, vv.second, Linga.PUMS, if (stem == "गोपा") "विच्" else "क्विप्", root), "$stem $vv")
    }

    @Test fun `श्री is नदी only optionally (1_4_4 to 1_4_6)`() {
        assertEquals(setOf("श्रियै", "श्रिये"), forms("श्री", Vibhakti.CHATURTHI, Vacana.EKAVACANA, Linga.STRI, "क्विप्", "01.1044"))
        assertEquals(setOf("श्रीणाम्", "श्रियाम्"), forms("श्री", Vibhakti.SASTHI, Vacana.BAHUVACANA, Linga.STRI, "क्विप्", "01.1044"))
        assertEquals(setOf("श्रियौ"), forms("श्री", Vibhakti.PRATHAMA, Vacana.DVIVACANA, Linga.STRI, "क्विप्", "01.1044"))
    }

    @Test fun `7_1_74 declines a stated भाषितपुंस्क neuter as the masculine too`() {
        fun f(v: Vibhakti, env: Set<DerivationalEnvironment>) = engine.deriveAll(SubantaDerivationRequest("शुचि", v, Vacana.EKAVACANA, Linga.NAPUMSAKA, environments = env))
            .filter { r -> r.applications.none { it.sutra in setOf("8.4.46", "8.4.47", "8.4.57") } }.map { it.final.surface }.toSet()
        assertEquals(setOf("शुचिने"), f(Vibhakti.CHATURTHI, emptySet()))
        assertEquals(setOf("शुचये", "शुचिने"), f(Vibhakti.CHATURTHI, setOf(DerivationalEnvironment.BHASHITAPUMSKA)))
        assertEquals(setOf("शुचेः", "शुचिनः"), f(Vibhakti.SASTHI, setOf(DerivationalEnvironment.BHASHITAPUMSKA)))
    }

    @Test fun `8_2_36 sets 8_2_30 aside for a क्विप् stem of राज्`() {
        assertEquals(setOf("सम्राड्भिः"), forms("सम्राज्", Vibhakti.TRTIYA, Vacana.BAHUVACANA, Linga.PUMS, "क्विप्", "01.0956"))
    }
}
