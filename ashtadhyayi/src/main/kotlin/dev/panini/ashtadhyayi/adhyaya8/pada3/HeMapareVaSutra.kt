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
/** Vārttika: `YavalapareYavalaVaVartika`. */
object HeMapareVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.26",
    text = "हे मपरे वा",
    hindiExplanation = "मकार के बाद मकारपरक हकार होने पर विकल्प से मकार रहता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 3,
    optional = true,
    kramaValue = 830026,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
    blocks = setOf("8.3.23"),
), DerivationSutra {
    override val advancesTripadiFrontier = false
    override fun matches(context: DerivationState) = haClusterBoundary(context, Vyanjana.MA) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (left, right) = requireNotNull(haClusterBoundary(context, Vyanjana.MA))
        return DerivationChange(context.blockAtBoundary("8.3.23", left.id, right.id, sutra),
            "8.3.26 optionally retains final m before immediate h+m; decline leaves anusvara applicable.")
    }
}
