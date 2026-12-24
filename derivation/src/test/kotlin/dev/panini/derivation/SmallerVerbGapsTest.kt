package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.Test
import kotlin.test.assertEquals

/** 7.4.57 for an objectless मुच्, ईयङ् (3.1.29) before णिच्, and 6.3.92, with the Kāśikā's examples. */
class SmallerVerbGapsTest {
    private fun forms(root: String, sanadi: String, pada: PadaType, lakara: Lakara = Lakara.LAT, vararg said: DerivationalEnvironment) =
        TingantaEngine().deriveAll(TingantaDerivationRequest(root, lakara = lakara, pada = pada, sanadiPratyayas = listOf(sanadi), environments = said.toSet())).map { it.final.surface }.toSet()

    @Test fun `मुच् without an object`() {
        assertEquals(setOf("मोक्षते", "मुमुक्षते"), forms("06.0166", "सन्", PadaType.ATMANEPADA, Lakara.LAT, DerivationalEnvironment.AKARMAKA))
        assertEquals(setOf("मुमुक्षति"), forms("06.0166", "सन्", PadaType.PARASMAIPADA))
    }

    @Test fun `ईयङ् is optional before णिच्`() {
        assertEquals(setOf("ऋतीययति", "अर्तयति"), forms("01.1166", "णिच्", PadaType.PARASMAIPADA))
        assertEquals(setOf("आर्तितीयत्", "आर्तितीयद्", "आर्तितत्", "आर्तितद्"), forms("01.1166", "णिच्", PadaType.PARASMAIPADA, Lakara.LUNG))
    }

    @Test fun `अद्रि stands for the टि of विष्वच् and देव and of pronouns before अञ्च्`() {
        fun form(stem: String, vibhakti: Vibhakti, vacana: Vacana) = SubantaEngine().derive(SubantaDerivationRequest(stem, vibhakti, vacana, Linga.PUMS)).final.surface
        assertEquals(listOf("विष्वद्र्यङ्", "देवद्र्यङ्", "तद्र्यङ्", "यद्र्यङ्"),
            listOf("विष्वद्र्यच्", "देवद्र्यच्", "तद्र्यच्", "यद्र्यच्").map { form(it, Vibhakti.PRATHAMA, Vacana.EKAVACANA) })
        assertEquals("विष्वद्रीचः", form("विष्वद्र्यच्", Vibhakti.DVITIYA, Vacana.BAHUVACANA))
    }
}
