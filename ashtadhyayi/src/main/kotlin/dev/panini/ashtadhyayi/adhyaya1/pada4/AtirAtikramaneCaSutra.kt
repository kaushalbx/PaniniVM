package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.95 अतिरतिक्रमणे च: अति of doing beyond what is needed, and of praise: अति सिक्तमेव भवता. */
object AtirAtikramaneCaSutra : KarmapravacaniyaSutra("1.4.95", "अतिरतिक्रमणे च",
    "अतिक्रमण और पूजा में अति कर्मप्रवचनीय होता है।", holds = { it.word == "अति" && it.means(NipataSense.ATIKRAMANA, NipataSense.PUJA) })
