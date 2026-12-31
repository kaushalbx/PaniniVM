package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.2.35 महाराजप्रोष्ठपदाट्ठञ्: माहाराजिक, प्रौष्ठपदिक.
 * Vārttikas: `NavayajnadibhyahVartika`, `PurnamasadAnVartika`.
 */
object MaharajaproshthapadatthanSutra : TaddhitaAffixSutra(
    "4.2.35", "महाराजप्रोष्ठपदाट्ठञ्",
    "महाराज, प्रोष्ठपद से प्रकृत अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.DEVATA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("महाराज", "प्रोष्ठपद")
}
