package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.*
import dev.panini.derivation.DerivationalEnvironment as E

/** The niṣṭhā sūtras 8.2.46–8.2.60 with what feeds them (6.1.23, 6.1.24, 6.4.60); each sense only when stated. */
class NisthaSutrasTest {
    private fun kta(id: String, vararg env: E, upasarga: String? = null, samjna: Samjna = Samjna.KTA,
        meaning: DerivationalMeaning? = null) = KrdantaEngine().deriveAll(KrdantaDerivationRequest(
            dhatu = id, samjna = samjna, upasarga = upasarga, meaning = meaning, environments = env.toSet()))
        .map { it.final.surface }.toSet()

    @Test fun `kshi, shyai and anc (8_2_46 to 8_2_48)`() {
        assertEquals(setOf("क्षीणवत्"), kta("01.0269", samjna = Samjna.KTAVATU) - setOf("क्षीणवद्"))
        assertEquals(setOf("शीन"), kta("01.1118", E.DRAVAMURTI))
        assertEquals(setOf("शीत"), kta("01.1118", E.SPARSHA))
        assertEquals(setOf("श्यान"), kta("01.1118"))
        assertEquals(setOf("अक्न"), kta("01.0215"))
        assertEquals(setOf("अक्त"), kta("01.0215", meaning = DerivationalMeaning.APADANA))
    }

    @Test fun `div and nir-va (8_2_49, 8_2_50)`() {
        assertEquals(setOf("द्यून"), kta("04.0001"))
        assertEquals(setOf("द्यूत"), kta("04.0001", E.VIJIGISHA))
        assertEquals(setOf("निर्वाण"), kta("02.0045", upasarga = "निर्"))
        assertEquals(setOf("निर्वात"), kta("02.0045", E.VATA, upasarga = "निर्"))
    }

    @Test fun `pra-styai, phulla and the rest (8_2_54, 8_2_55)`() {
        assertEquals(setOf("स्तीम", "स्तीत").map { "प्र$it" }.toSet(), kta("01.1059", upasarga = "प्र"))
        assertEquals(setOf("फुल्ल"), kta("01.0594"))
        assertEquals(setOf("क्षीब"), kta("01.0442"))
        assertEquals(setOf("कृश"), kta("04.0140"))
    }

    @Test fun `ta kept and the stated forms (8_2_57 to 8_2_60)`() {
        assertEquals(setOf("ध्यात"), kta("01.1056"))
        assertEquals(setOf("वित्त"), kta("06.0168", E.BHOGA_PRATYAYA))
        assertEquals(setOf("विन्न"), kta("06.0168"))
        assertEquals(setOf("भित्त"), kta("07.0002", E.SHAKALA))
        assertEquals(setOf("भिन्न"), kta("07.0002"))
        assertEquals(setOf("ऋण"), kta("01.1086", E.ADHAMARNYA))
        assertEquals(setOf("ऋत"), kta("01.1086"))
    }
}
