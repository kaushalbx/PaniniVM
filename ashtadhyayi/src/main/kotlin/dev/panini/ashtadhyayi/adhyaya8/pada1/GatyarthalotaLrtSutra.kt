package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.51 गत्यर्थलोटा लृण्न चेत्कारकं सर्वान्यत्: आगच्छ देवदत्त ग्राममोदनं भो॒क्ष्यसे॑ (Kāśikā). */
object GatyarthalotaLrtSutra : VakyaSvaraSutra("8.1.51", "गत्यर्थलोटा लृण्न चेत्कारकं सर्वान्यत्",
    "गत्यर्थक लोट् से युक्त लृडन्त अनुदात्त नहीं होता, यदि कारक सर्वथा अन्य न हो।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.word.lakara == Lakara.LRT && it.gatyarthaLot && !it.ehimanye
}
