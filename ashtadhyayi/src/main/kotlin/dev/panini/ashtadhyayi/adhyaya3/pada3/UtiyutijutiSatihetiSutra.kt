package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.3.97 ऊतियूतिजूतिसातिहेतिकीर्तयश्च: ऊति, यूति, जूति, साति, हेति, कीर्ति. */
object UtiyutijutiSatihetiSutra : KrtAffixSutra(
    "3.3.97", "ऊतियूतिजूतिसातिहेतिकीर्तयश्च",
    "ऊति आदि क्तिन् से निपातन हैं।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("क्तिन्"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && it.pres.isEmpty() && it.root("कॄत्", "अव्", "यु", "जु", "सो", "हन्")

    override fun rootForm(ask: KrtAsk): String? = when {
        ask.root("अव्") -> "ऊ"
        ask.root("यु") -> "यू"
        ask.root("जु") -> "जू"
        ask.root("कॄत्") -> "कीर्त्"
        ask.root("सो") -> "सा"
        else -> "हे"
    }

    override fun readyForm(ask: KrtAsk): String? = if (ask.root("कॄत्")) "कीर्ति" else null
}
