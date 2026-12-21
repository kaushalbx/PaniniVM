package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.132 पुत्रः पुम्भ्यः: कौ॒न॒टि॒पुत्रः॑, दा॒म॒क॒पुत्रः॑; but गा॒र्गी॒पु॒त्रः (Kāśikā). The sense is the speaker's to state.
 */
object PutrahPumbhyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.132",
    text = "पुत्रः पुम्भ्यः",
    hindiExplanation = "पुरुष के नाम के बाद पुत्र आदि में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620132,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "पुत्र" && (SamasaSense.PUM_PURVA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.132: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
