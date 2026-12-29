package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya7.pada1.stemBeforeSup
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.6 नृ च, with उभयथा from 6.4.5: before नाम् नृ may stay short: नृणाम् beside नॄणाम्.
 */
object NrCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.6",
    text = "नृ च",
    hindiExplanation = "नाम् परे नृ को विकल्प से दीर्घ होता है: नृणाम्, नॄणाम्।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640006,
    role = SutraRole.Nishedha,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, affix) = context.stemBeforeSup() ?: return false
        return stem.varnas.takeLast(2).lastOrNull() == Svara.R && stem.upadesha == "नृ" && affix.sourceSupAffix == SupAffix.AM_6 &&
            !context.isBlockedAtBoundary("6.4.3", stem.id, affix.id)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, affix) = requireNotNull(context.stemBeforeSup())
        return DerivationChange(context.blockAtBoundary("6.4.3", stem.id, affix.id, sutra), "6.4.6 keeps the vowel of ${stem.surface} short before नाम्.")
    }
}
