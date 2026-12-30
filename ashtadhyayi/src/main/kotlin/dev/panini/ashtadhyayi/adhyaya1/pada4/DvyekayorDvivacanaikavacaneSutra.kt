package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.22 द्व्येकयोर्द्विवचनैकवचने: the dual for two and the singular for one: ब्राह्मणौ पठतः, ब्राह्मणः पठति. */
object DvyekayorDvivacanaikavacaneSutra : PrashnaSutra<VacanaPrashna, Vacana>("1.4.22", "द्व्येकयोर्द्विवचनैकवचने",
    "दो और एक के लिए द्विवचन और एकवचन होते हैं।", SutraType.NITYA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: VacanaPrashna) = context.count <= 2

    override fun apply(context: VacanaPrashna) = if (context.count == 2) Vacana.DVIVACANA else Vacana.EKAVACANA
}
