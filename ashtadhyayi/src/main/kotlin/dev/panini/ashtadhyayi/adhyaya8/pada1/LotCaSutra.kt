package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.52 लोट् च: आगच्छ देवदत्त ग्रामं पश्य॑ (Kāśikā). */
object LotCaSutra : VakyaSvaraSutra("8.1.52", "लोट् च",
    "गत्यर्थक लोट् से युक्त लोडन्त भी अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.word.lakara == Lakara.LOT && it.gatyarthaLot && !it.sopasargaLot // 8.1.53 makes that optional
}
