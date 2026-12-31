package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.vartika.EkadeshaVartika
import dev.panini.derivation.*

/** Vārttika on 6.1.94: अपां त्वेमन्, अपां त्वोद्मन्. */
object EmannadishuChandasiVartika : EkadeshaVartika(
    "emannadishu-chandasi", "6.1.94", "एमन्नादिषु छन्दसि पररूपं वक्तव्यम्",
    "वेद में एमन् आदि परे पररूप होता है।", Result.PARARUPA,
) {
    override fun names(left: DerivationTerm, right: DerivationTerm, state: DerivationState) =
        state.context.has(DerivationalEnvironment.CHANDAS) && right.isWord("एमन्", "ओद्मन्")
}
