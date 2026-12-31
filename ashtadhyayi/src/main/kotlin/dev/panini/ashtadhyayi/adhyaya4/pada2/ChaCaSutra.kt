package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.2.28 छ च.
 *
 * Vārttika: `ShatarudracChashCaGhashCaVartika`, `PaingakshiputradibhyahVartika`.
 */
object ChaCaSutra : TaddhitaAffixSutra(
    "4.2.28", "छ च",
    "अपोनप्तृ, अपांनप्तृ से सूत्र के अर्थ में छ होता है।",
    setOf(DerivationalMeaning.DEVATA), listOf("छ"), vibhasha = true, blocks = setOf("4.2.27"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अपोनप्तृ", "अपांनप्तृ")
}
