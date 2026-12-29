package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.74 प्राचां क्रीडायाम्: उद्दा॑लकपुष्पभञ्जिका, शाल॑भञ्जिका (Kāśikā).
 */
object PracamKridayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.74",
    text = "प्राचां क्रीडायाम्",
    hindiExplanation = "पूर्वदेश के खेल के नाम में अक-प्रत्ययान्त से पहले का पद आद्युदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620074,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.AKANTA in s.senses && SamasaSense.PRACAM_KRIDA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.74: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
