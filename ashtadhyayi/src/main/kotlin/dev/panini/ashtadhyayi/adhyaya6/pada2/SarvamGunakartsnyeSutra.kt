package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.93 सर्वं गुणकार्त्स्न्ये: स॒र्वश्वे॑तः, स॒र्वकृ॑ष्णः; but स॒र्व॒सौ॒व॒र्णः (Kāśikā). The sense is the speaker's to state.
 */
object SarvamGunakartsnyeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.93",
    text = "सर्वं गुणकार्त्स्न्ये",
    hindiExplanation = "गुण की पूर्णता बताने पर सर्व का अन्त उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620093,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first == "सर्व" && (SamasaSense.GUNA_KARTSNYA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.93: the first member is accented on its last vowel (${s.first} + ${s.second}).")
    }
}
