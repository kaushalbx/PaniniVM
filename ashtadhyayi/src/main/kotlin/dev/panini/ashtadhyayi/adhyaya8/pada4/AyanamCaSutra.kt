package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 8.4.25 अयनं च — after अन्तर्, the न of अयन too, when no place is meant: अन्तरयणं शोभनम्. Offered as 8.4.24 is. */
object AyanamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.25",
    text = "अयनं च",
    hindiExplanation = "देश अर्थ न होने पर अन्तर् से परे अयन के न् को ण् होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = true,
    kramaValue = 840025,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val ayana = listOf(Svara.A, Vyanjana.YA, Svara.A, Vyanjana.NA)
    private fun target(state: DerivationState): Pair<String, Int>? = (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
        val left = state.terms[i]
        val right = state.terms[i + 1]
        (right.id to 3).takeIf { left.upadesha == "अन्तर्" && right.varnas.take(4) == ayana }
    }
    override val appliesByDefault = false
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (id, index) = requireNotNull(target(state))
        return listOf(DerivationChange(state.replaceTermVarna(id, index, listOf(Vyanjana.NNA), sutra),
            "8.4.25: after अन्तर्, not of a place, the न of अयन becomes ण."),
            DerivationChange(state, "8.4.25 declined (a place is meant).", applied = false))
    }
}
