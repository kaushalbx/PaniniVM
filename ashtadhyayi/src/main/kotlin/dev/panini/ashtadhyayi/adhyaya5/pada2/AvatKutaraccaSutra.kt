package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.30 अवात् कुटारच्च: अवकुटार, अवकट. */
object AvatKutaraccaSutra : TaddhitaAffixSutra(
    "5.2.30", "अवात् कुटारच्च",
    "अव से सूत्र के अर्थ में कुटारच् और कटच् होता है।",
    setOf(DerivationalMeaning.UPASARGA_SVARTHA), listOf("कुटारच्", "कटच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अव")
}
