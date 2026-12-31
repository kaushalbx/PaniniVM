package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.109: मणिव, हिरण्यव, कुमाराव, राजीव; कुमार is long by 6.3.120. */
object VaprakaraneAnyebhyahVartika : TaddhitaAffixSutra(
    "vartika:5.2.109:vaprakarane-anyebhyah", "वप्रकरणेऽन्येभ्योऽपि दृश्यत इति वक्तव्यम्",
    "मणि आदि से मत्वर्थ में व होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("व"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मणि", "हिरण्य", "कुमार", "राजी")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when {
        stem.isIn("कुमार") -> state.stemBecomes(stem, "कुमारा")
        else -> state
    }
}
