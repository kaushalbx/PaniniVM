package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.116 व्रीह्यादिभ्यश्च: व्रीहिन्, व्रीहिक, व्रीहिमत्; मायिन्, मायिक. */
object VrihyadibhyashCaSutra : TaddhitaAffixSutra(
    "5.2.116", "व्रीह्यादिभ्यश्च",
    "व्रीह्यादि से मत्वर्थ में इनि और ठन् होते हैं।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इनिँ", "ठन्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(183) || stem.isIn("व्रीहि", "माया")

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = if (stem.isIn("शिखा", "मेखला", "संज्ञा", "बलाका", "माला", "वीणा", "वडवा", "अष्टका", "पताका", "कर्मन्", "चर्मन्", "हंसा")) listOf("इनिँ") else listOf("इनिँ", "ठन्")
}
