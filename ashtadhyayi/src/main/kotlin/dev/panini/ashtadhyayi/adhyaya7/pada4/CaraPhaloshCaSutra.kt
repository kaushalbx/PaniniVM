package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.87 चरफलोश्च: in यङ् and यङ्लुक् the abhyāsa of चर् and फल् takes नुक्: चञ्चूर्यते, पम्फुल्यते (Kāśikā).
 */
object CaraPhaloshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.87",
    text = "चरफलोश्च",
    hindiExplanation = "यङ् परे रहते चर् और फल् के अभ्यास को नुक् आगम होता है: चञ्चूर्यते, पम्फुल्यते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740087,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun site(context: DerivationState) = context.yangAbhyasa()?.takeIf { !context.yangAbhyasaShaped() && it.augmentSutra(context.isYangLuk) == "7.4.87" }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val site = requireNotNull(site(context))
        return DerivationChange(context.insertTermVarnas(site.abhyasa.id, 2, listOf(Ayogavaha.ANUSVARA), sutra), "7.4.87: in यङ्, the abhyāsa of चर् and फल् takes नुक्.")
    }
}
