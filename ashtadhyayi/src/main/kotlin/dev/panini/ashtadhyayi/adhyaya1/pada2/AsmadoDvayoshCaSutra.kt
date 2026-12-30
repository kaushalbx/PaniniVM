package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.59 अस्मदो द्वयोश्च: अस्मद् may be in the plural for one and for two: अहं ब्रवीमि, वयं ब्रूमः; not where it is qualified (vārttika): अहं देवदत्तो ब्रवीमि. */
object AsmadoDvayoshCaSutra : PrashnaSutra<VacanaPrashna, Vacana>("1.2.59", "अस्मदो द्वयोश्च",
    "एक और दो के लिए भी अस्मद् का बहुवचन विकल्प से होता है।", SutraType.VIBHASHA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: VacanaPrashna) = context.stem == "अस्मद्" && context.count <= 2 && !context.says(VacanaSense.SAVISHESHANA)

    override fun apply(context: VacanaPrashna) = Vacana.BAHUVACANA
}
