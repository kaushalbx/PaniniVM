package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.150 अनो भावकर्मवचनः: ओ॒द॒न॒भो॒ज॒नं सुखम्, रा॒ज॒भो॒ज॒नाः शालयः (Kāśikā).
 */
object AnoBhavakarmavacanahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.150",
    text = "अनो भावकर्मवचनः",
    hindiExplanation = "कारक से परे भाव या कर्म बताने वाला अन-प्रत्ययान्त अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620150,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.ANA_BHAVAKARMAN in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.150: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
