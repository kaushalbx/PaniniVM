package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.4.84 नीग्वञ्चुस्रंसुध्वंसुभ्रंसुकसपतपदस्कन्दाम्: in यङ्, the abhyāsa of वञ्च्, स्रंस्, ध्वंस्, भ्रंस्, कस्, पत्, पद् and स्कन्द् takes नीक्: वनीवच्यते, पनीपत्यते, चनीकस्यते
 */
object NikVancuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.84",
    text = "नीग्वञ्चुस्रंसुध्वंसुभ्रंसुकसपतपदस्कन्दाम्",
    hindiExplanation = "यङ् परे रहते वञ्च्, स्रंस्, ध्वंस्, भ्रंस्, कस्, पत्, पद् और स्कन्द् के अभ्यास को नीक् आगम होता है, जैसे पनीपत्यते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740084,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun site(context: DerivationState) = context.yangAbhyasa()?.takeIf { !context.yangAbhyasaShaped() && it.augmentSutra(context.isYangLuk) == "7.4.84" && !context.pata() }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val site = requireNotNull(site(context))
        return DerivationChange(context.insertTermVarnas(site.abhyasa.id, 2, listOf(Vyanjana.NA, Svara.II), sutra), "7.4.84: in यङ्, the abhyāsa of वञ्च्, स्रंस्, ध्वंस्, भ्रंस्, कस्, पत्, पद् and स्कन्द् takes नीक्.")
    }
}
