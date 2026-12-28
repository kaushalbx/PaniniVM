package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.42 पुरा च परीप्सायाम्: पुरा विद्योत॑ते विद्युत् (Kāśikā). */
object PuraCaParipsayamSutra : VakyaSvaraSutra("8.1.42", "पुरा च परीप्सायाम्",
    "पुरा से युक्त तिङन्त त्वरा में विकल्प से अनुदात्त नहीं होता।", VakyaKarya.RAKSHA, optional = true) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.says(VakyaSense.PARIPSA) && it.yukta("पुरा")
}
