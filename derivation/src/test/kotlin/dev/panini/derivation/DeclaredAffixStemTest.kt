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

    @Test fun `8_2_36 sets 8_2_30 aside for a क्विप् stem of राज्`() {
        assertEquals(setOf("सम्राड्भिः"), forms("सम्राज्", Vibhakti.TRTIYA, Vacana.BAHUVACANA, Linga.PUMS, "क्विप्", "01.0956"))
    }
}
