package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.19 उपसर्गस्यायतौ: the र् of an upasarga becomes ल् before the root अय् (अयँ, 1.546). Kāśikā: प्लायते, पलायते,
 * पल्ययते. The root is known from the form's own derivation, never from its spelling: an अय् that is not this
 * root (परा + अयनम् from इण्) is left alone.
 */
object UpasargasyaAyatauSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.19",
    text = "उपसर्गस्यायतौ",
    hindiExplanation = "अय् धातु परे होने पर उपसर्ग के रेफ को लकार होता है, जैसे पलायते, प्लायते।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820019,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun DerivationTerm.isAyRoot() = sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } == "अयँ"

    /**
     * The upasarga before अय्, and the last र् that is its own. After 6.1.101 joins परा and अयते into one term, each
     * sound still records the pada it came from, and the joined अयते is kept among the dropped terms.
     */
    private fun target(state: DerivationState): Pair<DerivationTerm, Int>? {
        val ayIds = state.allEffectiveTerms.filter { it.isAyRoot() }.map { it.id }.toSet()
        if (ayIds.isEmpty()) return null
        for ((index, prefix) in state.terms.withIndex()) {
            if (state.samjnas.none { it.targetId == prefix.id && it.samjna == Samjna.UPASARGA }) continue
            val origins = prefix.completedPadaOrigins
            val joined = origins.size == prefix.varnas.size && origins.any { o -> o.any { it in ayIds } }
            val next = state.terms.getOrNull(index + 1)?.id in ayIds
            if (!joined && !next) continue
            val at = prefix.varnas.indices.lastOrNull { i ->
                prefix.varnas[i] == Vyanjana.RA && (origins.size != prefix.varnas.size || origins[i] == setOf(prefix.id))
            } ?: continue
            return prefix to at
        }
        return null
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (prefix, at) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(prefix.id, at, listOf(Vyanjana.LA), sutra),
            "8.2.19 replaces the र् of the upasarga with ल् before अय्.")
    }
}
