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
 * 8.4.39 क्षुभ्नादिषु च: the words of क्षुभ्नादि keep न: क्षुभ्नाति, विष्कभ्नाति, भुवन.
 */
object KshubhnadishuCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.39",
    text = "क्षुभ्नादिषु च",
    hindiExplanation = "क्षुभ्नादि गण के शब्दों में न् को ण् नहीं होता, जैसे क्षुभ्नाति, भुवन।",
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840039,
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
        return DerivationChange(context.retainTermVarna(term.id, index, Vyanjana.NA, sutra), "8.4.39: the न stays.")
    }
}
