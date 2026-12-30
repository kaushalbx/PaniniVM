package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.82 व्यवहिताश्च: and with words between: आ मन्द्रैरिन्द्र हरिभिर्याहि. */
object VyavahitashCaSutra : PrashnaSutra<GatiPrayoga, Boolean>("1.4.82", "व्यवहिताश्च",
    "और व्यवधान से भी।", SutraType.APAVADA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: GatiPrayoga) = context.chandas && context.verbAt - context.prefixAt > 1

    override fun apply(context: GatiPrayoga) = true
}
