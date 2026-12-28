package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.32 सत्यं प्रश्ने: सत्यं भो॒क्ष्यसे॑? (Kāśikā). */
object SatyamPrashneSutra : VakyaSvaraSutra("8.1.32", "सत्यं प्रश्ने",
    "सत्यम् से युक्त तिङन्त प्रश्न में अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.says(VakyaSense.PRASHNA) && it.yukta("सत्यम्")
}
