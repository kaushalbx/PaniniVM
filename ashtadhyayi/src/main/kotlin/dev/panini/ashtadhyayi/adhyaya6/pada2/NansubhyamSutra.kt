package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.172 नञ्सुभ्याम्: a bahuvrīhi that begins with नञ् or सु is accented at its end: अ॒य॒वः, सु॒व्री॒हिः (Kāśikā).
 */
object NansubhyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.172",
    text = "नञ्सुभ्याम्",
    hindiExplanation = "नञ् और सु से परे बहुव्रीहि का अन्त उदात्त होता है: अयवः, सुव्रीहिः।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620172,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.NAN_SU_BAHUVRIHI in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.172 accents the word with ${step.name}.")
    }
}
