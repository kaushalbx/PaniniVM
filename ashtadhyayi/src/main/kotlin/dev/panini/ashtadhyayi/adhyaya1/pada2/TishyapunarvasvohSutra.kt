package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.63 तिष्यपुनर्वस्वोर्नक्षत्रद्वन्द्वे बहुवचनस्य द्विवचनं नित्यम्: the dvandva of the stars तिष्य and पुनर्वसु, which are three, is always in the dual: उदितौ तिष्यपुनर्वसू. */
object TishyapunarvasvohSutra : PrashnaSutra<VacanaPrashna, Vacana>("1.2.63", "तिष्यपुनर्वस्वोर्नक्षत्रद्वन्द्वे बहुवचनस्य द्विवचनं नित्यम्",
    "तिष्य और पुनर्वसु के नक्षत्रद्वन्द्व में बहुवचन के स्थान पर नित्य द्विवचन होता है।", SutraType.NITYA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: VacanaPrashna) = context.stem == "तिष्यपुनर्वसु" && context.count == 3 && context.says(VacanaSense.NAKSHATRA)

    override fun apply(context: VacanaPrashna) = Vacana.DVIVACANA
}
