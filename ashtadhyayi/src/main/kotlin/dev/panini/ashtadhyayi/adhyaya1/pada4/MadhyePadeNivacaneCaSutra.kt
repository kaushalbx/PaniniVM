package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.76 मध्ये पदे निवचने च: and मध्ये, पदे and निवचने: मध्येकृत्य, मध्ये कृत्वा. */
object MadhyePadeNivacaneCaSutra : GatiSamjnaSutra("1.4.76", "मध्ये पदे निवचने च",
    "मध्ये, पदे और निवचने भी।", vibhasha = true, isKrOnly = true, holds = { it.word in setOf("मध्ये", "पदे", "निवचने") && !it.means(NipataSense.ATYADHANA) })
