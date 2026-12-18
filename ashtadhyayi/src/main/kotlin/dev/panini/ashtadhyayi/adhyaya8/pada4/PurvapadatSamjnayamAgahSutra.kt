package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.3 पूर्वपदात्संज्ञायामगः: in a name, a र्/ष् of the prior member makes the न् of the later one ण्, unless the
 * prior member ends in ग्. Kāśikā: द्रुणसः, वार्ध्रीणसः, खरणसः; अगः: ऋगयनम्.
 */
object PurvapadatSamjnayamAgahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.3",
    text = "पूर्वपदात्संज्ञायामगः",
    hindiExplanation = "संज्ञा में गकारान्त से भिन्न पूर्वपद के र्/ष् से परे उत्तरपद के नकार को णकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840003,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState) = memberNatvaSite(state, DerivationalEnvironment.SAMJNA) { left, _ -> left.varnas.lastOrNull() != Vyanjana.GA }
    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState) = memberNatva(context, requireNotNull(site(context)), sutra, "in a name")
}
