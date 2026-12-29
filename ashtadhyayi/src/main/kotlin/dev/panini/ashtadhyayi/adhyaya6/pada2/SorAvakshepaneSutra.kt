package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.195 सोरवक्षेपणे: सु॒प्र॒त्य॒व॒सि॒तः; but सुतृ॑णेषु (Kāśikā).
 */
object SorAvakshepaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.195",
    text = "सोरवक्षेपणे",
    hindiExplanation = "निन्दा के अर्थ में तत्पुरुष में सु से परे उत्तरपद अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620195,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first == "सु" && SamasaSense.KSHEPA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.195: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
