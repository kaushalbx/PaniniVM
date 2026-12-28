package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.24 न चवाहाहैवयुक्ते: ग्रामस्तव च स्वम्, ग्रामो ममैव स्वम् (Kāśikā). */
object NaCavahahaivayukteSutra : VakyaSvaraSutra("8.1.24", "न चवाहाहैवयुक्ते",
    "च, वा, ह, अह, एव के योग में वाम्-नौ आदि नहीं होते।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.enclitic && it.next("च", "वा", "ह", "अह", "एव")
}
