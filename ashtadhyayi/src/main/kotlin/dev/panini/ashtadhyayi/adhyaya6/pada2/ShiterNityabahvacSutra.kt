package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.138 शितेर्नित्याबह्वज्बहुव्रीहावभसत्: शि॒ति॒पादः॑, शि॒त्योष्ठः॑; but शिति॑ककुत् (Kāśikā).
 */
object ShiterNityabahvacSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.138",
    text = "शितेर्नित्याबह्वज्बहुव्रीहावभसत्",
    hindiExplanation = "बहुव्रीहि में शिति से परे भसद् से भिन्न, सदा दो तक स्वर वाला उत्तरपद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620138,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.first == "शिति" && s.secondVowels <= 2 && s.second !in setOf("भसद्", "ककुद्") && s.secondAccents.isNotEmpty()

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.secondAccents.first(), sutra), "6.2.138: the second member keeps its accent (${s.first} + ${s.second}).")
    }
}
