package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.11 सदृशप्रतिरूपयोः सादृश्ये: पि॒तृस॑दृशः, मा॒तृस॑दृशः; but प॒र॒म॒स॒दृ॒शः (Kāśikā). The sense is the speaker's to state.
 */
object SadrshapratirupayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.11",
    text = "सदृशप्रतिरूपयोः सादृश्ये",
    hindiExplanation = "समानता के अर्थ में सदृश और प्रतिरूप से पहले का पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620011,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && (SamasaSense.SADRSHYA in s.senses) && s.second in setOf("सदृश", "प्रतिरूप")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.11: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
