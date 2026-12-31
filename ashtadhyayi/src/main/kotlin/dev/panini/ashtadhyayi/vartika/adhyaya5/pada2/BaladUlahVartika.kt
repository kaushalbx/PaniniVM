package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.122: बलूल, one who cannot withstand force. */
object BaladUlahVartika : TaddhitaAffixSutra(
    "vartika:5.2.122:balad-ulah", "बलाच्चोलः",
    "बल से उसे न सहने वाले के अर्थ में ऊल होता है।",
    setOf(DerivationalMeaning.ASAHA), listOf("ऊल"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("बल")
}
