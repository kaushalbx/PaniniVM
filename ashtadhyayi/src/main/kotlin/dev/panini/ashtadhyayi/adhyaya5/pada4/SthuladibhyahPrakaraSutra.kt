package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.3 स्थूलादिभ्यः प्रकारवचने कन्: स्थूलक, अणुक, माषक. */
object SthuladibhyahPrakaraSutra : TaddhitaAffixSutra(
    "5.4.3", "स्थूलादिभ्यः प्रकारवचने कन्",
    "स्थूल आदि से, उस प्रकार का इस अर्थ में, कन् होता है।",
    setOf(DerivationalMeaning.PRAKARAVACANA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(197)
}
