package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.52: द्रौण beside द्रौणिक, feminine द्रौणी. */
object TatPacatitiDronadAnVartika : TaddhitaAffixSutra(
    "vartika:5.1.52:dronad-an", "तत्पचतीति द्रोणादण् च",
    "द्रोण से उतना पकाने वाले के अर्थ में अण् भी होता है।",
    setOf(DerivationalMeaning.SAMBHAVATI_PACATI), listOf("अण्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्रोण")
}
