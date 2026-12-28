package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.47 जात्वपूर्वम्: जातु भो॒क्ष्यसे॑; but कटं जातु क॒रि॒ष्य॒ति॒ (Kāśikā). */
object JatvApurvamSutra : VakyaSvaraSutra("8.1.47", "जात्वपूर्वम्",
    "वाक्यादि जातु से युक्त तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.apurva("जातु")
}
