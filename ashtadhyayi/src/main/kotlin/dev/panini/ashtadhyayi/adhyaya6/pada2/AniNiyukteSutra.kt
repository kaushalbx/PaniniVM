package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.75 अणि नियुक्ते: छत्र॑धारः, कम॑ण्डलुग्राहः; but का॒ण्ड॒ला॒वः (Kāśikā).
 */
object AniNiyukteSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.75",
    text = "अणि नियुक्ते",
    hindiExplanation = "नियुक्त व्यक्ति के नाम में अण्-प्रत्ययान्त से पहले का पद आद्युदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620075,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.ANNANTA in s.senses && SamasaSense.NIYUKTA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.75: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
