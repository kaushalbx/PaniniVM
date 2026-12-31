package dev.panini.derivation.lexicon

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiPatha

/**
 * Gender recorded for Uṇādi derivatives by the Uṇādipāṭha's own vṛtti citations.
 *
 * @property tapFormed true when the stem the sūtra derives ends in अ and the attested feminine is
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
            for (word in sutra.words) if (word.lingas.isNotEmpty())
                raws.getOrPut(word.form) { mutableListOf() } += Raw(word.lingas, sutra.number, sutra.tapFormed(word))
        }
        return raws.mapValues { (form, list) ->
            UnadiLingaAttestation(form, list.flatMap { it.lingas }.toSet(), list.map { it.sutra }.toSet(),
                tapFormed = list.all { it.tap })
        }
    }
}
