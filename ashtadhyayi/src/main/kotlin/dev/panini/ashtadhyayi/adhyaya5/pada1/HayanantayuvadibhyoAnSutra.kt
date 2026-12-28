package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.130 हायनान्तयुवादिभ्योऽण्: द्वैहायन, यौवन, स्थाविर. */
object HayanantayuvadibhyoAnSutra : TaddhitaAffixSutra(
    "5.1.130", "हायनान्तयुवादिभ्योऽण्",
    "हायन-अन्त और युवादि से भाव-कर्म में अण् होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("अण्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("हायन") || stem.inGana(168) || stem.isIn("युवन्")
}
