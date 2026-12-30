package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.71 तिरोऽन्तर्धौ: तिरस् of hiding: तिरोभूय; but तिरो भूत्वा स्थितः, he stood aslant. */
object TiroAntardhauSutra : GatiSamjnaSutra("1.4.71", "तिरोऽन्तर्धौ",
    "अन्तर्धान में तिरस् गति होता है।", holds = { it.word == "तिरस्" && it.means(NipataSense.ANTARDHI) && !it.withKr })
