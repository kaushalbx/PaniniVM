package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.20 युष्मदस्मदोः षष्ठीचतुर्थीद्वितीयास्थयोर्वान्नावौ: ग्रामो वां॒ स्वम्, जनपदो नौ॒ स्वम् (Kāśikā). */
object YushmadasmadohShashthiSutra : VakyaSvaraSutra("8.1.20", "युष्मदस्मदोः षष्ठीचतुर्थीद्वितीयास्थयोर्वान्नावौ",
    "पद से परे युष्मद्-अस्मद् के द्विवचन को वाम्-नौ होते हैं।", VakyaKarya.ADESHA) {
    override fun applies(it: VakyaAsk): Boolean = it.inCase(Vacana.DVIVACANA, Vibhakti.SASTHI, Vibhakti.CHATURTHI, Vibhakti.DVITIYA)
    override fun adesha(it: VakyaAsk) = if (it.yushmad) "वाम्" else "नौ"
}
