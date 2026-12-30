package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.78 प्राध्वं बन्धने: प्राध्वम्, of making compliant by binding: प्राध्वंकृत्य; but प्राध्वं कृत्वा शकटं गतः. */
object PradhvamBandhaneSutra : GatiSamjnaSutra("1.4.78", "प्राध्वं बन्धने",
    "बन्धन हेतु अनुकूलता में प्राध्वम् गति होता है।", isKrOnly = true, holds = { it.word == "प्राध्वम्" && it.means(NipataSense.BANDHANA) })
