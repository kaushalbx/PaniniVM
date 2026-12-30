package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.35 नित्यं सपत्न्यादिषु: सपत्नी, एकपत्नी, वीरपत्नी; समान becomes स. */
object NityamSapatnyadishuSutra : StriAffixSutra(
    "4.1.35", "नित्यं सपत्न्यादिषु",
    "समान, एक, वीर आदि के बाद पति को नित्य न् होता है; समान को स।",
    "ङीप्", blocks = setOf("4.1.34"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.headIs("पति") && stem.purvapadaUpadesha in setOf("समान", "एक", "वीर", "पिण्ड", "भ्रातृ", "पुत्र")

    override fun shape(state: DerivationState, stem: DerivationTerm) =
        if (stem.purvapadaUpadesha == "समान") state.stemBecomes(stem, "सपत्न्".toVarnas()) else state.finalBecomes(stem, Vyanjana.NA)
}
