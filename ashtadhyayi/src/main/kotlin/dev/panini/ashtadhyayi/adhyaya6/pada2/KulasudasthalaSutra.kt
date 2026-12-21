package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.129 कूलसूदस्थलकर्षाः संज्ञायाम्: दा॒क्षि॒कूल॑म्, दे॒व॒सूद॑म् (Kāśikā). The sense is the speaker's to state.
 */
object KulasudasthalaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.129",
    text = "कूलसूदस्थलकर्षाः संज्ञायाम्",
    hindiExplanation = "नाम होने पर कूल, सूद, स्थल और कर्ष आदि में उदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620129,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second in setOf("कूल", "सूद", "स्थल", "स्थली", "कर्ष") && (SamasaSense.SAMJNA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.129: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
