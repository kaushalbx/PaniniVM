package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.114 कण्ठपृष्ठग्रीवाजङ्घं च: नी॒ल॒कण्ठः॑, द॒श॒ग्रीवः॑, गो॒पृष्ठः॑ (Kāśikā). The sense is the speaker's to state.
 */
object KanthaprshthagrivaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.114",
    text = "कण्ठपृष्ठग्रीवाजङ्घं च",
    hindiExplanation = "नाम और उपमा में कण्ठ, पृष्ठ, ग्रीवा और जङ्घा आदि में उदात्त होते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620114,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.second in setOf("कण्ठ", "पृष्ठ", "ग्रीवा", "जङ्घा") && ((SamasaSense.SAMJNA in s.senses) || (SamasaSense.AUPAMYA in s.senses))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.114: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
