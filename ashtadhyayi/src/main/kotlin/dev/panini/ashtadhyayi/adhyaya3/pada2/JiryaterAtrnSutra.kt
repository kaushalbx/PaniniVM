package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.104 जीर्यतेरतृन्: जरत्. */
object JiryaterAtrnSutra : KrtAffixSutra(
    "3.2.104", "जीर्यतेरतृन्",
    "भूत में जॄ से अतृन् होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("अतृँन्"),
) {
    override fun applies(it: KrtAsk) = it.root("जॄ") && it.pres.isEmpty() && it.upapada == null
}
