package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.77 संज्ञायां च: तन्तु॑वायो नाम कृमिः, वाल॑वायो नाम पर्वतः; but र॒थ॒का॒रः (Kāśikā).
 */
object SamjnayamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.77",
    text = "संज्ञायां च",
    hindiExplanation = "संज्ञा में भी अण्-प्रत्ययान्त से पहले का पद आद्युदात्त होता है, कृ से बने को छोड़कर।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620077,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.ANNANTA in s.senses && SamasaSense.SAMJNA in s.senses && s.second != "कार"

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.77: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
