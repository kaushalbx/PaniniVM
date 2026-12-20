package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.185 तित् स्वरितम्: a तित् affix is svarita, on its last vowel (1.1.52): का॒र्य॑म्, चि॒की॒र्ष्य॑म् (Kāśikā), क॒र्त॒व्य॑म् with तव्यत्.
 */
object TitSvaritamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.185",
    text = "तित् स्वरितम्",
    hindiExplanation = "तित् प्रत्यय स्वरित होता है: कार्यम्, चिकीर्ष्यम्।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610185,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.TIT in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last, sutra, AccentType.SVARITA), "6.1.185 accents the word with ${step.name}.")
    }
}
