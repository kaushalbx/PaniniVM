package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.94 तूदीशलातुरवर्मतीकूचवाराड्ढक्छण्ढञ्यकः: तौदेय, शालातुरीय, वार्मतेय, कौचवार्य. */
object TudishalaturavarmatikucavaraddhakcSutra : TaddhitaAffixSutra(
    "4.3.94", "तूदीशलातुरवर्मतीकूचवाराड्ढक्छण्ढञ्यकः",
    "तूदी, शलातुर, वर्मती, कूचवार से प्रकृत अर्थ में ढक् होता है।",
    setOf(DerivationalMeaning.ABHIJANA), listOf("ढक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("तूदी", "शलातुर", "वर्मती", "कूचवार")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(when (stem.surface) {
        "शलातुर" -> "छण्"
        "वर्मती" -> "ढञ्"
        "कूचवार" -> "यक्"
        else -> "ढक्"
    })
}
