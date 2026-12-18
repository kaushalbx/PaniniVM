package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.term
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.7 अह्नोऽदन्तात्: the न् of अह्न (5.4.88) after an अ-final prior member with र् or ष् becomes ण्.
 * Kāśikā: पूर्वाह्णः, अपराह्णः. The members have merged (पूर्व + अह्नः → पूर्वाह्नः), so the sounds are traced to the
 * padas they came from.
 */
object AhnoDantatSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.7",
    text = "अह्नोऽदन्तात्",
    hindiExplanation = "अदन्त पूर्वपद से परे अह्न के नकार को णकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840007,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState): Pair<DerivationTerm, Int>? {
        if (DerivationalEnvironment.SAMASA_PURVAPADA !in state.context.environments) return null
        for (term in state.terms) {
            val origins = term.completedPadaOrigins
            if (origins.size != term.varnas.size) continue
            val at = (1 until term.varnas.size).firstOrNull { i ->
                term.varnas[i] == Vyanjana.NA && term.varnas[i - 1] == Vyanjana.HA && i >= 2 && term.varnas[i - 2] == Svara.AA &&
                    origins[i - 2].size == 2 // the आ joins the prior member's अ and the अ of अह्न
            } ?: continue
            val leftId = origins[at - 2].firstOrNull { it != origins[at].singleOrNull() } ?: continue
            val prior = (0 until at - 2).filter { leftId in origins[it] }.map { term.varnas[it] }
            if (prior.any { it == Vyanjana.RA || it == Vyanjana.SSA }) return term to at
        }
        return null
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (term, at) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(term.id, at, listOf(Vyanjana.NNA), sutra),
            "8.4.7: ण् for the न् of अह्न after an अ-final prior member.")
    }
}
