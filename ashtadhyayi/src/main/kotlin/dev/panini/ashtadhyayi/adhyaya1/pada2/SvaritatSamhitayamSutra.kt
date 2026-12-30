package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.39 स्वरितात् संहितायामनुदात्तानाम्: in संहिता the anudāttas after a svarita are said in one tone: इमं मे गङ्गे यमुने सरस्वति. */
object SvaritatSamhitayamSutra : PrashnaSutra<PathaVakya, PathaVakya>("1.2.39", "स्वरितात् संहितायामनुदात्तानाम्",
    "संहिता में स्वरित के बाद के अनुदात्त एकश्रुति होते हैं।", SutraType.NITYA, SutraAction.ADESHA, SutraRole.Vidhi) {
    override fun matches(context: PathaVakya) = context.tones.flatten().let { PathaSvara.SVARITA in it }

    override fun apply(context: PathaVakya) = context.map { _, at, tone, all ->
        if (tone == PathaSvara.ANUDATTA && all.take(at).lastOrNull { it != PathaSvara.ANUDATTA } == PathaSvara.SVARITA) PathaSvara.EKASHRUTI else tone }
}
