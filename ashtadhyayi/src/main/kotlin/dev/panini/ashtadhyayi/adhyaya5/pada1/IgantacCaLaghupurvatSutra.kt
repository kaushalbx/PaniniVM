package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.131 इगन्ताच्च लघुपूर्वात्: शौच, मौन, पाटव, लाघव. */
object IgantacCaLaghupurvatSutra : TaddhitaAffixSutra(
    "5.1.131", "इगन्ताच्च लघुपूर्वात्",
    "लघु अक्षर के बाद इक् से अन्त होने वाले से भाव-कर्म में अण् होता है।",
    setOf(DerivationalMeaning.TASYA_BHAVA), listOf("अण्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = endsInIkAfterLaghu(stem) &&
        listOf(SakhyurYahSutra, KapijnatyorDhakSutra, PatyantapurohitadibhyoYakSutra).none { it.teaches(stem, state) }
}
