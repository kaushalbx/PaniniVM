package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.174 उदात्तयणो हल्पूर्वात्: after a यण् that replaced an udātta vowel and has a consonant before it, a vowel-initial case
 * ending other than सर्वनामस्थान is udātta: कर्त्रा॑ with the udātta on आ (Kāśikā). The नदी half (कर्त्री) is not read here.
 */
object UdattayanoHalpurvatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.174",
    text = "उदात्तयणो हल्पूर्वात्",
    hindiExplanation = "हल् के बाद उदात्त के स्थान पर हुए यण् से परे अजादि असर्वनामस्थान विभक्ति उदात्त होती है, जैसे कर्त्रा।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610174,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun site(context: DerivationState) = context.context.svaraJunctions.firstOrNull { j -> sutra !in context.appliedSutras && j.kind == SvaraJunctionKind.YAN && j.left == AccentType.UDATTA && j.ajadiVibhakti }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(site(context)).vowelIndex
        return DerivationChange(context.reassignSvara(at, AccentType.UDATTA, sutra), "6.1.174 makes the case ending udātta after the udātta's यण्.")
    }
}
