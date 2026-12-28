package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.143 मयड्वैतयोर्भाषायामभक्ष्याच्छादनयोः: अश्ममय / आश्मन; not of food or clothing (मौद्गः सूपः). */
object MayadvaitayorBhashayamSutra : TaddhitaAffixSutra(
    "4.3.143", "मयड्वैतयोर्भाषायामभक्ष्याच्छादनयोः",
    "भक्ष्य और आच्छादन से भिन्न विकार में मयट् विकल्प से होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("मयट्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = !state.says(DerivationalEnvironment.BHAKSHYA_ACCHADANA)
}
