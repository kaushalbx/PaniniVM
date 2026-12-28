package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.23 त्वामौ द्वितीयायाः: ग्रामस्त्वा॒ पश्यति, ग्रामो मा॒ पश्यति (Kāśikā). */
object TvamauDvitiyayahSutra : VakyaSvaraSutra("8.1.23", "त्वामौ द्वितीयायाः",
    "पद से परे युष्मद्-अस्मद् के द्वितीया एकवचन को त्वा-मा होते हैं।", VakyaKarya.ADESHA) {
    override fun applies(it: VakyaAsk): Boolean = it.inCase(Vacana.EKAVACANA, Vibhakti.DVITIYA)
    override fun adesha(it: VakyaAsk) = if (it.yushmad) "त्वा" else "मा"
}
