package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.112 कर्णो वर्णलक्षणात्: शु॒क्ल॒कर्णः॑, दा॒त्रा॒कर्णः॑; but स्थू॒लक॑र्णः (Kāśikā). The sense is the speaker's to state.
 */
object KarnoVarnalakshanatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.112",
    text = "कर्णो वर्णलक्षणात्",
    hindiExplanation = "बहुव्रीहि में रंग या पहचान के चिह्न के बाद कर्ण आदि में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620112,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.second == "कर्ण" && ((SamasaSense.VARNA in s.senses) || (SamasaSense.LAKSHANA in s.senses))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.112: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
