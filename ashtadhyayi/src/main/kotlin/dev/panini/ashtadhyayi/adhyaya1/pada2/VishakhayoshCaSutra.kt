package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.62 विशाखयोश्च: and so may विशाखा: विशाखा नक्षत्रम्, विशाखे. */
object VishakhayoshCaSutra : PrashnaSutra<VacanaPrashna, Vacana>("1.2.62", "विशाखयोश्च",
    "और विशाखा भी।", SutraType.VIBHASHA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: VacanaPrashna) = context.stem == "विशाखा" && context.count == 2 && context.says(VacanaSense.NAKSHATRA) && context.says(VacanaSense.CHANDAS)

    override fun apply(context: VacanaPrashna) = Vacana.EKAVACANA
}
