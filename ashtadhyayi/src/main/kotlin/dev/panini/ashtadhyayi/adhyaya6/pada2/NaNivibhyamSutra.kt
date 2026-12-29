package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.181 न निविभ्याम्: न्य॑न्तः, व्य॑न्तः (8.2.4) (Kāśikā).
 */
object NaNivibhyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.181",
    text = "न निविभ्याम्",
    hindiExplanation = "नि और वि से परे अन्त अन्तोदात्त नहीं होता; यण् होने पर स्वरित होता है।",
    type = SutraType.NISHEDHA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620181,
    role = SutraRole.Nishedha,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        (s.bahuvrihi || s.tatpurusha) && s.first in setOf("नि", "वि") && s.second == "अन्त"

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra, AccentType.SVARITA), "6.2.181: the first member keeps its accent, a svarita once its vowel is a semivowel (8.2.4) (${s.first} + ${s.second}).")
    }
}
