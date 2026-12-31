package dev.panini.ashtadhyayi.vartika.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.1.85: बाहीक; the टि of बहिस् goes. */
object BahishashTilopahVartika : TaddhitaAffixSutra(
    "vartika:4.1.85:bahishash-tilopah", "बहिषष्टिलोपश्च ईकक् च",
    "बहिस् से प्राग्दीव्यतीय अर्थों में ईकक् होता है और टि का लोप होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA, DerivationalMeaning.JATA, DerivationalMeaning.TASYEDAM), listOf("ईकक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("बहिस्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when {
        stem.isIn("बहिस्") -> state.stemBecomes(stem, "बह")
        else -> state
    }
}
