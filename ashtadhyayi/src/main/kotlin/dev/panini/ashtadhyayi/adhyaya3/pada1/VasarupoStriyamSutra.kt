package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.94 वाऽसरूपोऽस्त्रियाम्: in this section a special affix of another shape than the general one keeps it away only at will: विक्षिप beside
 * विक्षेपक, विक्षेप्तृ. Shapes are compared without the its (क and अण् are the same: गोद, never गोदाय), and the affixes of 3.3.94 on are left out.
 */
object VasarupoStriyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.94", text = "वाऽसरूपोऽस्त्रियाम्",
    hindiExplanation = "धातु के अधिकार में असमान रूप वाला अपवाद प्रत्यय उत्सर्ग को विकल्प से बाधता है, स्त्री-अधिकार को छोड़कर।",
    type = SutraType.PARIBHASHA, chapter = 3, pada = 1, optional = true, kramaValue = 310094,
    role = SutraRole.Paribhasha(), action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val shapes = mapOf("अण्" to "अ", "क" to "अ", "अच्" to "अ", "ट" to "अ", "टक्" to "अ", "ड" to "अ", "खच्" to "अ", "खश्" to "अ", "श" to "अ", "ण" to "अ",
        "घञ्" to "अ", "अप्" to "अ", "घ" to "अ", "खल्" to "अ", "कञ्" to "अ", "ण्वुल्" to "वु", "वुन्" to "वु", "वुञ्" to "वु", "ष्वुन्" to "वु",
        "ल्युट्" to "यु", "युच्" to "यु", "ण्युट्" to "यु", "ल्यु" to "यु", "यत्" to "य", "ण्यत्" to "य", "क्यप्" to "य", "तृन्" to "तृ", "तृच्" to "तृ",
        "णिनिँ" to "इन्", "इनि" to "इन्", "घिनुँण्" to "इन्")

    /** Whether [general] stands beside what [special] gives. */
    fun leaves(general: String, special: KrtAffixSutra, meaning: DerivationalMeaning): Boolean =
        meaning != DerivationalMeaning.STRI_BHAVA && special.affixes.none { (shapes[it] ?: it) == (shapes[general] ?: general) }

    /** It is asked while the affix is chosen. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "3.1.94 leaves the general affix beside the special one.")
}
