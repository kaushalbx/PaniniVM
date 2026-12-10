package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.*

/** 7.2.45 रधादिभ्यश्च, 7.1.60 मस्जिनशोर्झलि and the नश् half of 6.4.32, as the Kāśikā gives them. */
class RadhadiTest {
    private val engine = KrdantaEngine()
    private fun forms(d: String, s: Samjna) = engine.deriveAll(KrdantaDerivationRequest(dhatu = d, samjna = s))
        .map { it.final.surface }.toSet()

    @Test fun `a radhadi root takes it optionally (7_2_45)`() {
        assertEquals(setOf("रधितृ", "रद्धृ"), forms("रध्", Samjna.TRC))
        assertEquals(setOf("रधित्वा", "रद्ध्वा"), forms("रध्", Samjna.KTVA))
    }

    @Test fun `nash takes num before a jhal (7_1_60)`() {
        assertEquals(setOf("नशितुम्", "नंष्टुम्"), forms("नश्", Samjna.TUMUN))
        assertEquals(setOf("नशितृ", "नंष्टृ"), forms("नश्", Samjna.TRC))
    }

    @Test fun `the nishtha takes no it and the num falls to 6_4_24`() {
        assertEquals(setOf("नष्ट"), forms("नश्", Samjna.KTA))
    }

    @Test fun `nash keeps the num optionally before ktva (6_4_32)`() {
        assertEquals(setOf("नशित्वा", "नंष्ट्वा", "नष्ट्वा"), forms("नश्", Samjna.KTVA))
    }
}
