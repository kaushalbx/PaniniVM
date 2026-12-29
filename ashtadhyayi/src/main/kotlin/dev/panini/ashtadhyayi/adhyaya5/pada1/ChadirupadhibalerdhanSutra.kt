package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.13 छदिरुपधिबलेर्ढञ्: छादिषेय, औपधेय, बालेय. */
object ChadirupadhibalerdhanSutra : TaddhitaAffixSutra(
    "5.1.13", "छदिरुपधिबलेर्ढञ्",
    "छदिस्, उपधि, बलि से प्रकृत अर्थ में ढञ् होता है।",
    setOf(DerivationalMeaning.TADARTHA), listOf("ढञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("छदिस्", "उपधि", "बलि")
}
