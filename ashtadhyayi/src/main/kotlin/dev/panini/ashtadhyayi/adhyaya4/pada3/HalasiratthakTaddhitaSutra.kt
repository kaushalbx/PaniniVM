package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.124 हलसीराट्ठक्: हालिक, सैरिक. */
object HalasiratthakTaddhitaSutra : TaddhitaAffixSutra(
    "4.3.124", "हलसीराट्ठक्",
    "हल, सीर से प्रकृत अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हल", "सीर")
}
