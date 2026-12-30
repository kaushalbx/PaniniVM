package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.107 अस्मद्युत्तमः: the first person where अस्मद् is: अहं पचामि, पचामि. */
object AsmadyuttamahSutra : PrashnaSutra<PurushaPrashna, Purusha>("1.4.107", "अस्मद्युत्तमः",
    "अस्मद् के साथ उत्तम पुरुष होता है।", SutraType.NITYA, SutraAction.NIYAMA, SutraRole.Niyama) {
    override fun matches(context: PurushaPrashna) = "अस्मद्" in context.upapadas

    override fun apply(context: PurushaPrashna) = Purusha.UTTAMA
}
