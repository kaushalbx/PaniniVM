package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.41 शेषे विभाषा: कटमहो क॒रि॒ष्यसि॑ (Kāśikā). */
object SheseVibhashaSutra : VakyaSvaraSutra("8.1.41", "शेषे विभाषा",
    "पूजा से अन्यत्र अहो से युक्त तिङन्त विकल्प से अनुदात्त नहीं होता।", VakyaKarya.RAKSHA, optional = true) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && !it.says(VakyaSense.PUJA) && it.yukta("अहो")
}
