package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.47 संख्याया गुणस्य निमाने मयट्: द्विमय, त्रिमय, चतुर्मय. */
object SamkhyayaGunasyaSutra : TaddhitaAffixSutra(
    "5.2.47", "संख्याया गुणस्य निमाने मयट्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में मयट् होता है।",
    setOf(DerivationalMeaning.NIMANA), listOf("मयट्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isSankhya() && !stem.isIn("एक")
}
