package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.33 अङ्गाप्रातिलोम्ये: अङ्ग पच॑; but अङ्ग कू॒ज३ वृषल (Kāśikā). */
object AngaApratilomyeSutra : VakyaSvaraSutra("8.1.33", "अङ्गाप्रातिलोम्ये",
    "अङ्ग से युक्त तिङन्त अप्रातिलोम्य में अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && !it.says(VakyaSense.PRATILOMYA) && it.yukta("अङ्ग")
}
