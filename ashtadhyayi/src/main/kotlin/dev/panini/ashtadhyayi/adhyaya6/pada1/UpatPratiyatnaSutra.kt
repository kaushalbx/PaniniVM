package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.1.139 उपात्प्रतियत्नवैकृतवाक्याध्याहारेषु: after उप, कृ takes सुट् when it means imparting a quality (प्रतियत्न),
 * an alteration (वैकृत) or supplying what a sentence leaves out (वाक्याध्याहार): उपस्कृता कन्या, उपस्कृतं ब्रूते.
 */
object UpatPratiyatnaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.139",
    text = "उपात्प्रतियत्नवैकृतवाक्याध्याहारेषु",
    hindiExplanation = "प्रतियत्न, वैकृत और वाक्याध्याहार अर्थों में उप से परे कृ धातु को सुट् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610139,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra {
    private val upasargas = setOf("उप")
    private val sense = DerivationalEnvironment.PRATIYATNA_VAIKRTA_VAKYADHYAHARA
    override fun matches(context: DerivationState) = sutSite(context, upasargas, sense) != null
    override fun apply(context: DerivationState) = addSut(context, requireNotNull(sutSite(context, upasargas, sense)), sutra)
}
