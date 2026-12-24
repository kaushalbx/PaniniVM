package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.Lakara
import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals

/** An engine that remembers which sūtras did not apply derives exactly what one that asks every sūtra at every step does. */
class RememberedRefusalsTest {
    private val remembering = DerivationEngine(Ashtadhyayi.executableSutras)
    private val asking = DerivationEngine(Ashtadhyayi.executableSutras, rememberRefusals = false)

    private fun same(name: String, derive: (DerivationEngine) -> List<DerivationResult>) {
        val (one, other) = listOf(remembering, asking).map(derive)
        assertEquals(other.map { it.final }, one.map { it.final }, name)
        assertEquals(other.map { it.events }, one.map { it.events }, name)
    }

    @Test fun `verbs of every kind of root`() {
        for (root in listOf("भू", "अद्", "हु", "रुधिँर्", "डुक्रीञ्", "चुरँ", "मस्ज्")) for (lakara in listOf(Lakara.LAT, Lakara.LUNG, Lakara.LIT))
            same("$root $lakara") { listOf(TingantaEngine(it).derive(TingantaDerivationRequest(root, lakara = lakara))) }
        same("गम् with its options") { TingantaEngine(it).deriveAll(TingantaDerivationRequest("गम्", lakara = Lakara.LAT)) }
    }

    @Test fun `nouns and participles`() {
        for (stem in listOf("राम", "राजन्", "अदस्")) for (vibhakti in Vibhakti.entries)
            same("$stem $vibhakti") { SubantaEngine(it).deriveAll(SubantaDerivationRequest(stem, vibhakti, Vacana.BAHUVACANA, Linga.PUMS)) }
        for (root in listOf("लिह्", "मस्ज्", "वच्", "दा")) same(root) { listOf(KrdantaEngine(it).derive(KrdantaDerivationRequest(root, Samjna.KTA))) }
    }
}
