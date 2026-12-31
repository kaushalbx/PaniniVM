package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.vartika.EkadeshaVartika
import dev.panini.derivation.*

/** Vārttika on 6.1.89: ऋणार्णम्, दशार्णम्. */
object RnadashabhyamVartika : EkadeshaVartika(
    "rnadashabhyam", "6.1.89", "ऋणदशाभ्यां वृद्धिर्वक्तव्या",
    "ऋण और दश के बाद ऋण आए तो वृद्धि होती है।", Result.VRDDHI,
) {
    override fun names(left: DerivationTerm, right: DerivationTerm, state: DerivationState) =
        left.isWord("ऋण", "दश") && right.beginsWith("ऋण")
}
