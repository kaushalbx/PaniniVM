package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.108 शेषे प्रथमः: the third person elsewhere: पचति, पचतः, पचन्ति. */
object ShesheprathamahSutra : PrashnaSutra<PurushaPrashna, Purusha>("1.4.108", "शेषे प्रथमः",
    "शेष में प्रथम पुरुष होता है।", SutraType.NITYA, SutraAction.NIYAMA, SutraRole.Niyama) {
    override fun matches(context: PurushaPrashna) = "अस्मद्" !in context.upapadas && "युष्मद्" !in context.upapadas

    override fun apply(context: PurushaPrashna) = Purusha.PRATHAMA
}
