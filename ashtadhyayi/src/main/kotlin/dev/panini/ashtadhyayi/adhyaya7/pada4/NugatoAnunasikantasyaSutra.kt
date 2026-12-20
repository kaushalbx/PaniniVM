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
 * 7.4.85 नुगतोऽनुनासिकान्तस्य: in यङ्, the अ-final abhyāsa of a root ending in a nasal takes नुक्, which stands for the anusvāra (Kāśikā): तन्तन्यते, जङ्गम्यते, यंयम्यते.
 * पदान्तवच्चेति वक्तव्यम् (vārttika): the anusvāra counts as pada-final, so its parasavarṇa is the option of 8.4.59: यंयम्यते or यय्ँयम्यते.
 */
object NugatoAnunasikantasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.85",
    text = "नुगतोऽनुनासिकान्तस्य",
    hindiExplanation = "यङ् परे रहते, नासिक्य वर्ण पर समाप्त होने वाले धातु के अकारान्त अभ्यास को नुक् (अनुस्वार) आगम होता है, जैसे यंयम्यते, जङ्गम्यते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740085,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun site(context: DerivationState) = context.yangAbhyasa()?.takeIf { !context.yangAbhyasaShaped() && it.augmentSutra(context.isYangLuk) == "7.4.85" }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val site = requireNotNull(site(context))
        return DerivationChange(context.insertTermVarnas(site.abhyasa.id, 2, listOf(Ayogavaha.ANUSVARA), sutra), "7.4.85: in यङ्, the अ-final abhyāsa of a root ending in a nasal takes नुक्, which stands for the anusvāra (Kāśikā).")
    }
}
