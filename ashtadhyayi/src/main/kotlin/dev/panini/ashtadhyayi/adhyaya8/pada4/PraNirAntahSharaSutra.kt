package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.5 प्रनिरन्तःशरेक्षुप्लक्षाम्रकार्ष्यखदिरपीयूक्षाभ्योऽसंज्ञायामपि: after these prior members the न् of वन
 * becomes ण्, even when the compound is not a name. Kāśikā: प्रवणम्, निर्वणम्, अन्तर्वणम्, शरवणम्, इक्षुवणम्,
 * प्लक्षवणम्, आम्रवणम्, कार्ष्यवणम्, खदिरवणम्, पीयूक्षावणम्.
 */
object PraNirAntahSharaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.5",
    text = "प्रनिरन्तःशरेक्षुप्लक्षाम्रकार्ष्यखदिरपीयूक्षाभ्योऽसंज्ञायामपि",
    hindiExplanation = "प्र, निर्, अन्तर्, शर, इक्षु, प्लक्ष, आम्र, कार्ष्य, खदिर, पीयूक्षा से परे वन के नकार को असंज्ञा में भी णकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840005,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private val members = setOf("प्र", "निर्", "निस्", "अन्तर्", "शर", "इक्षु", "प्लक्ष", "आम्र", "कार्ष्य", "खदिर", "पीयूक्षा")
    private fun target(state: DerivationState) = vanaBoundary(state) { it.upadesha in members }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = vanaNatva(context, requireNotNull(target(context)), sutra, "after a listed prior member")
}
