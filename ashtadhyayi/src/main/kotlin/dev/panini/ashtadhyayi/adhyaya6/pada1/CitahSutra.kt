package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.163 चितः: a word made with a चित् affix is accented at its end, base and affix taken together: भ॒ङ्गु॒रम् (Kāśikā), क॒र्ता with तृच्, शि॒श्यि॒रे with इरेच्.
 */
object CitahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.163",
    text = "चितः",
    hindiExplanation = "चित् प्रत्यय से बने शब्द का अन्त उदात्त होता है: कर्ता (तृच्), भङ्गुरम्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610163,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.CIT in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.1.163 accents the word with ${step.name}.")
    }
}
