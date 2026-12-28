package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.100 लोमादिपामादिपिच्छादिभ्यः शनेलचः: लोमश, पामन, पिच्छिल. */
object LomadipamadipicchadibhyahSutra : TaddhitaAffixSutra(
    "5.2.100", "लोमादिपामादिपिच्छादिभ्यः शनेलचः",
    "लोमादि से श, पामादि से न, पिच्छादि से इलच् मत्वर्थ में होते हैं।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("श"), vibhasha = true, blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(179) || stem.inGana(180) || stem.inGana(181)

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.inGana(179)) "श" else if (stem.inGana(180)) "न" else "इलच्")
}
