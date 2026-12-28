package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.50 शेषे विभाषा: आहो देवदत्तः पच॑ति, प॒च॒ति॒ (Kāśikā). */
object SheseVibhashaAhoSutra : VakyaSvaraSutra("8.1.50", "शेषे विभाषा",
    "आहो, उताहो से व्यवहित तिङन्त विकल्प से अनुदात्त नहीं होता।", VakyaKarya.RAKSHA, optional = true) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.apurva("आहो", "उताहो") && !it.anantara("आहो", "उताहो")
}
