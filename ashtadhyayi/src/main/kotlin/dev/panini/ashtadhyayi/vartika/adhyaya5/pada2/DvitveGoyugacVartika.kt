package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.29: उष्ट्रगोयुग, अश्वगोयुग, a pair of camels, of horses. */
object DvitveGoyugacVartika : TaddhitaAffixSutra(
    "vartika:5.2.29:dvitve-goyugac", "द्वित्वे गोयुगच्",
    "पशु के नाम से जोड़े के अर्थ में गोयुगच् होता है।",
    setOf(DerivationalMeaning.DVITVA), listOf("गोयुगच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उष्ट्र", "अश्व")
}
