package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.120: सांवहित्र, what belongs to the driver. */
object SamvahesTurAnitVartika : TaddhitaAffixSutra(
    "vartika:4.3.120:samvahes-tur-an-it", "संवहेस्तुरणिट् च",
    "संवोढृ से उसकी वस्तु के अर्थ में अण् होता है और इट् आगम होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("अण्"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("संवोढृ")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "संवहितृ")
}
