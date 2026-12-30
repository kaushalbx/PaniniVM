package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.69 नपुंसकमनपुंसकेनैकवच्चास्यान्यतरस्याम्: the neuter stays with the others, and may be in the singular: शुक्लश्च कम्बलः शुक्ला च बृहतिका शुक्लं च वस्त्रं तदिदं शुक्लम्, तानीमानि शुक्लानि. */
object NapumsakamAnapumsakenaSutra : PrashnaSutra<SahaVacana, Shesha>("1.2.69", "नपुंसकमनपुंसकेनैकवच्चास्यान्यतरस्याम्",
    "अनपुंसक के साथ नपुंसक शेष रहता है और विकल्प से एकवत् होता है।", SutraType.NITYA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: SahaVacana) = context.sameBase && Linga.NAPUMSAKA in context.lingas && context.lingas.size > 1

    override fun apply(context: SahaVacana) = context.padas.first { it.linga == Linga.NAPUMSAKA }.let { Shesha(it.stem, it.linga, ekavat = true) }
}
