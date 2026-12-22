package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.42 ज्यश्च: before ल्यप् ज्या takes no samprasāraṇa: प्रज्याय, उपज्याय.
 */
object JyashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.42",
    text = "ज्यश्च",
    hindiExplanation = "ल्यप् परे ज्या को सम्प्रसारण नहीं होता: प्रज्याय।",
    type = SutraType.NISHEDHA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610042,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    fun forbids(context: DerivationState, root: DerivationTerm) = root.sourceDhatuId == "09.0034" && context.terms.any { it.matchesAffix(KrtAffix.LYAP) }

    /** It acts through the samprasāraṇa rules, which ask it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.42 forbids the samprasāraṇa.")
}
