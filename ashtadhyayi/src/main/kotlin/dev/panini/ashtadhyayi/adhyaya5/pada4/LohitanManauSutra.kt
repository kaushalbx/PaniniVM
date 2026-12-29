package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.30 लोहितान्मणौ: लोहितक, a ruby. */
object LohitanManauSutra : TaddhitaAffixSutra(
    "5.4.30", "लोहितान्मणौ",
    "लोहित से मणि के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.MANI), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("लोहित")
}
