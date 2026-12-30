package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.150 द्व्यचश्छन्दसि: पर्णमय, दर्भमय, शरमय. */
object DvyacashchandasiSutra : TaddhitaAffixSutra(
    "4.3.150", "द्व्यचश्छन्दसि",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में मयट् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("मयट्"), blocks = setOf("4.3.143", "4.3.139", "4.3.136"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.svaraCount() == 2 && state.says(DerivationalEnvironment.CHANDAS)
}
