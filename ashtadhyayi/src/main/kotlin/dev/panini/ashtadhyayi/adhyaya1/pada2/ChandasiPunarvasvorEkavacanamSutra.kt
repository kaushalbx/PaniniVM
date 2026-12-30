package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.61 छन्दसि पुनर्वस्वोरेकवचनम्: in the Veda the two stars पुनर्वसु may be in the singular: पुनर्वसुर्नक्षत्रम्, पुनर्वसू. */
object ChandasiPunarvasvorEkavacanamSutra : PrashnaSutra<VacanaPrashna, Vacana>("1.2.61", "छन्दसि पुनर्वस्वोरेकवचनम्",
    "वेद में पुनर्वसु दो होने पर भी एकवचन विकल्प से लेता है।", SutraType.VIBHASHA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: VacanaPrashna) = context.stem == "पुनर्वसु" && context.count == 2 && context.says(VacanaSense.NAKSHATRA) && context.says(VacanaSense.CHANDAS)

    override fun apply(context: VacanaPrashna) = Vacana.EKAVACANA
}
