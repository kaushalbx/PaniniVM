package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.58 चादिषु च: देवदत्तः पच॑ति च खाद॑ति च (Kāśikā). */
object CadishuCaSutra : VakyaSvaraSutra("8.1.58", "चादिषु च",
    "च, वा, ह, अह, एव परे हों तो अगति से परे तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && !it.afterGati && it.next("च", "वा", "ह", "अह", "एव")
}
