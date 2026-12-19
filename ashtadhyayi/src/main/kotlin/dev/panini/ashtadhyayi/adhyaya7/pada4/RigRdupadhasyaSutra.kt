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
 * 7.4.90 रीगृदुपधस्य च: in यङ्, the abhyāsa of a root whose upadhā is ऋ takes रीक्: वरीवृत्यते, नरीनृत्यते, चरीकृष्यते.
 * रीक् is kit, so 7.4.83 does not lengthen the abhyāsa. In यङ्लुक् 7.4.91 gives रीक् along with रुक् and रिक्.
 */
object RigRdupadhasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.90",
    text = "रीगृदुपधस्य च",
    hindiExplanation = "यङ् परे रहते ऋकार उपधा वाले धातु के अभ्यास को रीक् आगम होता है, जैसे वरीवृत्यते, नरीनृत्यते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740090,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun site(context: DerivationState) = context.yangAbhyasa()?.takeIf { !context.yangAbhyasaShaped() && it.augmentSutra(context.isYangLuk) == "7.4.90" }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val site = requireNotNull(site(context))
        return DerivationChange(context.insertTermVarnas(site.abhyasa.id, 2, listOf(Vyanjana.RA, Svara.II), sutra), "7.4.90: in यङ्, the abhyāsa of a root whose upadhā is ऋ takes रीक्.")
    }
}
