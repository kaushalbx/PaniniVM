package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.120: हिम्य, गुण्य. */
object YapprakaraneAnyebhyahVartika : TaddhitaAffixSutra(
    "vartika:5.2.120:yapprakarane-anyebhyah", "यप्प्रकरणेऽन्येभ्योऽपि दृश्यत इति वक्तव्यम्",
    "हिम और गुण से मत्वर्थ में यप् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("यप्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हिम", "गुण")
}
