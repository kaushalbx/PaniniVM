package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.148 वृद्धाट्ठक् सौवीरेषु बहुलम्: भागवित्तिक, भागवित्तायन, तार्णबिन्दविक, तार्णबिन्दवि. */
object VrddhatthakSauvireshuSutra : TaddhitaAffixSutra(
    "4.1.148", "वृद्धाट्ठक् सौवीरेषु बहुलम्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ठक् विकल्प से होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ठक्"), vibhasha = true, blocks = setOf("4.1.95", "4.1.101"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isVrddhaStem() && !stem.madeWith("फिञ्") && state.says(DerivationalEnvironment.SAUVIRA) && state.says(DerivationalEnvironment.KUTSANA)
}
