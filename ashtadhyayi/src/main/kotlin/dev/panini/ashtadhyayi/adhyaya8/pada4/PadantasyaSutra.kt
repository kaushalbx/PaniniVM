package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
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
 * 8.4.37 पदान्तस्य: a pada-final न stays: रामान्, वृक्षान्, अग्नीन्.
 */
object PadantasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.37",
    text = "पदान्तस्य",
    hindiExplanation = "पद के अन्त में आने वाले न् को ण् नहीं होता, जैसे रामान्, वृक्षान्।",
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840037,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState) = AtkupvangnumvyavayePiSutra.targetNasal(context)?.takeIf { (term, _) ->
        number !in term.establishedBySutras && AtkupvangnumvyavayePiSutra.reachable(context) &&
            AtkupvangnumvyavayePiSutra.forbiddenBy(context) == number
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (term, index) = requireNotNull(site(context))
        return DerivationChange(context.retainTermVarna(term.id, index, Vyanjana.NA, sutra), "8.4.37: the न stays.")
    }
}
