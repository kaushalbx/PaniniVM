package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.44 किं क्रियाप्रश्नेऽनुपसर्गमप्रतिषिद्धम्: किं देवदत्तः पच॑ति, आहोस्विद् भु॒ङ्क्ते. Of the two views the Kāśikā gives, किम् here goes with every verb in doubt (Kāśikā). */
object KimKriyaprashneSutra : VakyaSvaraSutra("8.1.44", "किं क्रियाप्रश्नेऽनुपसर्गमप्रतिषिद्धम्",
    "क्रिया के प्रश्न में किम् से युक्त, उपसर्ग और निषेध से रहित तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.kriyaPrashna && it.said("किम्")
}
