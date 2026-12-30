package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.82 तदस्मिन्नन्नं प्राये संज्ञायाम्: गुडापूपक, तिलापूपक, वटकिन्. */
object TadasminnannamPrayeSutra : TaddhitaAffixSutra(
    "5.2.82", "तदस्मिन्नन्नं प्राये संज्ञायाम्",
    "सब शब्दों से सूत्र के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.PRAYENA_ANNA), listOf("कन्"), general = true,
) {

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("वटक")) "इनिँ" else "कन्")
}
