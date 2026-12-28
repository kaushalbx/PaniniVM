package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.22 संख्याया अतिशदन्तायाः कन्: पञ्चक, बहुक, त्रिक; साप्ततिक has ठञ्. */
object SankhyayaAtishadantayahKanSutra : TaddhitaAffixSutra(
    "5.1.22", "संख्याया अतिशदन्तायाः कन्",
    "ति और शत् से अन्त न होने वाली संख्या से आर्हीय अर्थों में कन् होता है।",
    TaddhitaArtha.arhiya, listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isSankhya() && (stem.isIn("कति") || !stem.endsWith("ति") && !stem.endsWith("शत्"))
}
