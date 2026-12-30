package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.139 मधोः: मधव्य. */
object MadhohSutra : TaddhitaAffixSutra(
    "4.4.139", "मधोः",
    "मधु से सूत्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.TATAH_AGATA, DerivationalMeaning.VIKARA, DerivationalMeaning.PRAKRTAVACANA), listOf("यत्"), blocks = setOf("4.3.143", "4.3.150", "4.3.139"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मधु") && state.says(DerivationalEnvironment.CHANDAS)
}
