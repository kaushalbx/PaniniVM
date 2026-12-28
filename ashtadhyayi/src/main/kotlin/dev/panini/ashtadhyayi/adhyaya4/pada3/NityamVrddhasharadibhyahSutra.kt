package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.144 नित्यं वृद्धशरादिभ्यः: आम्रमय, शरमय, मृन्मय; वाङ्मय, for the Kāśikā wants it of every stem of one vowel. */
object NityamVrddhasharadibhyahSutra : TaddhitaAffixSutra(
    "4.3.144", "नित्यं वृद्धशरादिभ्यः",
    "वृद्धसंज्ञक और शरादि से विकार में मयट् नित्य होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("मयट्"), blocks = setOf("4.3.143"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = !state.says(DerivationalEnvironment.BHAKSHYA_ACCHADANA) && (stem.isVrddhaStem() || stem.inGana(126) || stem.svaraCount() == 1 && !stem.isIn("गो", "पयस्"))
}
