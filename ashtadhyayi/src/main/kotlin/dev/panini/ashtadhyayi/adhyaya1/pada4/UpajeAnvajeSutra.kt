package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.73 उपाजेऽन्वाजे: so are उपाजे and अन्वाजे, of giving strength to the weak: उपाजेकृत्य, उपाजे कृत्वा. */
object UpajeAnvajeSutra : GatiSamjnaSutra("1.4.73", "उपाजेऽन्वाजे",
    "कृ के साथ उपाजे और अन्वाजे विकल्प से गति होते हैं।", vibhasha = true, isKrOnly = true, holds = { it.word in setOf("उपाजे", "अन्वाजे") })
