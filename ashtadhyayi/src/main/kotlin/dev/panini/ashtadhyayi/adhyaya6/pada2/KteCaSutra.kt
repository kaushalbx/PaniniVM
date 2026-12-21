package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.45 क्ते च: गोहि॑तम्, अश्व॑रक्षितम् (Kāśikā). The sense is the speaker's to state.
 */
object KteCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.45",
    text = "क्ते च",
    hindiExplanation = "क्तान्त से पहले भी चतुर्थ्यन्त पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620045,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.purvapada == "CATURTHI" && (SamasaSense.KTANTA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.45: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
