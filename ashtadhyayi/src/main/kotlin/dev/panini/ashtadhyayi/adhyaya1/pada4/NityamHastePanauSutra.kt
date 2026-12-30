package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.77 नित्यं हस्ते पाणावुपयमने: हस्ते and पाणौ always, of marrying: हस्तेकृत्य, पाणौकृत्य. */
object NityamHastePanauSutra : GatiSamjnaSutra("1.4.77", "नित्यं हस्ते पाणावुपयमने",
    "विवाह अर्थ में हस्ते और पाणौ नित्य गति होते हैं।", isKrOnly = true, holds = { it.word in setOf("हस्ते", "पाणौ") && it.means(NipataSense.UPAYAMANA) })
