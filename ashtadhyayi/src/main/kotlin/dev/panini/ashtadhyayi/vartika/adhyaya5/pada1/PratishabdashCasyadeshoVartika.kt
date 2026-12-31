package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.25: प्रतिक beside कार्षापणिक. */
object PratishabdashCasyadeshoVartika : TaddhitaAffixSutra(
    "vartika:5.1.25:pratishabdash-casyadesho", "प्रतिशब्दश्चास्यादेशो वा वक्तव्यः",
    "कार्षापण से क्रीत अर्थ में टिठन् होने पर उसे प्रति आदेश विकल्प से होता है।",
    setOf(DerivationalMeaning.KRITA), listOf("टिठन्"), vibhasha = true, blocks = setOf("vartika:5.1.25:karshapanat-tithan"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कार्षापण")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "प्रति")
}
