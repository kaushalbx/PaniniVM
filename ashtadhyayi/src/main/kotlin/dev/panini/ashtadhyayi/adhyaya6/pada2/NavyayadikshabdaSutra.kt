package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.168 नाव्ययदिक्शब्दगोमहत्स्थूलमुष्टिपृथुवत्सेभ्यः: उ॒च्चैर्मु॑खः, गोमु॑खः, म॒हामु॑खः, स्थू॒लमु॑खः (Kāśikā). The sense is the speaker's to state.
 */
object NavyayadikshabdaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.168",
    text = "नाव्ययदिक्शब्दगोमहत्स्थूलमुष्टिपृथुवत्सेभ्यः",
    hindiExplanation = "अव्यय, दिशावाची शब्द, गो, महत्, स्थूल, मुष्टि, पृथु और वत्स के बाद मुख पर वह नियम नहीं लगता।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620168,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.second == "मुख" && (SamasaSense.SVANGA in s.senses) && (s.purvapada == "AVYAYA" || (SamasaSense.DIKSHABDA in s.senses) || s.first in setOf("गो", "महत्", "स्थूल", "मुष्टि", "पृथु", "वत्स"))

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.168: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
