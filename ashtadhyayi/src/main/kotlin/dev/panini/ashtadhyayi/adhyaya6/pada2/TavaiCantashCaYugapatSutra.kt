package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.51 तवै चान्तश्च युगपत्: the end of a word in तवै is udātta and the gati right before it keeps its own accent, both together: अन्वे॑त॒वै, परि॑स्तरित॒वै, अ॒भिच॑रित॒वै
 * (Kāśikā).
 */
object TavaiCantashCaYugapatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.51",
    text = "तवै चान्तश्च युगपत्",
    hindiExplanation = "तवै का अन्त और उससे ठीक पहले का गति एक साथ उदात्त होते हैं: अन्वेतवै, परिस्तरितवै।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620051,
    role = SutraRole.Apavada,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.GATI_TAVAI in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvaras(listOf(step.before, step.last), sutra), "6.2.51 accents the word with ${step.name}.")
    }
}
