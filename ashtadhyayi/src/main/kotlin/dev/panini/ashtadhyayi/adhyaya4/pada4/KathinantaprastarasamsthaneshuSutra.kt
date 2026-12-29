package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.72 कठिनान्तप्रस्तारसंस्थानेषु व्यवहरति: वांशकठिनिक, प्रास्तारिक, सांस्थानिक. */
object KathinantaprastarasamsthaneshuSutra : TaddhitaAffixSutra(
    "4.4.72", "कठिनान्तप्रस्तारसंस्थानेषु व्यवहरति",
    "सूत्र में कहे शब्दों से उसमें व्यवहार करने वाले के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.VYAVAHARATI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("कठिन") || stem.isIn("प्रस्तार", "संस्थान")
}
