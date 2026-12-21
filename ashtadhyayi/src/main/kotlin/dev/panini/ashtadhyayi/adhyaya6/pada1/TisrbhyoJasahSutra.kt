package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.166 तिसृभ्यो जसः: ति॒स्रस्ति॑ष्ठन्ति (Kāśikā). It sets aside the svarita of 8.2.4.
 */
object TisrbhyoJasahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.166",
    text = "तिसृभ्यो जसः",
    hindiExplanation = "तिसृ के बाद जस् का अन्त उदात्त होता है: तिस्रः।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610166,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.TISR_JAS in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.1.166 accents the word with ${step.name}.")
    }
}
