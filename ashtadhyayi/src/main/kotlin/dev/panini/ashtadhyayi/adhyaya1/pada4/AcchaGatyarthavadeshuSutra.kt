package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.69 अच्छ गत्यर्थवदेषु: अच्छ, towards, with roots of going and with वद्: अच्छगत्य, अच्छोद्य. */
object AcchaGatyarthavadeshuSutra : GatiSamjnaSutra("1.4.69", "अच्छ गत्यर्थवदेषु",
    "गत्यर्थक धातुओं और वद् के साथ अच्छ गति होता है।", holds = { it.word == "अच्छ" && it.withGoingOrSpeaking })
