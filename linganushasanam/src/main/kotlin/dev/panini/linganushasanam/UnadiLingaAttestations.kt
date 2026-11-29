package dev.panini.linganushasanam

import dev.panini.core.Linga
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.toDevanagari
import dev.panini.unadipatha.UnadiPatha

/**
 * Gender recorded for Uṇādi derivatives by the Uṇādipāṭha's own vṛtti citations.
 *
 * @property tapFormed true when the sūtra's affix ends in अ (so the stem does) and the attested feminine is
 * that stem with आ: the आ is then टाप् (4.1.4 अजाद्यतष्टाप्), as in गङ्ग → गङ्गा (1.120). Its gender is then
 * left to the Liṅgānuśāsana (11 ऊङाबन्तश्च), which names टाप्.
 */
data class UnadiLingaAttestation(
    val form: String,
    val lingas: Set<Linga>,
    val sutraNumbers: Set<String>,
    val tapFormed: Boolean,
)

object UnadiLingaAttestations {
    private val byForm: Map<String, UnadiLingaAttestation> by lazy { build() }

    fun find(form: String): UnadiLingaAttestation? = byForm[form.trim()]

    private fun build(): Map<String, UnadiLingaAttestation> {
        data class Raw(val lingas: Set<Linga>, val sutra: String, val tap: Boolean)
        val raws = mutableMapOf<String, MutableList<Raw>>()
        for (sutra in UnadiPatha.executableSutras) {
            if (sutra.lexicalAttestations.isEmpty()) continue
            // The surface affix each root takes; its final varṇa is the final of the derived stem.
            val affixes: List<List<Varna>> by lazy {
                sutra.roots.mapNotNull { root -> runCatching { sutra.matchFor(root).pratyayaSurfaceVarnas }.getOrNull() }
            }
            for (attestation in sutra.lexicalAttestations) {
                if (attestation.lingas.isEmpty()) continue
                val form = attestation.form
                val tap = attestation.lingas == setOf(Linga.STRI) && form.lastOrNull() == Svara.AA &&
                    affixes.any { affix -> affix.lastOrNull() == Svara.A && (form.dropLast(1) + Svara.A).takeLast(affix.size) == affix }
                val text = form.toDevanagari()
                raws.getOrPut(text) { mutableListOf() } += Raw(attestation.lingas,
                    attestation.attributedSutra ?: sutra.number, tap)
            }
        }
        return raws.mapValues { (form, list) ->
            UnadiLingaAttestation(form, list.flatMap { it.lingas }.toSet(), list.map { it.sutra }.toSet(),
                tapFormed = list.all { it.tap })
        }
    }
}
