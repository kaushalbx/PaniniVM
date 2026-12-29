package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.42 प्रतिपथमेति ठंश्च: प्रतिपथिक, प्रातिपथिक. */
object PratipathametiThamshcaSutra : TaddhitaAffixSutra(
    "4.4.42", "प्रतिपथमेति ठंश्च",
    "प्रतिपथ से उस पर आने वाले के अर्थ में ठन् और ठक् होता है।",
    setOf(DerivationalMeaning.ETI), listOf("ठन्", "ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("प्रतिपथ")
}
