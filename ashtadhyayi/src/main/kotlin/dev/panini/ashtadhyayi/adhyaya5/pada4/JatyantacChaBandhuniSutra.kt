package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.9 जात्यन्ताच्छ बन्धुनि: ब्राह्मणजातीय, क्षत्रियजातीय. */
object JatyantacChaBandhuniSutra : TaddhitaAffixSutra(
    "5.4.9", "जात्यन्ताच्छ बन्धुनि",
    "जाति अन्त वाले से, उस जाति के द्रव्य के अर्थ में, छ होता है।",
    setOf(DerivationalMeaning.BANDHU), listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("जाति")
}
