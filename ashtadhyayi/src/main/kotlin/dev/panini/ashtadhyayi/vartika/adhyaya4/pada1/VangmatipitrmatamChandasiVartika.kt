package dev.panini.ashtadhyayi.vartika.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.1.85: in the Veda वाच्, मति and पितृमत् take ण्य too: वाच्य, मात्य, पैतृमत्य. */
object VangmatipitrmatamChandasiVartika : TaddhitaAffixSutra(
    "vartika:4.1.85:vang-mati-pitrmatam", "वाङ्मतिपितृमतां छन्दस्युपसंख्यानम्",
    "वेद में वाच्, मति और पितृमत् से भी ण्य होता है।",
    TaddhitaArtha.pragdivyatiya + setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ण्य"), blocks = setOf("4.1.92", "4.1.95", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.CHANDAS) && stem.isIn("वाच्", "मति", "पितृमत्")
}
