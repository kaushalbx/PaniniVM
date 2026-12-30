package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.79 शृङ्खलमस्य बन्धनं करभे: शृङ्खलक. */
object ShrnkhalamasyaBandhanamSutra : TaddhitaAffixSutra(
    "5.2.79", "शृङ्खलमस्य बन्धनं करभे",
    "शृङ्खल से सूत्र के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.BANDHANA_KARABHA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शृङ्खल")
}
