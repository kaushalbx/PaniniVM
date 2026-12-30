package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.65 अन्तरपरिग्रहे: अन्तर् when nothing is taken hold of: अन्तर्हत्य; but अन्तर्हत्वा मूषिकां श्येनो गतः. */
object AntarAparigraheSutra : GatiSamjnaSutra("1.4.65", "अन्तरपरिग्रहे",
    "परिग्रह से भिन्न अर्थ में अन्तर् गति होता है।", holds = { it.word == "अन्तर्" && !it.means(NipataSense.PARIGRAHA) })
