package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.6 प्रतिबन्धि चिरकृच्छ्रयोः: गम॑नचिरम्, गम॑नकृच्छ्रम्; but मू॒त्र॒कृ॒च्छ्रम् (Kāśikā). The sense is the speaker's to state.
 */
object PratibandhiCirakrcchrayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.6",
    text = "प्रतिबन्धि चिरकृच्छ्रयोः",
    hindiExplanation = "चिर और कृच्छ्र से पहले का, बाधा बताने वाला पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620006,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && (SamasaSense.PRATIBANDHI in s.senses) && s.second in setOf("चिर", "कृच्छ्र")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.6: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
