package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.81 हलसीराट्ठक्: हालिक, सैरिक. */
object HalasiratThakSutra : TaddhitaAffixSutra(
    "4.4.81", "हलसीराट्ठक्",
    "हल और सीर से वहति अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.VAHATI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हल", "सीर")
}
