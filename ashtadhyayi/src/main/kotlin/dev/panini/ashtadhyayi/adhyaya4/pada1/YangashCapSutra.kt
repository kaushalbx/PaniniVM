package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.74 यङश्चाप्: आम्बष्ठ्या, कौसल्या, कारीषगन्ध्या; also after a यञ् that follows ष् (पौतिमाष्या), and सूर्या, the goddess, by the vārttika on 4.1.48. */
object YangashCapSutra : StriAffixSutra(
    "4.1.74", "यङश्चाप्",
    "ञ्यङन्त और ष्यङन्त से चाप् होता है।",
    "चाप्", blocks = setOf("4.1.4", "4.1.16", "4.1.63"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.endsInA() && (stem.madeWith("ञ्यङ्", "ष्यङ्") || stem.madeWith("यञ्") && stem.varnas.getOrNull(stem.varnas.size - 3) == Vyanjana.SSA ||
            stem.isIn("सूर्य") && state.says(DerivationalEnvironment.PUMYOGA) && state.says(DerivationalEnvironment.STRI_VISHESHA))
}
