package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.70 अदोऽनुपदेशे: अदस् when one thinks it for oneself and does not tell another: अदःकृत्य; but अदः कृत्वा काण्डं गतः. */
object AdoAnupadesheSutra : GatiSamjnaSutra("1.4.70", "अदोऽनुपदेशे",
    "उपदेश से भिन्न में अदस् गति होता है।", holds = { it.word == "अदस्" && !it.means(NipataSense.UPADESHA) })
