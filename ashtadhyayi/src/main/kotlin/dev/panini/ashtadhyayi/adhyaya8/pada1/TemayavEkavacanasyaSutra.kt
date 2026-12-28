package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.22 तेमयावेकवचनस्य: ग्रामस्ते॒ स्वम्, ग्रामो मे॒ दीयते (Kāśikā). */
object TemayavEkavacanasyaSutra : VakyaSvaraSutra("8.1.22", "तेमयावेकवचनस्य",
    "पद से परे युष्मद्-अस्मद् के षष्ठी-चतुर्थी एकवचन को ते-मे होते हैं।", VakyaKarya.ADESHA) {
    override fun applies(it: VakyaAsk): Boolean = it.inCase(Vacana.EKAVACANA, Vibhakti.SASTHI, Vibhakti.CHATURTHI)
    override fun adesha(it: VakyaAsk) = if (it.yushmad) "ते" else "मे"
}
