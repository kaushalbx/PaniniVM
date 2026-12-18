package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.24 अन्तरदेशे — after अन्तर्, the न of हन् is ण when no place is meant: अन्तर्हण्यते, अन्तर्हणनम्
 * (but अन्तर्हननो देशः). The derivation does not know whether a place is meant, so both are offered,
 * the unchanged form by default.
 */
object AntarAdesheSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.24",
    text = "अन्तरदेशे",
    hindiExplanation = "देश अर्थ न होने पर अन्तर् से परे हन् के न् को ण् होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = true,
    kramaValue = 840024,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState) = hanNasal(state)?.takeIf { it.afterAntar }
    override val appliesByDefault = false
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val t = requireNotNull(target(state))
        return listOf(DerivationChange(state.replaceTermVarna(t.termId, t.index, listOf(Vyanjana.NNA), sutra),
            "8.4.24: after अन्तर्, not of a place, the न of हन् becomes ण."),
            DerivationChange(state, "8.4.24 declined (a place is meant).", applied = false))
    }
}
