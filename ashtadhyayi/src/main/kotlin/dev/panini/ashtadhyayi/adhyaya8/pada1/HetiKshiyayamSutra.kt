package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.60 हेति क्षियायाम्: स्वयं ह रथेन याति॑, उपाध्यायं पदातिं ग॒म॒य॒ति॒ (Kāśikā). */
object HetiKshiyayamSutra : VakyaSvaraSutra("8.1.60", "हेति क्षियायाम्",
    "ह के योग में आचारभेद में पहला तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.firstVerb && it.says(VakyaSense.KSHIYA) && it.said("ह")
}
