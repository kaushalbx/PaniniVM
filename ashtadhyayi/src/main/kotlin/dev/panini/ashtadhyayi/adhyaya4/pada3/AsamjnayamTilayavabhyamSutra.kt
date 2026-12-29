package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.149 असंज्ञायां तिलयवाभ्याम्: तिलमय, यवमय. */
object AsamjnayamTilayavabhyamSutra : TaddhitaAffixSutra(
    "4.3.149", "असंज्ञायां तिलयवाभ्याम्",
    "तिल, यव से प्रकृत अर्थ में मयट् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("मयट्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("तिल", "यव")
}
