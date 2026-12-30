package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.75 अनत्याधान उरसिमनसी: so are उरसि and मनसि, when nothing is laid on them: उरसिकृत्य, उरसि कृत्वा; but only उरसि कृत्वा पाणिं शेते. */
object AnatyadhanaUrasimanasiSutra : GatiSamjnaSutra("1.4.75", "अनत्याधान उरसिमनसी",
    "अत्याधान से भिन्न में उरसि और मनसि विकल्प से।", vibhasha = true, isKrOnly = true, holds = { it.word in setOf("उरसि", "मनसि") && !it.means(NipataSense.ATYADHANA) })
