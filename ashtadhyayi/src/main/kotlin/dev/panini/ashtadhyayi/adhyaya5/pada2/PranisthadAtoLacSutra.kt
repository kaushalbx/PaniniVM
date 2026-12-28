package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.96 प्राणिस्थादातो लजन्यतरस्याम्: चूडाल / चूडावत्. */
object PranisthadAtoLacSutra : TaddhitaAffixSutra(
    "5.2.96", "प्राणिस्थादातो लजन्यतरस्याम्",
    "प्राणी के अङ्गवाची आकारान्त से मत्वर्थ में लच् विकल्प से होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("लच्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.PRANYANGA) && stem.varnas.lastOrNull() == dev.panini.shiksha.Svara.AA
}
