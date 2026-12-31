package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.60: सामानग्रामिक, सामानदेशिक. */
object TadadeshCaVartika : TaddhitaAffixSutra(
    "vartika:4.3.60:tadadesh-ca", "तदादेश्च",
    "समान से आरम्भ होने वाले शब्दों से तत्र भव अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("समानग्राम", "समानदेश")
}
