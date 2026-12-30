package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.64 भूषणेऽलम्: अलम् when it is of adorning: अलंकृत्य; but अलं कृत्वा, having had enough. */
object BhushaneAlamSutra : GatiSamjnaSutra("1.4.64", "भूषणेऽलम्",
    "भूषण अर्थ में अलम् गति होता है।", holds = { it.word == "अलम्" && it.means(NipataSense.BHUSHANA) })
