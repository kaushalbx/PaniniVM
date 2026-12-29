package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.97 सिध्मादिभ्यश्च: सिध्मल, मांसल, पांसुल; also सिध्मवत्, but इनि and ठन् are not given (Kāśikā). */
object SidhmadibhyashCaSutra : TaddhitaAffixSutra(
    "5.2.97", "सिध्मादिभ्यश्च",
    "सिध्मादि से मत्वर्थ में लच् और मतुप् होते हैं।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("लच्"), vibhasha = true, blocks = setOf("5.2.115", "5.2.109"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सिध्म", "गडु", "मणि", "नाभि", "जीव", "निष्पाव", "पांसु", "सक्तु", "मांस", "पत्र", "श्लेष्मन्") && (!stem.isIn("पत्र") || state.says(DerivationalEnvironment.PRASHAMSA))
}
