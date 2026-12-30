package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.68 अस्तं च: the indeclinable अस्तम्, of what is seen no more: अस्तंगत्य सविता पुनरुदेति; but अस्तं कृत्वा काण्डं गतः. */
object AstamCaSutra : GatiSamjnaSutra("1.4.68", "अस्तं च",
    "अनुपलब्धि में अव्यय अस्तम् भी गति होता है।", holds = { it.word == "अस्तम्" && it.means(NipataSense.ANUPALABDHI) })
