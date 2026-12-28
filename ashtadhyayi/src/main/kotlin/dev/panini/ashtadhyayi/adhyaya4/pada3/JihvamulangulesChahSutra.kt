package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.62 जिह्वामूलाङ्गुलेश्छः: जिह्वामूलीय, अङ्गुलीय. */
object JihvamulangulesChahSutra : TaddhitaAffixSutra(
    "4.3.62", "जिह्वामूलाङ्गुलेश्छः",
    "जिह्वामूल और अङ्गुलि से तत्र भव अर्थ में छ होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("जिह्वामूल", "अङ्गुलि")
}
