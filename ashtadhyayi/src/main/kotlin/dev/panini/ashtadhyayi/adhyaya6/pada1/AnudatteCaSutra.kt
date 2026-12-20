package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.190 अनुदात्ते च: so too before a लसार्वधातुक that has no udātta: ददा॑ति, जहा॑ति, मिमी॑ते (Kāśikā).
 */
object AnudatteCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.190",
    text = "अनुदात्ते च",
    hindiExplanation = "जिस लसार्वधातुक में उदात्त न हो उसके परे भी अभ्यस्त का आदि उदात्त होता है: ददाति, मिमीते।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610190,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.ABHYASTA_ANUDATTA in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.190 accents the word with ${step.name}.")
    }
}
