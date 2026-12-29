package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.45 आश्वयुज्या वुञ्: आश्वयुजक. */
object AshvayujyaVunSutra : TaddhitaAffixSutra(
    "4.3.45", "आश्वयुज्या वुञ्",
    "आश्वयुजी से उस काल में बोये गये के अर्थ में वुञ् होता है।",
    setOf(DerivationalMeaning.UPTA), listOf("वुञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आश्वयुजी")
}
