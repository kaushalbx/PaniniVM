package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.217 उपोत्तमं रिति: a word in a रित् affix is accented on its last vowel but one: क॒र॒णीय॑म्, ह॒र॒णीय॑म् (Kāśikā).
 */
object UpottamamRitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.217",
    text = "उपोत्तमं रिति",
    hindiExplanation = "रित् प्रत्ययान्त शब्द का उपोत्तम उदात्त होता है: करणीयम्।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610217,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.RIT in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last - 1, sutra), "6.1.217 accents the word with ${step.name}.")
    }
}
