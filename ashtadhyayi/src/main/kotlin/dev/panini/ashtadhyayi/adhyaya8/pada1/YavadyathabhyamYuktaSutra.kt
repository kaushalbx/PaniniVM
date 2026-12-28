package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.36 यावद्यथाभ्याम्: यावद् भु॒ङ्क्ते, देवदत्तः पच॑ति यथा (Kāśikā). */
object YavadyathabhyamYuktaSutra : VakyaSvaraSutra("8.1.36", "यावद्यथाभ्याम्",
    "यावत् और यथा से युक्त तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.yukta("यावत्", "यथा")
}
