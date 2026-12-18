package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.term
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 8.4.21 उभौ साभ्यासस्य — with the abhyāsa, both न of अन् become ण: प्राणिणिषति, प्राणिणत्. */
object UbhauSabhyasasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.21",
    text = "उभौ साभ्यासस्य",
    hindiExplanation = "अभ्याससहित अन् धातु के दोनों न् को ण् होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840021,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
    dependencies = setOf("8.4.19"),
), DerivationSutra {
    // After 8.4.19 the root's ण is followed by the abhyāsa's इ and न (अन् → अनिन् by 6.1.2): ण इ न.
    private fun target(state: DerivationState): Pair<String, Int>? {
        if ("8.4.19" !in state.appliedSutras || !state.hasRoot("अनँ")) return null
        return state.terms.firstNotNullOfOrNull { term ->
            (2..term.varnas.lastIndex).firstOrNull { i ->
                term.varnas[i] == Vyanjana.NA && term.varnas[i - 1] == Svara.I && term.varnas[i - 2] == Vyanjana.NNA
            }?.let { term.id to it }
        }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(id, index, listOf(Vyanjana.NNA), sutra),
            "8.4.21: the abhyāsa's न of अन् also becomes ण.")
    }
}
