package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.163 सङ्ख्यायाः स्तनः: द्वि॒स्त॒ना, च॒तुः॒स्त॒ना (Kāśikā).
 */
object SankhyayahStanahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.163",
    text = "सङ्ख्यायाः स्तनः",
    hindiExplanation = "बहुव्रीहि में संख्या के बाद स्तन अन्त में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620163,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.firstIsNumber && s.second in setOf("स्तन", "स्तना") && SamasaSense.CHANDASI !in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.163: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
