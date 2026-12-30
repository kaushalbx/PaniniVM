package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.66 कणेमनसी श्रद्धाप्रतीघाते: कणे and मनस् when a desire is satisfied: कणेहत्य, मनोहत्य पयः पिबति. */
object KanemanasiSutra : GatiSamjnaSutra("1.4.66", "कणेमनसी श्रद्धाप्रतीघाते",
    "इच्छा की निवृत्ति में कणे और मनस् गति होते हैं।", holds = { it.word in setOf("कणे", "मनस्") && it.means(NipataSense.SHRADDHA_PRATIGHATA) })
