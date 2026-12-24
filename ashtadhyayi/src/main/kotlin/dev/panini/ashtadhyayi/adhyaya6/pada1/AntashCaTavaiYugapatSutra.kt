package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.200 अन्तश्च तवै युगपत्: a word in तवै (3.4.9, 3.4.14) is udātta on its first and its last vowel together: कर्त॒वै, हर्त॒वै (Kāśikā).
 */
object AntashCaTavaiYugapatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.200",
    text = "अन्तश्च तवै युगपत्",
    hindiExplanation = "तवै प्रत्ययान्त का आदि और अन्त एक साथ उदात्त होते हैं: कर्तवै।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610200,
    role = SutraRole.Apavada,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.TAVAI in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvaras(listOf(step.start, step.last), sutra), "6.1.200 accents the word with ${step.name}.")
    }
}
