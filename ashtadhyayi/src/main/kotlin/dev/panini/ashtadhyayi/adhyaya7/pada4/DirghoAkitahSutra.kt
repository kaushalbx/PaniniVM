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
 * 7.4.83 दीर्घोऽकितः: in यङ्, an abhyāsa that takes no kit augment (नुक्, नीक्) lengthens its अ: पापच्यते, पास्पर्ध्यते, बाभाम्यते
 */
object DirghoAkitahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.83",
    text = "दीर्घोऽकितः",
    hindiExplanation = "यङ् परे रहते, जहाँ अभ्यास को कित् आगम (नुक्, नीक्) न हुआ हो, वहाँ उसके अकार को दीर्घ होता है, जैसे पापच्यते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740083,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun site(context: DerivationState) = context.yangAbhyasa()?.takeIf { !context.yangAbhyasaShaped() && (it.augmentSutra(context.isYangLuk) == null || context.pata()) }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val site = requireNotNull(site(context))
        return DerivationChange(context.replaceTermVarna(site.abhyasa.id, 1, listOf(Svara.AA), sutra), "7.4.83: in यङ्, an abhyāsa that takes no kit augment (नुक्, नीक्) lengthens its अ.")
    }
}
