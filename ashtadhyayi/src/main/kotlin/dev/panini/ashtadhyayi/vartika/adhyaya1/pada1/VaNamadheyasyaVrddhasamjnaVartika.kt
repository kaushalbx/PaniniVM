package dev.panini.ashtadhyayi.vartika.adhyaya1.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 1.1.73: देवदत्तीय beside दैवदत्त. */
object VaNamadheyasyaVrddhasamjnaVartika : TaddhitaAffixSutra(
    "vartika:1.1.73:va-namadheyasya", "वा नामधेयस्य वृद्धसंज्ञा वक्तव्या",
    "नाम की विकल्प से वृद्ध संज्ञा होती है, इसलिए छ भी होता है।",
    TaddhitaArtha.shaishika, listOf("छ"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.SAMJNA) && !stem.isVrddhaStem()
}
