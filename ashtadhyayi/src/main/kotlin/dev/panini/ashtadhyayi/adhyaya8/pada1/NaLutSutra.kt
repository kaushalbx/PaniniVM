package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.29 न लुट्: श्वः क॒र्ता, मासेन क॒र्तारः॑ (Kāśikā). */
object NaLutSutra : VakyaSvaraSutra("8.1.29", "न लुट्",
    "लुडन्त तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.word.lakara == Lakara.LUT
}
