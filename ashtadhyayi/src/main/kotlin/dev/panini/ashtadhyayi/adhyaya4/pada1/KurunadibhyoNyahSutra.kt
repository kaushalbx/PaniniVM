package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.172 कुरुनादिभ्यो ण्यः: कौरव्य, नैषध्य. */
object KurunadibhyoNyahSutra : TaddhitaAffixSutra(
    "4.1.172", "कुरुनादिभ्यो ण्यः",
    "कुरु और नकारादि से ण्य होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ण्य"), blocks = setOf("4.1.168", "4.1.170", "4.1.171", "4.1.95", "4.1.154", "4.1.151"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.JANAPADA_KSHATRIYA) && (stem.isIn("कुरु") || stem.varnas.first() == dev.panini.shiksha.Vyanjana.NA)
}
