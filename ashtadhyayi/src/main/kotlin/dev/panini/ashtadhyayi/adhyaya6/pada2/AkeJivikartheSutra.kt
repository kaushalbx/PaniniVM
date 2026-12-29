package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.73 अके जीविकार्थे: दन्त॑लेखकः, रम॑णीयकारकः; but इ॒क्षु॒भ॒क्षि॒का (Kāśikā).
 */
object AkeJivikartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.73",
    text = "अके जीविकार्थे",
    hindiExplanation = "जीविका बताने वाले समास में अक-प्रत्ययान्त से पहले का पद आद्युदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620073,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.AKANTA in s.senses && SamasaSense.JIVIKA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.73: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
