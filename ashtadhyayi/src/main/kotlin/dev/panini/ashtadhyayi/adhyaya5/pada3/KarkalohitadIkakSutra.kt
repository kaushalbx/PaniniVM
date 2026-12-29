package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.110 कर्कलोहितादीकक्: कार्कीक, लौहितीक. */
object KarkalohitadIkakSutra : TaddhitaAffixSutra(
    "5.3.110", "कर्कलोहितादीकक्",
    "कर्क और लोहित से उसके समान के अर्थ में ईकक् होता है।",
    setOf(DerivationalMeaning.IVARTHA), listOf("ईकक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कर्क", "लोहित")
}
