package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.49 गतिरनन्तरः: the gati right before a क्त word that names the object keeps its own accent: प्रकृ॑तः, प्रहृ॑तः (Kāśikā). The upasargas are accented
 * on their first vowel, अभि on its last (उपसर्गाश्चाभिवर्जम्, Phiṭsūtra).
 */
object GatirAnantarahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.49",
    text = "गतिरनन्तरः",
    hindiExplanation = "कर्मवाची क्तान्त से ठीक पहले का गति अपना स्वर रखता है: प्रकृतः।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620049,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.GATI_KTA in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.49 accents the word with ${step.name}.")
    }
}
