package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.87 सपूर्वाच्च: कृतपूर्विन्, भुक्तपूर्विन्. */
object SapurvacCaSutra : TaddhitaAffixSutra(
    "5.2.87", "सपूर्वाच्च",
    "पूर्व अन्त वाले समास से भी, इसने किया इस अर्थ में, इनि होता है।",
    setOf(DerivationalMeaning.ANENA), listOf("इनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("पूर्व")
}
