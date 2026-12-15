package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.vakya.VakyaReader
import dev.panini.ashtadhyayi.vakya.VakyaRelations
import dev.panini.ashtadhyayi.vakya.VakyaSutra
import dev.panini.core.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import kotlin.test.*

/**
 * Sūtras that state their sentence ([VakyaSutra]) are checked against their own matches(): in every state reached
 * by a sample of real derivations, whenever matches() accepts, the sentence must admit. A sentence narrower than
 * matches() would let an index skip a sūtra that applies.
 */
class VakyaParityTest {
    private val vakyaSutras = Ashtadhyayi.executableSutras.filter { it is VakyaSutra }

    private fun states(): List<DerivationState> {
        val krdanta = KrdantaEngine()
        val tinanta = TingantaEngine()
        val named = vakyaSutras.flatMap { (it as VakyaSutra).vakya.sthani.dhatuUpadeshas.orEmpty() }.toSet()
        val roots = DhatuPatha.all.filter { it.gana != DhatuGana.CURADI }
            .filterIndexed { index, root -> index % 9 == 0 || root.upadesha in named }
        val results = buildList {
            roots.forEach { root ->
                listOf(Samjna.KTA, Samjna.KTVA).forEach { samjna ->
                    runCatching { add(krdanta.derive(KrdantaDerivationRequest(root.id, samjna))) }
                }
            }
            listOf("गम्", "हन्", "जन्", "खन्", "क्रम्", "शम्", "दंश्", "नी", "स्तु", "शक्", "चि", "इ").forEach { root ->
                listOf(Lakara.LIT, Lakara.LAT).forEach { lakara ->
                    Vacana.entries.forEach { vacana ->
                        runCatching {
                            add(tinanta.derive(TingantaDerivationRequest(root, vacana, Purusha.PRATHAMA, lakara, pada = PadaType.PARASMAIPADA)))
                        }
                    }
                }
            }
        }
        return results.flatMap { result -> result.applications.map { it.before } + result.final }
    }

    @Test fun `every stated sentence admits each state its sutra accepts`() {
        assertTrue(vakyaSutras.size >= 6, "The 6.4 pilot sūtras state their sentences.")
        val reached = states()
        assertTrue(reached.size > 1000, "The sample reaches enough states: ${reached.size}.")
        val narrower = mutableListOf<String>()
        val fired = mutableMapOf<String, Int>()
        reached.forEach { state ->
            vakyaSutras.forEach { sutra ->
                val accepts = runCatching { sutra.matches(state) }.getOrDefault(false)
                if (accepts) {
                    fired.merge(sutra.sutra, 1, Int::plus)
                    if (!VakyaReader.admits((sutra as VakyaSutra).vakya, state)) narrower += "${sutra.sutra} at ${state.surface}"
                }
            }
        }
        assertTrue(narrower.isEmpty(), "Sentences narrower than matches(): ${narrower.distinct().take(20)}")
        assertTrue(vakyaSutras.all { (fired[it.sutra] ?: 0) > 0 }, "Every pilot sūtra is exercised: $fired")
    }

    /** 6.4.21 राल्लोपः is taught for च्छ्/व् after र्, a part of 6.4.19's domain: there it is the apavāda.
     * 6.4.82 एरनेकाचोऽसंयोगपूर्वस्य takes the many-vowel इवर्ण-final dhātus out of 6.4.77 likewise. */
    @Test fun `apavada relations follow from the sentences`() {
        val bySutra = vakyaSutras.associate { it.sutra to (it as VakyaSutra).vakya }
        val relations = bySutra.flatMap { (q, qv) ->
            bySutra.filter { (p, pv) -> p != q && VakyaRelations.isApavada(qv, pv) }.keys.map { p -> "$q > $p" }
        }.sorted()
        assertEquals(listOf("6.4.21 > 6.4.19", "6.4.81 > 6.4.77", "6.4.82 > 6.4.77"), relations)
    }
}
