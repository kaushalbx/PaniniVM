package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.53 विभाषितं सोपसर्गमनुत्तमम्: आगच्छ देवदत्त ग्रामं प्र॒वि॒श, प्रवि॑श (Kāśikā). */
object VibhashitamSopasargamSutra : VakyaSvaraSutra("8.1.53", "विभाषितं सोपसर्गमनुत्तमम्",
    "उत्तम पुरुष से भिन्न सोपसर्ग लोडन्त विकल्प से।", VakyaKarya.RAKSHA, optional = true) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.sopasargaLot && it.gatyarthaLot
}
