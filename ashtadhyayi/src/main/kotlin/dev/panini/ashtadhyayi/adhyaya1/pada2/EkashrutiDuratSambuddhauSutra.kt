package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.33 एकश्रुति दूरात् सम्बुद्धौ: a sentence called from afar is said in one tone: आगच्छ भो माणवक देवदत्त३. */
object EkashrutiDuratSambuddhauSutra : PrashnaSutra<PathaVakya, PathaVakya>("1.2.33", "एकश्रुति दूरात् सम्बुद्धौ",
    "दूर से सम्बोधन में वाक्य एकश्रुति होता है।", SutraType.NITYA, SutraAction.ADESHA, SutraRole.Vidhi) {
    override fun matches(context: PathaVakya) = context.says(PathaSense.DURAT_SAMBUDDHI)

    override fun apply(context: PathaVakya) = context.ekashruti()
}
