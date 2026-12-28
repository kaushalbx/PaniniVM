package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.34 हि च: स हि पच॑ (Kāśikā). */
object HiCaSutra : VakyaSvaraSutra("8.1.34", "हि च",
    "हि से युक्त तिङन्त अप्रातिलोम्य में अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && !it.says(VakyaSense.PRATILOMYA) && it.yukta("हि")
}
