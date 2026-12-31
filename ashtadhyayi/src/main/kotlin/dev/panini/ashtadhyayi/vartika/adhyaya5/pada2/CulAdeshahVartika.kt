package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.33: चुल्ल, beside चिल्ल, पिल्ल. */
object CulAdeshahVartika : TaddhitaAffixSutra(
    "vartika:5.2.33:cul-adeshah", "चुलादेशो वक्तव्यः",
    "क्लिन्न से उसकी आँखों के अर्थ में ल होता है और उसे चुल् आदेश होता है।",
    setOf(DerivationalMeaning.KLINNA_CAKSHUS), listOf("ल"), vibhasha = true, blocks = setOf("vartika:5.2.33:klinnasya-cil-pil"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("क्लिन्न")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "चुल्")
}
