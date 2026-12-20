package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.223 समासस्य: a compound is accented on its last vowel: रा॒ज॒पु॒रु॒षः, न॒दी॒घो॒षः (Kāśikā).
 */
object SamasasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.223",
    text = "समासस्य",
    hindiExplanation = "समास का अन्त उदात्त होता है: राजपुरुषः।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610223,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.SAMASA in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.1.223 accents the word with ${step.name}.")
    }
}
