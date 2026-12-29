package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.114 वृद्धाच्छः: गार्गीय, शालीय, तदीय. */
object VrddhacChahSutra : TaddhitaAffixSutra(
    "4.2.114", "वृद्धाच्छः",
    "वृद्धसंज्ञक प्रातिपदिक से शैषिक अर्थों में छ होता है।",
    // 4.3.47 is taught of words for time, which have ठञ् (4.3.11).
    TaddhitaArtha.shaishika - DerivationalMeaning.DEYA_RNA, listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isVrddhaStem()
}
