package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya7.pada1.stemBeforeSup
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.4 न तिसृचतसृ: before नाम् तिसृ and चतसृ (7.2.99) are not lengthened by 6.4.3: तिसृणाम्, चतसृणाम्.
 */
object NaTisrcatasrSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.4",
    text = "न तिसृचतसृ",
    hindiExplanation = "नाम् परे तिसृ और चतसृ को दीर्घ नहीं होता: तिसृणाम्, चतसृणाम्।",
    type = SutraType.NISHEDHA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640004,
    role = SutraRole.Nishedha,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, affix) = context.stemBeforeSup() ?: return false
        return listOf("तिसृ", "चतसृ").any { it.toVarnas().let { v -> stem.varnas.takeLast(v.size) == v } } && affix.sourceSupAffix == SupAffix.AM_6 &&
            !context.isBlockedAtBoundary("6.4.3", stem.id, affix.id)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, affix) = requireNotNull(context.stemBeforeSup())
        return DerivationChange(context.blockAtBoundary("6.4.3", stem.id, affix.id, sutra), "6.4.4 keeps the vowel of ${stem.surface} short before नाम्.")
    }
}
