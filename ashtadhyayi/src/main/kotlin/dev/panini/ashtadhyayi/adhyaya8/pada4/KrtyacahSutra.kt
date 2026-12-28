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
 * 8.4.29 कृत्यचः: after an upasarga's र्/ष्, the न of a kṛt affix that follows a vowel becomes ण: प्रयाणम्, प्रहीयमाणः, निर्वाण.
 */
object KrtyacahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.29",
    text = "कृत्यचः",
    hindiExplanation = "उपसर्ग में स्थित र्/ष् से परे, स्वर के बाद आने वाले कृत्-प्रत्यय के न् को ण् होता है, जैसे प्रयाणम्, प्रमाणम्।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840029,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState) =
        AtkupvangnumvyavayePiSutra.eligible(context) &&
        // 8.4.35 षात् पदान्तात्: not after the ष् of a pada: दुष्पान, निष्पान.
        context.terms.first().varnas.lastOrNull() != dev.panini.shiksha.Vyanjana.SSA && AtkupvangnumvyavayePiSutra.krtSutra(context) == number

    override fun apply(context: DerivationState): DerivationChange {
        val (term, index) = requireNotNull(AtkupvangnumvyavayePiSutra.targetNasal(context))
        return DerivationChange(context.replaceTermVarna(term.id, index, listOf(Vyanjana.NNA), sutra)
            .copy(stage = DerivationStage.FINAL), "8.4.29: the न of the kṛt affix becomes ण.")
    }
}
