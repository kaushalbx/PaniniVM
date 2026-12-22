package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.41 ल्यपि च: before ल्यप् वेञ् takes no samprasāraṇa: प्रवाय, उपवाय.
 */
object LyapiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.41",
    text = "ल्यपि च",
    hindiExplanation = "ल्यप् परे वेञ् को सम्प्रसारण नहीं होता: प्रवाय।",
    type = SutraType.NISHEDHA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610041,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    fun forbids(context: DerivationState, root: DerivationTerm) = root.sourceDhatuId == "01.1161" && context.terms.any { it.matchesAffix(KrtAffix.LYAP) }

    /** It acts through the samprasāraṇa rules, which ask it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.41 forbids the samprasāraṇa.")
}
