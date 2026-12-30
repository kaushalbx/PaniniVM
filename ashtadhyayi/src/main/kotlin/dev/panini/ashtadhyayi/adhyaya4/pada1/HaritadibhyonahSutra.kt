package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.100 हरितादिभ्योऽञः: हारितायन, कैन्दासायन. */
object HaritadibhyonahSutra : TaddhitaAffixSutra(
    "4.1.100", "हरितादिभ्योऽञः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में फक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("फक्"), blocks = setOf("4.1.95", "4.1.92"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.madeWith("अञ्") && stem.isIn("हारित", "कैन्दास", "वाह्यस्क", "आर्कलूष", "वाध्योग", "वैष्णुवृद्ध", "प्रातिबोध", "राथन्तर", "गाविष्ठिर", "नैषाद")
}
