package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.28: शतरुद्रीय, शतरुद्रिय. */
object ShatarudracChashCaGhashCaVartika : TaddhitaAffixSutra(
    "vartika:4.2.28:shatarudrat", "शतरुद्राच्छश्च घश्च",
    "शतरुद्र से देवता अर्थ में छ और घ होते हैं।",
    setOf(DerivationalMeaning.DEVATA), listOf("छ", "घ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शतरुद्र")
}
