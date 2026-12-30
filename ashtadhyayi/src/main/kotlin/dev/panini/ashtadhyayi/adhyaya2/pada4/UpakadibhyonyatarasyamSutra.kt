package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.69 उपकादिभ्योऽन्यतरस्यामद्वन्द्वे: after उपक and its like it is a choice: उपकाः or औपकायनाः, लमकाः or लामकायनाः. */
object UpakadibhyonyatarasyamSutra : TaddhitaLukSutra(
    "2.4.69", "उपकादिभ्योऽन्यतरस्यामद्वन्द्वे",
    "उपक आदि से गोत्र-प्रत्यय का बहुत्व में विकल्प से लुक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA, DerivationalMeaning.GOTRA), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = (stem.inGana(31) || stem.isIn("उपक", "लमक", "भ्रष्टक")) && state.isManyMen()
}
