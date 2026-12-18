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
 * 8.4.34 न भाभूपूकमिगमिप्यायीवेपाम्: after an upasarga, the न of a kṛt affix of भा, भू, पू, कम्, गम्, प्याय् and वेप् stays: प्रभानम्, प्रभवनम्, प्रगमनम्.
 */
object NaBhabhupuSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.34",
    text = "न भाभूपूकमिगमिप्यायीवेपाम्",
    hindiExplanation = "उपसर्ग के बाद भी भा, भू, पू, कम्, गम्, प्याय् और वेप् धातुओं से कृत्-प्रत्यय के न् को ण् नहीं होता, जैसे प्रभानम्, प्रभवनम्।",
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840034,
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
        return DerivationChange(context.retainTermVarna(term.id, index, Vyanjana.NA, sutra), "8.4.34: the न stays.")
    }
}
