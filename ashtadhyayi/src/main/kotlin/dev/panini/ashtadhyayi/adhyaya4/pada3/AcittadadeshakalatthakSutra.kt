package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.96 अचित्ताददेशकालाट्ठक्: आपूपिक, शाष्कुलिक, पायसिक. */
object AcittadadeshakalatthakSutra : TaddhitaAffixSutra(
    "4.3.96", "अचित्ताददेशकालाट्ठक्",
    "अपूप, शष्कुली, पायस से वह इसकी भक्ति है के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.BHAKTI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अपूप", "शष्कुली", "पायस")
}
