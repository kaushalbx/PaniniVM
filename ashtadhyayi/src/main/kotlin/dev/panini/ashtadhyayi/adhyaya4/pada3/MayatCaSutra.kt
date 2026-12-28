package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.82 मयट् च: देवदत्तमय. */
object MayatCaSutra : TaddhitaAffixSutra(
    "4.3.82", "मयट् च",
    "हेतु और मनुष्यवाची से तत आगत अर्थ में मयट् भी होता है।",
    setOf(DerivationalMeaning.TATAH_AGATA), listOf("मयट्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.HETU_MANUSHYA)
}
