package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.40 प्रतिकण्ठार्थललामं च: प्रातिकण्ठिक, आर्थिक, लालामिक. */
object PratikantharthalalamamSutra : TaddhitaAffixSutra(
    "4.4.40", "प्रतिकण्ठार्थललामं च",
    "प्रतिकण्ठ, अर्थ, ललाम से उसे ग्रहण करने वाले के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.GRHNATI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("प्रतिकण्ठ", "अर्थ", "ललाम")
}
