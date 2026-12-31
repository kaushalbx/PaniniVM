package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.vartika.EkadeshaVartika
import dev.panini.derivation.*

/** Vārttika on 6.1.89: प्रार्णम्, वत्सतरार्णम्, कम्बलार्णम्, वसनार्णम्. */
object PravatsataradinamRneVartika : EkadeshaVartika(
    "pravatsataradinam-rne", "6.1.89", "प्रवत्सतरकम्बलवसनानामृणे वृद्धिर्वक्तव्या",
    "प्र, वत्सतर, कम्बल, वसन के बाद ऋण आए तो वृद्धि होती है।", Result.VRDDHI,
) {
    override fun names(left: DerivationTerm, right: DerivationTerm, state: DerivationState) =
        left.isWord("प्र", "वत्सतर", "कम्बल", "वसन") && right.beginsWith("ऋण")
}
