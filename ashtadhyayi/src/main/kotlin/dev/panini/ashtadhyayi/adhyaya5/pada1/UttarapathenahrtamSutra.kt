package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.77 उत्तरपथेनाहृतं च: औत्तरपथिक. */
object UttarapathenahrtamSutra : TaddhitaAffixSutra(
    "5.1.77", "उत्तरपथेनाहृतं च",
    "उत्तरपथ से उसे जाने वाले के अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.YATI), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उत्तरपथ")
}
