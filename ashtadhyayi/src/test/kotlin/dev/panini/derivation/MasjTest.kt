package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.*

/** 7.1.60 मस्जिनशोर्झलि for मस्ज् (नुम् before the final) and 8.2.29 स्कोः संयोगाद्योरन्ते च before a झल्. */
class MasjTest {
    private fun all(d: String, s: Samjna) =
        KrdantaEngine().deriveAll(KrdantaDerivationRequest(dhatu = d, samjna = s)).map { it.final.surface }.toSet()

    @Test fun `masj takes num before a jhal and loses its s`() {
        assertEquals(setOf("मङ्क्तृ"), all("मस्ज्", Samjna.TRC))
        assertEquals(setOf("मङ्क्तुम्"), all("मस्ज्", Samjna.TUMUN))
        assertEquals(setOf("मग्न"), all("मस्ज्", Samjna.KTA))
        assertEquals(setOf("मङ्क्त्वा", "मक्त्वा"), all("मस्ज्", Samjna.KTVA))
    }

    @Test fun `the s of lasj drops before a jhal`() {
        assertEquals(setOf("लग्न"), all("लस्ज्", Samjna.KTA))
    }

    @Test fun `the k of taksh drops before a jhal`() {
        assertEquals(setOf("तष्ट"), all("तक्ष्", Samjna.KTA))
    }

    @Test fun `the s becomes j before the voiced j (8_4_40, 8_4_53)`() {
        assertEquals(setOf("मज्जन"), all("मस्ज्", Samjna.LYUT))
        assertEquals(setOf("लज्जितुम्"), all("लस्ज्", Samjna.TUMUN))
        assertEquals(setOf("सज्जित"), all("सस्ज्", Samjna.KTA))
    }
}
