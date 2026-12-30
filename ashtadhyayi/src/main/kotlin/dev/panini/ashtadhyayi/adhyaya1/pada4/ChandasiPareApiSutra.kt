package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.81 छन्दसि परेऽपि: in the Veda after it too: याति नि हस्तिना, हन्ति नि मुष्टिना. */
object ChandasiPareApiSutra : PrashnaSutra<GatiPrayoga, Boolean>("1.4.81", "छन्दसि परेऽपि",
    "वेद में बाद में भी।", SutraType.APAVADA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: GatiPrayoga) = context.chandas && context.prefixAt > context.verbAt

    override fun apply(context: GatiPrayoga) = true
}
