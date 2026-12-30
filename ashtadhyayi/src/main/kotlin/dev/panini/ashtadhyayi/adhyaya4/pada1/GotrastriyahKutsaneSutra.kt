package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.147 गोत्रस्त्रियाः कुत्सने ण च: गार्ग, गार्गिक, ग्लौचुकायन, ग्लौचुकायनिक. */
object GotrastriyahKutsaneSutra : TaddhitaAffixSutra(
    "4.1.147", "गोत्रस्त्रियाः कुत्सने ण च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ण और ठक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ण", "ठक्"), blocks = setOf("4.1.120", "4.1.113", "4.1.95", "4.1.101"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.KUTSANA) && stem.isGotra() && stem.sourceSuffixUpadeshas.any(striAffixes::contains)
}
