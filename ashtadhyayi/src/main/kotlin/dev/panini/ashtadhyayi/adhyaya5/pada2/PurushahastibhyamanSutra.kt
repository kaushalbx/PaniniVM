package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.38 पुरुषहस्तिभ्यामण् च: पौरुष, पुरुषद्वयस, पुरुषदघ्न, पुरुषमात्र, हास्तिन, हस्तिद्वयस. */
object PurushahastibhyamanSutra : TaddhitaAffixSutra(
    "5.2.38", "पुरुषहस्तिभ्यामण् च",
    "पुरुष, हस्तिन् से सूत्र के अर्थ में अण् और द्वयसच् और दघ्नच् और मात्रच् होता है।",
    setOf(DerivationalMeaning.PRAMANA), listOf("अण्", "द्वयसच्", "दघ्नच्", "मात्रच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पुरुष", "हस्तिन्")
}
