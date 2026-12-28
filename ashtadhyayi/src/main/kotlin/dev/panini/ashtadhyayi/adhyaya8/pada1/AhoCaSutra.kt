package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.40 अहो च: अहो देवदत्तः पच॑ति शोभनम् (Kāśikā). */
object AhoCaSutra : VakyaSvaraSutra("8.1.40", "अहो च",
    "अहो से युक्त तिङन्त पूजा में अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.says(VakyaSense.PUJA) && it.yukta("अहो")
}
