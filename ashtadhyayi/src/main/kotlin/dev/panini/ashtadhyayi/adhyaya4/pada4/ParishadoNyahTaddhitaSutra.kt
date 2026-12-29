package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.44 परिषदो ण्यः: पारिषद्य. */
object ParishadoNyahTaddhitaSutra : TaddhitaAffixSutra(
    "4.4.44", "परिषदो ण्यः",
    "परिषद् से उसमें सम्मिलित होने वाले के अर्थ में ण्य होता है।",
    setOf(DerivationalMeaning.SAMAVAITI), listOf("ण्य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("परिषद्")
}
