package dev.panini.ashtadhyayi.adhyaya8.pada3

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

object NapareNahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.27",
    text = "नपरे नः",
    hindiExplanation = "मकार के बाद नकारपरक हकार होने पर विकल्प से नकार होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 3,
    optional = true,
    kramaValue = 830027,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
    blocks = setOf("8.3.23"),
), DerivationSutra {
    override fun matches(context: DerivationState) = haClusterBoundary(context, Vyanjana.NA) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (left, _) = requireNotNull(haClusterBoundary(context, Vyanjana.NA))
        return DerivationChange(context.replaceTermVarna(left.id, left.varnas.lastIndex, listOf(Vyanjana.NA), sutra),
            "8.3.27 optionally substitutes n for final m before immediate h+n.")
    }
}
