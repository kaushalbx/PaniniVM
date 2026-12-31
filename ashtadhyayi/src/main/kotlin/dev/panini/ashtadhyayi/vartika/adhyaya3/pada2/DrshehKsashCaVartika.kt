package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.60: तादृक्ष, सदृक्ष, कीदृक्ष. */
object DrshehKsashCaVartika : KrtAffixSutra(
    "vartika:3.2.60:drsheh-ksash-ca", "दृशेः क्सश्च वक्तव्यः",
    "त्यद् आदि उपपद रहते दृश् से क्स होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क्स"),
) {
    override fun applies(it: KrtAsk) = it.up("त्यद्", "तद्", "यद्", "एतद्", "इदम्", "किम्", "समान", "अन्य") && it.root("दृश्")

    /** दृक्षे चेति वक्तव्यम् (on 6.3.89, 6.3.90 and 6.3.91): the word before changes as it does in तादृश. */
    override fun upapadaForm(ask: KrtAsk): String? = dev.panini.ashtadhyayi.adhyaya3.pada2.TyadadishuDrshahSutra.upapadaForm(ask)
}
