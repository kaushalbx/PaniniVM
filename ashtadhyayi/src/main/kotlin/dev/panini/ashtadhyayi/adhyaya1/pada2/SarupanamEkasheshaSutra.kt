package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.64 सरूपाणामेकशेष एकविभक्तौ: of words alike in one case one stays: वृक्षौ, वृक्षाः. */
object SarupanamEkasheshaSutra : PrashnaSutra<SahaVacana, Shesha>("1.2.64", "सरूपाणामेकशेष एकविभक्तौ",
    "एक विभक्ति में समान रूप वाले शब्दों में एक शेष रहता है।", SutraType.NITYA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: SahaVacana) = context.padas.distinctBy { it.stem to it.linga }.size == 1

    override fun apply(context: SahaVacana) = context.padas.first().let { Shesha(it.stem, it.linga, affix = it.affix) }
}
