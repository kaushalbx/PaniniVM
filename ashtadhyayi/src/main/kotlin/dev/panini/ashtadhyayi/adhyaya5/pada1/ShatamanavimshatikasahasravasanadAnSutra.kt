package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.27 शतमानविंशतिकसहस्रवसनादण्: शातमान, वैंशतिक, साहस्र, वासन. */
object ShatamanavimshatikasahasravasanadAnSutra : TaddhitaAffixSutra(
    "5.1.27", "शतमानविंशतिकसहस्रवसनादण्",
    "शतमान आदि से आर्हीय अर्थों में अण् होता है।",
    TaddhitaArtha.arhiya, listOf("अण्"), blocks = setOf("5.1.18", "5.1.19", "5.1.22"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शतमान", "विंशतिक", "सहस्र", "वसन")
}
