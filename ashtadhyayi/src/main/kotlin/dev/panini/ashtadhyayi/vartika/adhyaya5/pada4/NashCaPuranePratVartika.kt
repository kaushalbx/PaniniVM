package dev.panini.ashtadhyayi.vartika.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.4.25: प्रण, प्रत्न, प्रतन, प्रीण, old. */
object NashCaPuranePratVartika : TaddhitaAffixSutra(
    "vartika:5.4.25:nash-ca-purane-prat", "नश्च पुराणे प्रात्",
    "प्र से पुराने के अर्थ में न, त्नप्, तनप् और ख होते हैं।",
    setOf(DerivationalMeaning.PURATANA), listOf("न", "त्नप्", "तनप्", "ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("प्र")
}
