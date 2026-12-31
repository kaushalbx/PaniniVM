package dev.panini.ashtadhyayi.vartika.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.4.1: प्राभूतिक, पार्याप्तिक. */
object AhauPrabhutadibhyahVartika : TaddhitaAffixSutra(
    "vartika:4.4.1:prabhutadi", "आहौ प्रभूतादिभ्यः",
    "प्रभूत, पर्याप्त से वह ऐसा कहता है अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.TAD_AHA), listOf("ठक्"), ungoverned = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("प्रभूत", "पर्याप्त")
}
