package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.171 ऊडिदंपदाद्यप्पुंरैद्युभ्यः: आ॒भ्याम्, ए॒भिः; नि प॒दश्च॒तुरो॑ जहि; अ॒द्भिः; पुं॒सः; रा॒यः; दि॒वा (Kāśikā). The stems ऊठ् makes (प्रष्ठौह्) are left out, and of
 * पदादि those up to निश्.
 */
object UdidampadadyappumraidyubhyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.171",
    text = "ऊडिदंपदाद्यप्पुंरैद्युभ्यः",
    hindiExplanation = "ऊठ्, इदम्, पद् आदि, अप्, पुम्, रै और दिव् के बाद असर्वनामस्थान विभक्ति उदात्त होती है: अपः, दिवा।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610171,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.UDIDAM in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.first, sutra), "6.1.171 accents the word with ${step.name}.")
    }
}
