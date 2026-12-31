package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.2.60 त्यदादिषु दृशोऽनालोचने कञ् च: तादृश्, यादृश्.
 *
 * Vārttika: `DrshehKsashCaVartika`.
 */
object TyadadishuDrshahSutra : KrtAffixSutra(
    "3.2.60", "त्यदादिषु दृशोऽनालोचने कञ् च",
    "त्यद् आदि उपपद रहते दृश् से कञ् और क्विँन् होते हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("कञ्", "क्विन्"),
) {
    override fun applies(it: KrtAsk) = it.up("त्यद्", "तद्", "यद्", "एतद्", "इदम्", "किम्", "समान", "अन्य") && it.root("दृश्")

    // 6.3.90 इदंकिमोरीश्की, 6.3.89 दृग्दृशवतुषु, 6.3.91 आ सर्वनाम्नः; समान and अन्य by the vārttika समानान्ययोश्चेति वक्तव्यम्.
    override fun upapadaForm(ask: KrtAsk): String? = when (val word = ask.upapada!!) {
        "इदम्" -> "ई"
        "किम्" -> "की"
        "समान" -> "स"
        "अन्य" -> "अन्या"
        else -> word.dropLast(2) + "ा"
    }
}
