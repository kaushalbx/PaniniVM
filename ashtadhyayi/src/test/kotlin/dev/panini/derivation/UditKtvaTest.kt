package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.*

class UditKtvaTest {
    private val engine = KrdantaEngine()
    private fun forms(dhatu: String) = engine.deriveAll(KrdantaDerivationRequest(dhatu = dhatu, samjna = Samjna.KTVA))
        .map { it.final.surface }.toSet()

    @Test fun `an udit root takes it optionally before ktva (7_2_56)`() {
        assertEquals(setOf("शमित्वा", "शान्त्वा"), forms("शम्"))
    }

    @Test fun `kram lengthens optionally before a jhal-initial ktva (6_4_18)`() {
        assertEquals(setOf("क्रमित्वा", "क्रान्त्वा", "क्रन्त्वा"), forms("क्रम्"), engine.deriveAll(KrdantaDerivationRequest(dhatu = "क्रम्", samjna = Samjna.KTVA)).joinToString { it.final.surface + it.applications.map { a -> a.sutra } })
    }

    @Test fun `the default derivation keeps it`() {
        assertEquals("क्रमित्वा", engine.deriveSourceStem("क्रम्", "क्त्वा").surface)
    }
}
