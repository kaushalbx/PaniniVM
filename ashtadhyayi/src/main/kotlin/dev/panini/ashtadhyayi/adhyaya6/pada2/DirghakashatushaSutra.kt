package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.82 दीर्घकाशतुषभ्राष्ट्रवटं जे: कुटी॑जः, शमी॑जः, काश॑जः (Kāśikā).
 */
object DirghakashatushaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.82",
    text = "दीर्घकाशतुषभ्राष्ट्रवटं जे",
    hindiExplanation = "ज से पहले दीर्घान्त पद और काश, तुष, भ्राष्ट्र, वट आदि में उदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620082,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "ज" && (s.firstEndsLong || s.first in setOf("काश", "तुष", "भ्राष्ट्र", "वट"))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(0, sutra), "6.2.82: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
