package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.16 आनि लोट्: after an upasarga with र्, the न् of the loṭ ending आनि becomes ण्. Kāśikā: प्रवपाणि, परिवपाणि,
 * प्रयाणि, परियाणि. A finished verb (one with its dhātu given) ending in आनि is that loṭ ending.
 */
object AniLotSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.16",
    text = "आनि लोट्",
    hindiExplanation = "उपसर्गस्थ निमित्त से परे लोट् के आनि के नकार को णकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840016,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState): Pair<DerivationTerm, Int>? {
        for (index in 0 until state.terms.lastIndex) {
            val left = state.terms[index]
            val verb = state.terms[index + 1]
            if (state.samjnas.none { it.targetId == left.id && it.samjna == Samjna.UPASARGA } || verb.sourceDhatuId == null) continue
            if (verb.varnas.takeLast(3) != listOf(Svara.AA, Vyanjana.NA, Svara.I)) continue
            val na = crossMemberNa(state, left, verb) ?: continue
            if (na == verb.varnas.lastIndex - 1) return verb to na
        }
        return null
    }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (verb, na) = requireNotNull(site(context))
        return DerivationChange(context.replaceTermVarna(verb.id, na, listOf(Vyanjana.NNA), sutra),
            "8.4.16: ण् for the न् of the loṭ ending आनि after an upasarga with र्.")
    }
}
