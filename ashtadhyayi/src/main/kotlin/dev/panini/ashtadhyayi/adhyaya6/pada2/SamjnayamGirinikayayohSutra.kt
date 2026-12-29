package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.94 संज्ञायां गिरिनिकाययोः: अ॒ञ्ज॒नागि॑रिः, मौ॒ण्डिनि॑कायः; but प॒र॒म॒गि॒रिः (Kāśikā).
 */
object SamjnayamGirinikayayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.94",
    text = "संज्ञायां गिरिनिकाययोः",
    hindiExplanation = "संज्ञा में गिरि और निकाय से पहले का पद अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620094,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.SAMJNA in s.senses && s.second in setOf("गिरि", "निकाय")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.94: the first member is accented at its end (${s.first} + ${s.second}).")
    }
}
