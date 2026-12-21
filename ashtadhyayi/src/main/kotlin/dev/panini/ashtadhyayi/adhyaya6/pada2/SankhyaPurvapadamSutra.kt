package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.35 सङ्ख्या: एका॑दश, द्वाद॑श (Kāśikā).
 */
object SankhyaPurvapadamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.35",
    text = "सङ्ख्या",
    hindiExplanation = "द्वन्द्व में संख्यावाची पूर्वपद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620035,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.dvandva && s.firstIsNumber

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.35: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
