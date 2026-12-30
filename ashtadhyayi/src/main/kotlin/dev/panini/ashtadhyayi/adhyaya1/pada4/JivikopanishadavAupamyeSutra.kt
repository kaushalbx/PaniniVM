package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.79 जीविकोपनिषदावौपम्ये: जीविका and उपनिषद्, of likeness: जीविकाकृत्य, उपनिषत्कृत्य. */
object JivikopanishadavAupamyeSutra : GatiSamjnaSutra("1.4.79", "जीविकोपनिषदावौपम्ये",
    "औपम्य में जीविका और उपनिषद् गति होते हैं।", isKrOnly = true, holds = { it.word in setOf("जीविका", "उपनिषद्") && it.means(NipataSense.AUPAMYA) })
