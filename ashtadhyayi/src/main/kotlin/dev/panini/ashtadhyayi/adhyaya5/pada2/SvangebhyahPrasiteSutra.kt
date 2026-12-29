package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.66 स्वाङ्गेभ्यः प्रसिते: केशक, who is busy with his hair, दन्तौष्ठक. */
object SvangebhyahPrasiteSutra : TaddhitaAffixSutra(
    "5.2.66", "स्वाङ्गेभ्यः प्रसिते",
    "स्वाङ्गवाची से उसमें लगे रहने वाले के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.PRASITA), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("केश", "नख", "दन्त", "ओष्ठ", "मुख", "हस्त", "पाद", "केशनख", "दन्तौष्ठ")
}
