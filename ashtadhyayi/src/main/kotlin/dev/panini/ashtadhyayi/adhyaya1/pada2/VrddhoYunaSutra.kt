package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.65 वृद्धो यूना तल्लक्षणश्चेदेव विशेषः: the word of the गोत्र stays with that of the युवन्, if that is all that parts them: गार्ग्यश्च गार्ग्यायणश्च गार्ग्यौ. */
object VrddhoYunaSutra : PrashnaSutra<SahaVacana, Shesha>("1.2.65", "वृद्धो यूना तल्लक्षणश्चेदेव विशेषः",
    "युवा के साथ गोत्र शब्द शेष रहता है, यदि भेद केवल उसी का हो।", SutraType.NITYA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: SahaVacana) = context.sameBase && context.lingas == setOf(Linga.PUMS) && context.padas.map { it.vamsha }.toSet() == setOf(Vamsha.GOTRA, Vamsha.YUVAN)

    override fun apply(context: SahaVacana) = context.padas.first { it.vamsha == Vamsha.GOTRA }.let { Shesha(it.stem, it.linga) }
}
