package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.29 परिमुखं च: पारिमुखिक, पारिपार्श्विक. */
object ParimukhamCaSutra : TaddhitaAffixSutra(
    "4.4.29", "परिमुखं च",
    "परिमुख, परिपार्श्व से उससे वर्तने वाले के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.VARTATE), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("परिमुख", "परिपार्श्व")
}
