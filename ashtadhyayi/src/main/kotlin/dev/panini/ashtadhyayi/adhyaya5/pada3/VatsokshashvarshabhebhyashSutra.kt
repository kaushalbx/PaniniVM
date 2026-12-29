package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * The affix is ष्टरच्, whose ट् is a त् beside the ष् (8.4.41); with the ष् gone it is त् again.
 * 5.3.91 वत्सोक्षाश्वर्षभेभ्यश्च तनुत्वे: वत्सतर, उक्षतर, अश्वतर, ऋषभतर.
 */
object VatsokshashvarshabhebhyashSutra : TaddhitaAffixSutra(
    "5.3.91", "वत्सोक्षाश्वर्षभेभ्यश्च तनुत्वे",
    "वत्स, उक्षन्, अश्व और ऋषभ से, गुण की कमी में, ष्टरच् होता है।",
    setOf(DerivationalMeaning.TANUTVA), listOf("ष्तरच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वत्स", "उक्षन्", "अश्व", "ऋषभ")
}
