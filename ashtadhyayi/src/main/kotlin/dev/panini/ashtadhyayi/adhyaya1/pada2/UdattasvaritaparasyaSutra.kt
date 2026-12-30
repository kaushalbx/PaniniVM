package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.40 उदात्तस्वरितपरस्य सन्नतरः: an anudātta right before an udātta or a svarita is lower still: the ति of सरस्वति शुतुद्रि. */
object UdattasvaritaparasyaSutra : PrashnaSutra<PathaVakya, PathaVakya>("1.2.40", "उदात्तस्वरितपरस्य सन्नतरः",
    "उदात्त या स्वरित परे होने पर अनुदात्त का सन्नतर होता है।", SutraType.NITYA, SutraAction.ADESHA, SutraRole.Vidhi) {
    override fun matches(context: PathaVakya) = PathaSvara.ANUDATTA in context.tones.flatten()

    override fun apply(context: PathaVakya) = context.map { _, at, tone, all ->
        if (tone == PathaSvara.ANUDATTA && all.getOrNull(at + 1) in setOf(PathaSvara.UDATTA, PathaSvara.SVARITA)) PathaSvara.SANNATARA else tone }
}
