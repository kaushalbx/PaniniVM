package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.55 आम एकान्तरमामन्त्रितमनन्तिके: आम् पचसि देव॑दत्त३ (Kāśikā). */
object AmaEkantaramSutra : VakyaSvaraSutra("8.1.55", "आम एकान्तरमामन्त्रितमनन्तिके",
    "आम् से एक पद के अन्तर पर दूर वाले का सम्बोधन अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.word.kind == VakyaWordKind.AMANTRITA && it.says(VakyaSense.ANANTIKA) && it.before.getOrNull(it.before.lastIndex - 1)?.stem == "आम्"
}
