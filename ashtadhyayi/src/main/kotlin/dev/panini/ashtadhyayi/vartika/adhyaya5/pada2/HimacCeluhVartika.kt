package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.122: हिमेलु, one who cannot bear snow. */
object HimacCeluhVartika : TaddhitaAffixSutra(
    "vartika:5.2.122:himac-celuh", "हिमाच्चेलुः",
    "हिम से उसे न सहने वाले के अर्थ में चेलु होता है।",
    setOf(DerivationalMeaning.ASAHA), listOf("चेलु"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हिम")
}
