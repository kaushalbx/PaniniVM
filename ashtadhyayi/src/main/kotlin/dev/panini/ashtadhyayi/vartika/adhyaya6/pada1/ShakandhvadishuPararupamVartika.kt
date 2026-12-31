package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.vartika.EkadeshaVartika
import dev.panini.derivation.*

/** Vārttika on 6.1.94: शकन्धुः, कुलटा. */
object ShakandhvadishuPararupamVartika : EkadeshaVartika(
    "shakandhvadishu", "6.1.94", "शकन्ध्वादिषु पररूपं वक्तव्यम्",
    "शकन्धु आदि में पररूप होता है।", Result.PARARUPA,
) {
    override fun names(left: DerivationTerm, right: DerivationTerm, state: DerivationState) =
        state.inCompound() && (left.isWord("शक") && right.beginsWith("अन्धु") || left.isWord("कुल") && right.beginsWith("अट्"))
}
