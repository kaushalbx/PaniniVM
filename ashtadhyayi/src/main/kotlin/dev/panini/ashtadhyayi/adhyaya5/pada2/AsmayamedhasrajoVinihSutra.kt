package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.121 अस्मायामेधास्रजो विनिः: यशस्विन्, मेधाविन्, मायाविन्, स्रग्विन्. */
object AsmayamedhasrajoVinihSutra : TaddhitaAffixSutra(
    "5.2.121", "अस्मायामेधास्रजो विनिः",
    "अस्-अन्त, माया, मेधा, स्रज् से मत्वर्थ में विनि होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("विनिँ"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("माया", "मेधा", "स्रज्") || stem.endsWith("अस्") && !ArshaadibhyoAcSutra.teaches(stem, state)
}
