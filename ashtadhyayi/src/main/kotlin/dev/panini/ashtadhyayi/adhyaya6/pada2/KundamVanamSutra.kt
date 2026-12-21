package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.136 कुण्डं वनम्: द॒र्भ॒कुण्ड॑म्; but मृ॒त्कु॒ण्डम् (Kāśikā). The sense is the speaker's to state.
 */
object KundamVanamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.136",
    text = "कुण्डं वनम्",
    hindiExplanation = "वन के अर्थ में कुण्ड आदि में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620136,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "कुण्ड" && (SamasaSense.VANA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.136: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
