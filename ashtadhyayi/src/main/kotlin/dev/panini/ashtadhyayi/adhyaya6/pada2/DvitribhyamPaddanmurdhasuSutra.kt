package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.197 द्वित्रिभ्यां पाद्दन्मूर्धसु बहुव्रीहौ: द्वि॒पात्, द्विपा॑त्; त्रि॒मू॒र्धा, त्रिमू॑र्धा (Kāśikā).
 */
object DvitribhyamPaddanmurdhasuSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.197",
    text = "द्वित्रिभ्यां पाद्दन्मूर्धसु बहुव्रीहौ",
    hindiExplanation = "बहुव्रीहि में द्वि और त्रि के बाद पाद्, दत् और मूर्धन् विकल्प से अन्त में उदात्त होते हैं।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620197,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.first in setOf("द्वि", "त्रि") && s.second in setOf("पाद्", "दत्", "मूर्धन्")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.197: the compound is accented at its end (${s.first} + ${s.second}).")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.197 is optional.", applied = false))
}
