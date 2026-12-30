package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.21 बहुषु बहुवचनम्: the plural for many: ब्राह्मणाः पठन्ति. */
object BahushuBahuvacanamSutra : PrashnaSutra<VacanaPrashna, Vacana>("1.4.21", "बहुषु बहुवचनम्",
    "बहुतों के लिए बहुवचन होता है।", SutraType.NITYA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: VacanaPrashna) = context.count > 2

    override fun apply(context: VacanaPrashna) = Vacana.BAHUVACANA
}
