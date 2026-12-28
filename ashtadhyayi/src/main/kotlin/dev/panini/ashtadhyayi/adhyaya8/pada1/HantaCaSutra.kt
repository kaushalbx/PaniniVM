package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.54 हन्त च: हन्त प्र॒वि॒श, प्रवि॑श (Kāśikā). */
object HantaCaSutra : VakyaSvaraSutra("8.1.54", "हन्त च",
    "हन्त से युक्त सोपसर्ग लोडन्त विकल्प से।", VakyaKarya.RAKSHA, optional = true) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.sopasargaLot && it.yukta("हन्त")
}
