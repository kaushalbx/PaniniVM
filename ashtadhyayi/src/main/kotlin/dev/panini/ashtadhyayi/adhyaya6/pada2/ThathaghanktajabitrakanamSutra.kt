package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.144 थाथघञ्क्ताजबित्रकाणाम्: after a gati, a kāraka or an upapada a word in घञ्, क्त, अच्, अप् and the rest is accented at its end: प्र॒भे॒दः,
 * प्र॒स॒वः, वि॒शु॒ष्कः (Kāśikā).
 */
object ThathaghanktajabitrakanamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.144",
    text = "थाथघञ्क्ताजबित्रकाणाम्",
    hindiExplanation = "गति आदि से परे घञ्, क्त, अच्, अप् आदि से बने उत्तरपद का अन्त उदात्त होता है: प्रभेदः।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620144,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.THATHADI in context.context.svaraStep?.marks.orEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.144 accents the word with ${step.name}.")
    }
}
