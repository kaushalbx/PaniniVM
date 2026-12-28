package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.4.67 नोदात्तस्वरितोदयमगार्ग्यकाश्यपगालवानाम्: an anudātta with an udātta or svarita after it does not become svarita: गार्ग्यस्तत्र, गार्ग्यः क्व. Gārgya, Kāśyapa and
 * Gālava hold otherwise. 8.4.66 asks [forbids].
 */
object NodattaSvaritodayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.67",
    text = "नोदात्तस्वरितोदयमगार्ग्यकाश्यपगालवानाम्",
    hindiExplanation = "उदात्त या स्वरित परे हो तो अनुदात्त को स्वरित नहीं होता।",
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840067,
    role = SutraRole.Nishedha,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.VARNA,
), DerivationSutra {
    internal fun forbids(next: AccentType?): Boolean = next == AccentType.UDATTA || next == AccentType.SVARITA

    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "8.4.67 keeps 8.4.66 from an anudātta before an udātta or svarita.")
}
