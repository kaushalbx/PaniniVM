package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.159 कर्षात्वतो घञोऽन्त उदात्तः: a घञ् word from कर्षति, or one that has आ, is accented on its last vowel: पा॒कः, त्या॒गः, क॒र्षः.
 * An apavāda of 6.1.197 (Kāśikā).
 */
object KarshatvatoGhanoSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.159",
    text = "कर्षात्वतो घञोऽन्त उदात्तः",
    hindiExplanation = "कर्ष तथा आकार वाले घञन्त शब्द का अन्त उदात्त होता है: पाकः, त्यागः।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610159,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.KARSHADI_GHAN in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.1.159 accents the word with ${step.name}.")
    }
}
