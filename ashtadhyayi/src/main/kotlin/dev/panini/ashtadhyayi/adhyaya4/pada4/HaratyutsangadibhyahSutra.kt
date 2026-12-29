package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.15 हरत्युत्सङ्गादिभ्यः: औत्सङ्गिक, औडुपिक, पैटकिक. */
object HaratyutsangadibhyahSutra : TaddhitaAffixSutra(
    "4.4.15", "हरत्युत्सङ्गादिभ्यः",
    "उत्सङ्ग, उडुप, उत्पत, पिटक से उससे ले जाने वाले के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.HARATI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उत्सङ्ग", "उडुप", "उत्पत", "पिटक")
}
