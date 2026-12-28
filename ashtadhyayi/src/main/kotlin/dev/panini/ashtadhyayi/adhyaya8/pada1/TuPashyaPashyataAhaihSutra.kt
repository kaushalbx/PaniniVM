package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.39 तुपश्यपश्यताहैः पूजायाम्: माणवकस्तु भु॒ङ्क्ते शोभनम् (Kāśikā). */
object TuPashyaPashyataAhaihSutra : VakyaSvaraSutra("8.1.39", "तुपश्यपश्यताहैः पूजायाम्",
    "तु, पश्य, पश्यत, अह से युक्त तिङन्त पूजा में अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.says(VakyaSense.PUJA) && it.yukta("तु", "पश्य", "पश्यत", "अह")
}
