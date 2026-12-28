package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.60 अस्तिनास्तिदिष्टं मतिः: आस्तिक, नास्तिक, दैष्टिक. */
object AstinastidishtamMatihSutra : TaddhitaAffixSutra(
    "4.4.60", "अस्तिनास्तिदिष्टं मतिः",
    "अस्ति, नास्ति, दिष्ट से वह इसकी मति है अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.MATI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अस्ति", "नास्ति", "दिष्ट")
}
