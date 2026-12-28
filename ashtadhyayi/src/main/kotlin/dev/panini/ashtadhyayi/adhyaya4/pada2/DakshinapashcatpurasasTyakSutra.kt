package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.98 दक्षिणापश्चात्पुरसस्त्यक्: दाक्षिणात्य, पाश्चात्त्य, पौरस्त्य. */
object DakshinapashcatpurasasTyakSutra : TaddhitaAffixSutra(
    "4.2.98", "दक्षिणापश्चात्पुरसस्त्यक्",
    "दक्षिणा, पश्चात्, पुरस् से शैषिक अर्थों में त्यक् होता है।",
    TaddhitaArtha.shaishika, listOf("त्यक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दक्षिणा", "पश्चात्", "पुरस्")
}
