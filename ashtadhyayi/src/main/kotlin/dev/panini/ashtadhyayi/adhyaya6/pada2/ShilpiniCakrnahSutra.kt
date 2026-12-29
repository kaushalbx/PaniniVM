package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.76 शिल्पिनि चाकृञः: तन्तु॑वायः, तुन्न॑वायः; but कु॒म्भ॒का॒रः (Kāśikā).
 */
object ShilpiniCakrnahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.76",
    text = "शिल्पिनि चाकृञः",
    hindiExplanation = "शिल्पी के नाम में अण्-प्रत्ययान्त से पहले का पद आद्युदात्त होता है, कृ से बने को छोड़कर।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620076,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.ANNANTA in s.senses && SamasaSense.SHILPI in s.senses && s.second != "कार"

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.76: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
