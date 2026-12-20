package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.198 आमन्त्रितस्य च: a vocative is accented on its first vowel: देव॑दत्त, देव॑दत्तौ (Kāśikā).
 */
object AmantritasyaCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.198",
    text = "आमन्त्रितस्य च",
    hindiExplanation = "सम्बोधन का आदि उदात्त होता है: देवदत्त।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610198,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.AMANTRITA in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.198 accents the word with ${step.name}.")
    }
}
