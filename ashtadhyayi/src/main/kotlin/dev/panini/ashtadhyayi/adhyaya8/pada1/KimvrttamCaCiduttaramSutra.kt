package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.48 किंवृत्तं च चिदुत्तरम्: कश्चिद् भु॒ङ्क्ते, कतमश्चिद् भु॒ङ्क्ते (Kāśikā). */
object KimvrttamCaCiduttaramSutra : VakyaSvaraSutra("8.1.48", "किंवृत्तं च चिदुत्तरम्",
    "वाक्यादि किम् के रूप, चित् जिसके बाद हो, उससे युक्त तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.apurva("किम्", "कतर", "कतम") && it.before.getOrNull(1)?.stem == "चित्"
}
