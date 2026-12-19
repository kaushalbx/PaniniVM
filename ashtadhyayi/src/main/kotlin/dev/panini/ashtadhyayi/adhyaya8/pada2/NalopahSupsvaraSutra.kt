package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.2.2 नलोपः सुप्स्वरसंज्ञातुग्विधिषु कृति: the lopa of न् (8.2.7) counts as not done for rules about sup, accent, saṃjñā, and तुक् before a kṛt: राजभिः (no ऐस् for भिस्), वृत्रहभ्याम्.
 */
object NalopahSupsvaraSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.2",
    text = "नलोपः सुप्स्वरसंज्ञातुग्विधिषु कृति",
    hindiExplanation = "न् का लोप (8.2.7) सुप्-विधि, स्वर-विधि, संज्ञा-विधि और कृत् परे तुक्-विधि के लिए असिद्ध होता है, जैसे राजभिः (राज + भिस् में ऐस् नहीं होता)।",
    type = SutraType.PARIBHASHA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820002,
    role = SutraRole.Anuvrtti,
    action = SutraAction.PARIBHASHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "8.2.2 heading.")
}
