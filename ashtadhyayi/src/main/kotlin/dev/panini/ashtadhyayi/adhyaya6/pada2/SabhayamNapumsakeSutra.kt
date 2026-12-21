package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.98 सभायां नपुंसके: गो॒पा॒लस॑भम्, स्त्रीस॑भम्; but रा॒ज॒स॒भा (Kāśikā). The sense is the speaker's to state.
 */
object SabhayamNapumsakeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.98",
    text = "सभायां नपुंसके",
    hindiExplanation = "नपुंसक समास में सभा से पहले के पद का अन्त उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620098,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second in setOf("सभा", "सभ") && (SamasaSense.NAPUMSAKA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.98: the first member is accented on its last vowel (${s.first} + ${s.second}).")
    }
}
