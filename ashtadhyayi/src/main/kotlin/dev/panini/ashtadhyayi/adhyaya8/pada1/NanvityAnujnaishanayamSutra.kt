package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.43 नन्वित्यनुज्ञैषणायाम्: ननु क॒रोमि॑ भोः (Kāśikā). */
object NanvityAnujnaishanayamSutra : VakyaSvaraSutra("8.1.43", "नन्वित्यनुज्ञैषणायाम्",
    "ननु से युक्त तिङन्त अनुज्ञा माँगने में अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.says(VakyaSense.ANUJNAISHANA) && it.yukta("ननु")
}
