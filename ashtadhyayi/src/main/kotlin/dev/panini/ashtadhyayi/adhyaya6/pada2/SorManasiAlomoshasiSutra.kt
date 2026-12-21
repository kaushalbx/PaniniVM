package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.117 सोर्मनसी अलोमोषसी: सु॒कर्मा॑, सु॒धर्मा॑, सु॒यशाः॑; but सु॒लो॒मा (Kāśikā).
 */
object SorManasiAlomoshasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.117",
    text = "सोर्मनसी अलोमोषसी",
    hindiExplanation = "बहुव्रीहि में सु के बाद मन् और अस् पर समाप्त शब्द आदि में उदात्त होता है, लोमन् और उषस् को छोड़कर।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620117,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.first == "सु" && (s.second.endsWith("मन्") || s.second.endsWith("स्")) && s.second !in setOf("लोमन्", "उषस्")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.117: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
