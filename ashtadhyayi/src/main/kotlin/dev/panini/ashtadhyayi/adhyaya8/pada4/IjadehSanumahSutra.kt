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
 * 8.4.32 इजादेः सनुमः: after an upasarga's र्/ष्, the न of a kṛt affix after a root that begins with an इच् vowel, has नुम् and ends in a consonant becomes ण: प्रेङ्खणम्, प्रोम्भणम्.
 */
object IjadehSanumahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.32",
    text = "इजादेः सनुमः",
    hindiExplanation = "उपसर्ग में स्थित र्/ष् से परे, नुम् वाले इजादि हलन्त धातु से कृत्-प्रत्यय के न् को ण् होता है, जैसे प्रेङ्खणम्।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840032,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState) =
        AtkupvangnumvyavayePiSutra.eligible(context) && AtkupvangnumvyavayePiSutra.krtSutra(context) == number

    override fun apply(context: DerivationState): DerivationChange {
        val (term, index) = requireNotNull(AtkupvangnumvyavayePiSutra.targetNasal(context))
        return DerivationChange(context.replaceTermVarna(term.id, index, listOf(Vyanjana.NNA), sutra)
            .copy(stage = DerivationStage.FINAL), "8.4.32: the न of the kṛt affix becomes ण.")
    }
}
