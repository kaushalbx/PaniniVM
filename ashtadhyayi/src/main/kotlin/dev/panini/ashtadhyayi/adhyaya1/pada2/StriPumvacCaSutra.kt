package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.66 स्त्री पुंवच्च: a woman of the गोत्र stays too, and is as a man: गार्गी च गार्ग्यायणश्च गार्ग्यौ. */
object StriPumvacCaSutra : PrashnaSutra<SahaVacana, Shesha>("1.2.66", "स्त्री पुंवच्च",
    "स्त्री गोत्र भी शेष रहती है और पुंवत् होती है।", SutraType.NITYA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: SahaVacana) = context.sameBase && context.padas.map { it.vamsha }.toSet() == setOf(Vamsha.GOTRA, Vamsha.YUVAN) && context.padas.filter { it.vamsha == Vamsha.GOTRA }.all { it.linga == Linga.STRI }

    override fun apply(context: SahaVacana) = context.padas.first { it.vamsha == Vamsha.GOTRA }.let { Shesha(it.pums, Linga.PUMS) }
}
