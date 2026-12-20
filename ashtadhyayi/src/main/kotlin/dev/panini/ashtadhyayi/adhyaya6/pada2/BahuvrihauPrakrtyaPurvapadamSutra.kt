package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.1 बहुव्रीहौ प्रकृत्या पूर्वपदम्: in a bahuvrīhi the first member keeps its own accent: ब्र॒ह्म॒चा॒रिप॑रिस्कन्दः, यूप॑वलजः; an apavāda of 6.1.223
 * (Kāśikā). The step's [SvaraStep.before] is that member's accented vowel.
 */
object BahuvrihauPrakrtyaPurvapadamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.1",
    text = "बहुव्रीहौ प्रकृत्या पूर्वपदम्",
    hindiExplanation = "बहुव्रीहि में पूर्वपद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620001,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.BAHUVRIHI in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.1 accents the word with ${step.name}.")
    }
}
