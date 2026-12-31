package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.vartika.EkadeshaVartika
import dev.panini.derivation.*

/** Vārttika on 6.1.89: अक्ष + ऊहिनी is अक्षौहिणी. */
object AkshadUhinyamVartika : EkadeshaVartika(
    "akshad-uhinyam", "6.1.89", "अक्षादूहिन्यां वृद्धिर्वक्तव्या",
    "अक्ष के बाद ऊहिनी आए तो वृद्धि होती है।", Result.VRDDHI,
) {
    override fun names(left: DerivationTerm, right: DerivationTerm, state: DerivationState) =
        left.isWord("अक्ष") && right.beginsWith("ऊहिन्")
}
