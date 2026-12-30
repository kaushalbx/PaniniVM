package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.80 ते प्राग्धातोः: a गति and an upasarga stand right before the root: प्रपचति. */
object TePragDhatohSutra : PrashnaSutra<GatiPrayoga, Boolean>("1.4.80", "ते प्राग्धातोः",
    "वे धातु से पहले प्रयुक्त होते हैं।", SutraType.NITYA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: GatiPrayoga) = context.verbAt - context.prefixAt == 1

    override fun apply(context: GatiPrayoga) = true
}
