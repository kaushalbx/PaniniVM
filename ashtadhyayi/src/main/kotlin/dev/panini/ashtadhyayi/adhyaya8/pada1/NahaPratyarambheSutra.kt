package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.31 नह प्रत्यारम्भे: नह भो॒क्ष्यसे॑ (Kāśikā). */
object NahaPratyarambheSutra : VakyaSvaraSutra("8.1.31", "नह प्रत्यारम्भे",
    "नह से युक्त तिङन्त प्रत्यारम्भ में अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.says(VakyaSense.PRATYARAMBHA) && it.yukta("नह")
}
