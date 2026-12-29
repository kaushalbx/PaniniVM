package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.45 सेनाया वा: सैन्य, सैनिक. */
object SenayaVaSutra : TaddhitaAffixSutra(
    "4.4.45", "सेनाया वा",
    "सेना से उसमें सम्मिलित होने वाले के अर्थ में ण्य और ठक् होता है।",
    setOf(DerivationalMeaning.SAMAVAITI), listOf("ण्य", "ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सेना")
}
