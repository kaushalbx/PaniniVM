package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.Vyanjana

/** 3.2.152 न यः: युच् does not come, so तृन् stays: क्नूयितृ, क्ष्मायितृ. */
object NaYahSutra : KrtAffixSutra(
    "3.2.152", "न यः",
    "यकारान्त धातु से युच् नहीं होता, तृन् ही होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("तृन्"), bars = setOf("3.2.148", "3.2.149"),
) {
    override fun applies(it: KrtAsk) = it.endsIn(Vyanjana.YA)
}
