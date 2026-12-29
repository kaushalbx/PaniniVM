package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.183 प्रादस्वाङ्गं संज्ञायाम्: प्र॒को॒ष्ठम्, प्र॒गृ॒हम्; but प्रह॑स्तम् (Kāśikā).
 */
object PradAsvangamSamjnayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.183",
    text = "प्रादस्वाङ्गं संज्ञायाम्",
    hindiExplanation = "संज्ञा में प्र से परे, स्वाङ्ग को छोड़कर, उत्तरपद अन्तोदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620183,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        (s.bahuvrihi || s.tatpurusha) && s.first == "प्र" && SamasaSense.SAMJNA in s.senses && !(SamasaSense.SVANGA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.183: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
