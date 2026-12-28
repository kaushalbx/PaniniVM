package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.21 बहुवचनस्य वस्नसौ: ग्रामो वः॒ स्वम्, जनपदो नः॒ स्वम् (Kāśikā). */
object BahuvacanasyaVasnasauSutra : VakyaSvaraSutra("8.1.21", "बहुवचनस्य वस्नसौ",
    "पद से परे युष्मद्-अस्मद् के बहुवचन को वस्-नस् होते हैं।", VakyaKarya.ADESHA) {
    override fun applies(it: VakyaAsk): Boolean = it.inCase(Vacana.BAHUVACANA, Vibhakti.SASTHI, Vibhakti.CHATURTHI, Vibhakti.DVITIYA)
    override fun adesha(it: VakyaAsk) = if (it.yushmad) "वः" else "नः"
}
