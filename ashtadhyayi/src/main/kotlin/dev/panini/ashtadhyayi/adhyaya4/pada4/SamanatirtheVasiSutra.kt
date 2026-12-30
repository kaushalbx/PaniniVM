package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.107 समानतीर्थे वासी: सतीर्थ्य. */
object SamanatirtheVasiSutra : TaddhitaAffixSutra(
    "4.4.107", "समानतीर्थे वासी",
    "समानतीर्थ से वहाँ रहने वाले के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.VASATI), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("समानतीर्थ")
}
