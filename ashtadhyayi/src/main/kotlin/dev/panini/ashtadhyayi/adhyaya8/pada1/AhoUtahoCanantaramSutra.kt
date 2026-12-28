package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.49 आहो उताहो चानन्तरम्: उताहो भु॒ङ्क्ते (Kāśikā). */
object AhoUtahoCanantaramSutra : VakyaSvaraSutra("8.1.49", "आहो उताहो चानन्तरम्",
    "वाक्यादि आहो, उताहो से अव्यवहित तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.apurva("आहो", "उताहो") && it.anantara("आहो", "उताहो")
}
