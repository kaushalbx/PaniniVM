package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.122: फलिन, बर्हिण. */
object PhalabarhabhyamInacVartika : TaddhitaAffixSutra(
    "vartika:5.2.122:phala-barhabhyam-inac", "फलबर्हाभ्यामिनज् वक्तव्यः",
    "फल और बर्ह से मत्वर्थ में इनच् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इनच्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("फल", "बर्ह")
}
