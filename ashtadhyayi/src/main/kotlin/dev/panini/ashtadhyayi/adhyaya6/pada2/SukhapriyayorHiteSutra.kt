package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.15 सुखप्रिययोर्हिते: गम॑नसुखम्, वच॑नप्रियम्; but प॒र॒म॒सु॒खम् (Kāśikā). The sense is the speaker's to state.
 */
object SukhapriyayorHiteSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.15",
    text = "सुखप्रिययोर्हिते",
    hindiExplanation = "हितकर के अर्थ में सुख और प्रिय से पहले का पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620015,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && (SamasaSense.HITA in s.senses) && s.second in setOf("सुख", "प्रिय")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.15: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
