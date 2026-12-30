package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.70 संहितशफलक्षणवामादेश्च: वामोरू, संहितोरू; also सहितोरू, सहोरू. */
object SamhitashaphaSutra : StriAffixSutra(
    "4.1.70", "संहितशफलक्षणवामादेश्च",
    "संहित, शफ, लक्षण, वाम पूर्वपद और ऊरु उत्तरपद हो तो ऊङ् होता है।",
    "ऊङ्",
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.headIs("ऊरु") && stem.purvapadaUpadesha in setOf("संहित", "शफ", "लक्षण", "वाम", "सहित", "सह")
}
