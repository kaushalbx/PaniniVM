package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.*

/** 8.2.33 वा द्रुहमुहष्णुहष्णिहाम्: घ् beside the ढ् of 8.2.31. */
class DruhadiTest {
    private val engine = KrdantaEngine()
    private fun forms(d: String, s: Samjna) = engine.deriveAll(KrdantaDerivationRequest(dhatu = d, samjna = s))
        .map { it.final.surface }.toSet()

    @Test fun `muh gives gha or dha`() {
        assertEquals(setOf("मूढ", "मुग्ध"), forms("मुह्", Samjna.KTA))
        assertEquals(setOf("मोहितृ", "मोढृ", "मोग्धृ"), forms("मुह्", Samjna.TRC))
    }

    @Test fun `druh gives drogdhr and drodhr`() {
        assertTrue(setOf("द्रोग्धृ", "द्रोढृ").all { it in forms("द्रुह्", Samjna.TRC) }, forms("द्रुह्", Samjna.TRC).toString())
    }

    @Test fun `other h roots keep only dha`() {
        assertEquals(setOf("रूढ"), forms("रुह्", Samjna.KTA))
    }
}
