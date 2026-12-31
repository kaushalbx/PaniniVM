package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.124: चातुर्वैद्य. */
object CaturvedasyobhayapadavrddhishVartika : TaddhitaAffixSutra(
    "vartika:5.1.124:caturveda", "चतुर्वेदस्योभयपदवृद्धिश्च",
    "चतुर्वेद से स्वार्थ में ष्यञ् होता है और दोनों पदों की वृद्धि होती है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("ष्यञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("चतुर्वेद")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "चतुर्वैद")
}
