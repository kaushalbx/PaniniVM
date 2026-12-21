package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.108 क्षेपे: कु॒ण्डोद॑रः, घ॒टोद॑रः (Kāśikā). The sense is the speaker's to state.
 */
object KshepeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.108",
    text = "क्षेपे",
    hindiExplanation = "निन्दा में भी उदर आदि से पहले के पद का अन्त उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620108,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && (SamasaSense.KSHEPA in s.senses) && s.second in setOf("उदर", "अश्व", "इषु") && s.first !in setOf("अ", "अन्", "नञ्", "सु")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.108: the first member is accented on its last vowel (${s.first} + ${s.second}).")
    }
}
