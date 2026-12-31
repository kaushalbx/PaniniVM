package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.vartika.EkadeshaVartika
import dev.panini.derivation.*

/** Vārttika on 6.1.89: स्वैरम्, स्वैरिणी. */
object SvadIrerinyohVartika : EkadeshaVartika(
    "svad-ira-irinyoh", "6.1.89", "स्वादीरेरिण्योर्वृद्धिर्वक्तव्या",
    "स्व के बाद ईर या ईरिणी आए तो वृद्धि होती है।", Result.VRDDHI,
) {
    override fun names(left: DerivationTerm, right: DerivationTerm, state: DerivationState) =
        left.isWord("स्व") && right.beginsWith("ईर", "ईरि")
}
