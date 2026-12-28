package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.57 चनचिदिवगोत्रादितद्धिताम्रेडितेष्वगतेः: देवदत्तः पच॑ति चन, पच॑तिकल्पम्, पच॑तिपचति (Kāśikā). */
object CanacidivaGotradiSutra : VakyaSvaraSutra("8.1.57", "चनचिदिवगोत्रादितद्धिताम्रेडितेष्वगतेः",
    "चन, चित्, इव, गोत्रादि, तद्धित, आम्रेडित परे हों तो अगति से परे तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && !it.afterGati && it.next?.let { n -> n.stem in setOf("चन", "चित्", "इव") || n.kind == VakyaWordKind.TADDHITA || n.kind == VakyaWordKind.AMREDITA || it.gotradi(n) } == true
}
