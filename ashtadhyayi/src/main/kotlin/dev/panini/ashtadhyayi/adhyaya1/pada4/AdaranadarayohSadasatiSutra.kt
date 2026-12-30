package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.63 आदरानादरयोः सदसती: सत् for respect and असत् for disrespect: सत्कृत्य, असत्कृत्य; but सत् कृत्वा of what exists. */
object AdaranadarayohSadasatiSutra : GatiSamjnaSutra("1.4.63", "आदरानादरयोः सदसती",
    "आदर और अनादर अर्थ में सत् और असत् गति होते हैं।", holds = { it.word == "सत्" && it.means(NipataSense.ADARA) || it.word == "असत्" && it.means(NipataSense.ANADARA) })
