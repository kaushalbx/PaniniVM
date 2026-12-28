package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.26 सपूर्वायाः प्रथमाया विभाषा: ग्रामे कम्बलस्ते स्वम्, ग्रामे कम्बलस्तव स्वम्; but कम्बलस्ते स्वम्, and not when the person has been spoken of (vārttika) (Kāśikā). */
object SapurvayahPrathamayaSutra : VakyaSvaraSutra("8.1.26", "सपूर्वायाः प्रथमाया विभाषा",
    "जिसके पूर्व पद हो ऐसे प्रथमान्त से परे वाम्-नौ आदि विकल्प से नहीं होते।", VakyaKarya.RAKSHA, optional = true) {
    override fun applies(it: VakyaAsk): Boolean = it.enclitic && it.previous?.vibhakti == Vibhakti.PRATHAMA && it.before.size > 1 && !it.says(VakyaSense.ANVADESHA)
}
