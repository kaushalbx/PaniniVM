package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.67 पुमान् स्त्रिया: the masculine stays with its feminine: ब्राह्मणश्च ब्राह्मणी च ब्राह्मणौ. */
object PumanStriyaSutra : PrashnaSutra<SahaVacana, Shesha>("1.2.67", "पुमान् स्त्रिया",
    "स्त्री के साथ पुमान् शेष रहता है।", SutraType.NITYA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: SahaVacana) = context.sameBase && context.lingas == setOf(Linga.PUMS, Linga.STRI) && context.padas.map { it.vamsha }.distinct().size == 1

    override fun apply(context: SahaVacana) = context.padas.first { it.linga == Linga.PUMS }.let { Shesha(it.stem, it.linga) }
}
