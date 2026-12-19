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
 * 7.4.86 जपजभदहदशभञ्जपशां च: in यङ्, the abhyāsa of जप्, जभ्, दह्, दश्, भञ्ज् and पश् also takes नुक्: जञ्जप्यते, दन्दह्यते, दन्दश्यते, बम्भज्यते
 */
object JapajabhadahaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.86",
    text = "जपजभदहदशभञ्जपशां च",
    hindiExplanation = "यङ् परे रहते जप्, जभ्, दह्, दश्, भञ्ज् और पश् के अभ्यास को भी नुक् आगम होता है, जैसे जञ्जप्यते, दन्दह्यते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740086,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun site(context: DerivationState) = context.yangAbhyasa()?.takeIf { !context.yangAbhyasaShaped() && it.augmentSutra(context.isYangLuk) == "7.4.86" }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val site = requireNotNull(site(context))
        return DerivationChange(context.insertTermVarnas(site.abhyasa.id, 2, listOf(Ayogavaha.ANUSVARA), sutra), "7.4.86: in यङ्, the abhyāsa of जप्, जभ्, दह्, दश्, भञ्ज् and पश् also takes नुक्.")
    }
}
