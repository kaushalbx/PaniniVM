package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.113 संज्ञौपम्ययोश्च: म॒णि॒कर्णः॑, गो॒कर्णः॑ (Kāśikā). The sense is the speaker's to state.
 */
object SamjnaupamyayoshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.113",
    text = "संज्ञौपम्ययोश्च",
    hindiExplanation = "नाम और उपमा में भी कर्ण आदि में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620113,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.second == "कर्ण" && ((SamasaSense.SAMJNA in s.senses) || (SamasaSense.AUPAMYA in s.senses))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.113: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
