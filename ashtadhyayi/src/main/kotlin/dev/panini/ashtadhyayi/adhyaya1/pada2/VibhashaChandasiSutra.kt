package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.36 विभाषा छन्दसि: the Veda may be recited in one tone, or with the three accents. */
object VibhashaChandasiSutra : PrashnaSutra<PathaVakya, PathaVakya>("1.2.36", "विभाषा छन्दसि",
    "वेद में एकश्रुति विकल्प से होती है।", SutraType.VIBHASHA, SutraAction.ADESHA, SutraRole.Vidhi) {
    override fun matches(context: PathaVakya) = context.says(PathaSense.CHANDAS)

    override fun apply(context: PathaVakya) = context.ekashruti()
}
