package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.37 पूजायां नानन्तरम्: यावत् प॒च॒ति॒ शोभनम्; but यावद् देवदत्तः पच॑ति शोभनम् (Kāśikā). */
object PujayamNanantaramSutra : VakyaSvaraSutra("8.1.37", "पूजायां नानन्तरम्",
    "पूजा में यावत्-यथा से अव्यवहित तिङन्त अनुदात्त ही होता है।", VakyaKarya.NIGHATA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.says(VakyaSense.PUJA) && it.anantara("यावत्", "यथा")
}
