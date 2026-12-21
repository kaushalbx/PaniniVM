package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.99 पुरे प्राचाम्: ल॒ला॒टपु॑रम्, का॒ञ्चीपु॑रम्; but शि॒व॒पु॒रम् (Kāśikā). The sense is the speaker's to state.
 */
object PurePracamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.99",
    text = "पुरे प्राचाम्",
    hindiExplanation = "पूर्व के नगरों के नाम में पुर से पहले के पद का अन्त उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620099,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "पुर" && (SamasaSense.PRACAM_DESHA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.99: the first member is accented on its last vowel (${s.first} + ${s.second}).")
    }
}
