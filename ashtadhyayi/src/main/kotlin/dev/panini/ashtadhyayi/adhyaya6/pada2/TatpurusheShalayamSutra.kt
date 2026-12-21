package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.123 तत्पुरुषे शालायां नपुंसके: ब्रा॒ह्म॒ण॒शाल॑म्; but ब्रा॒ह्म॒ण॒शा॒ला (Kāśikā). The sense is the speaker's to state.
 */
object TatpurusheShalayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.123",
    text = "तत्पुरुषे शालायां नपुंसके",
    hindiExplanation = "नपुंसक तत्पुरुष में शाला आदि में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620123,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second in setOf("शाला", "शाल") && (SamasaSense.NAPUMSAKA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.123: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
