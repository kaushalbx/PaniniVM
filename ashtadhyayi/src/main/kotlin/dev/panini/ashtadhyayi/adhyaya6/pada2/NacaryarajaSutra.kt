package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.133 नाचार्यराजर्त्विक्संयुक्तज्ञात्याख्येभ्यः: आ॒चा॒र्य॒पु॒त्रः, रा॒ज॒पु॒त्रः (Kāśikā). The sense is the speaker's to state.
 */
object NacaryarajaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.133",
    text = "नाचार्यराजर्त्विक्संयुक्तज्ञात्याख्येभ्यः",
    hindiExplanation = "आचार्य, राजा, ऋत्विज्, ससुराल के और अपने संबंधियों के नाम के बाद वह नियम नहीं लगता।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620133,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "पुत्र" && (SamasaSense.PUM_PURVA in s.senses) && (SamasaSense.ACARYADI in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.133: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
