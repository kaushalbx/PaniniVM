package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.100 नक्षत्राद्वा: in a name, after the name of a nakṣatra, a स् followed by ए optionally becomes ष्: रोहिणिषेणः / रोहिणिसेनः, भरणिषेणः.
 */
internal object NakshatradvaSutra : ShatvaSutra("8.3.100", "नक्षत्राद्वा",
    "संज्ञा में नक्षत्र के नाम के बाद, सकार के बाद एकार हो तो, सकार को विकल्प से षकार होता है, जैसे रोहिणिषेणः, रोहिणिसेनः।", 830100, vibhasha = true) {
    override fun site(state: DerivationState): SaSite? =
        if (DerivationalEnvironment.SAMJNA !in state.context.environments) null
        else state.padadiSa({ inKuNimitta(it) && isNakshatra(it) }, startsWithAny("से"))

    internal fun isNakshatra(term: DerivationTerm) = term.upadesha in nakshatras || term.surface in nakshatras

    /** The nakṣatras whose name ends in इण्, with the short final of 6.3.63 too (रोहिणिषेणः). */
    private val nakshatras = setOf("अश्विनी", "अश्विनि", "भरणी", "भरणि", "रोहिणी", "रोहिणि", "पुनर्वसु", "फल्गुनी",
        "फल्गुनि", "स्वाति", "रेवती", "रेवति", "मृगशिरस्", "मृगशिरः")
}
