package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.112 समापनात् सपूर्वपदात्: छन्दःसमापनीय. */
object SamapanatSapurvapadatSutra : TaddhitaAffixSutra(
    "5.1.112", "समापनात् सपूर्वपदात्",
    "सूत्र में कहे शब्दों से प्रकृत अर्थ में छ होता है।",
    setOf(DerivationalMeaning.PRAYOJANA), listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("समापन")
}
