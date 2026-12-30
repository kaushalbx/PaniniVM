package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.63 यस्कादिभ्यो गोत्रे: the gotra affix after यस्क and its like goes for many: यस्काः, लभ्याः. */
object YaskadibhyoGotreSutra : TaddhitaLukSutra(
    "2.4.63", "यस्कादिभ्यो गोत्रे",
    "यस्क आदि से गोत्र-प्रत्यय का बहुत्व में लुक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA, DerivationalMeaning.GOTRA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.inGana(28) && state.isManyMen()
}
