package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.81 हेतुमनुष्येभ्योऽन्यतरस्यां रूप्यः: देवदत्तरूप्य / दैवदत्त. */
object HetumanushyebhyoRupyahSutra : TaddhitaAffixSutra(
    "4.3.81", "हेतुमनुष्येभ्योऽन्यतरस्यां रूप्यः",
    "हेतु और मनुष्यवाची से तत आगत अर्थ में रूप्य विकल्प से होता है।",
    setOf(DerivationalMeaning.TATAH_AGATA), listOf("रूप्य"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.HETU_MANUSHYA)
}
