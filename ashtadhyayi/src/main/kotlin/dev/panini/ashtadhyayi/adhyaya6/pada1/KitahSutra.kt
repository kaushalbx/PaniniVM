package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.165 कितः: ना॒डा॒य॒नः, चा॒रा॒य॒णः of 4.1.99 फक्; आ॒क्षि॒कः, शा॒ला॒कि॒कः of 4.4.1 ठक् (Kāśikā).
 */
object KitahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.165",
    text = "कितः",
    hindiExplanation = "कित् तद्धित का अन्त उदात्त होता है: नाडायनः।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610165,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.TADDHITA_KIT in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.1.165 accents the word with ${step.name}.")
    }
}
