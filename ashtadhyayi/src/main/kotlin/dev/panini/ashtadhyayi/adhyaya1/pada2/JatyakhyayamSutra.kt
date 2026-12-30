package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.58 जात्याख्यायामेकस्मिन् बहुवचनमन्यतरस्याम्: a kind, though one, may be in the plural: संपन्नो यवः, संपन्ना यवाः. */
object JatyakhyayamSutra : PrashnaSutra<VacanaPrashna, Vacana>("1.2.58", "जात्याख्यायामेकस्मिन् बहुवचनमन्यतरस्याम्",
    "जाति के कथन में एक के लिए बहुवचन विकल्प से होता है।", SutraType.VIBHASHA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: VacanaPrashna) = context.says(VacanaSense.JATI) && context.count == 1

    override fun apply(context: VacanaPrashna) = Vacana.BAHUVACANA
}
