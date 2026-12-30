package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.70 पिता मात्रा: पितृ may stay with मातृ: पितरौ, मातापितरौ. */
object PitaMatraSutra : PrashnaSutra<SahaVacana, Shesha>("1.2.70", "पिता मात्रा",
    "माता के साथ पितृ विकल्प से शेष रहता है।", SutraType.VIBHASHA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: SahaVacana) = context.padas.map { it.stem }.toSet() == setOf("मातृ", "पितृ")

    override fun apply(context: SahaVacana) = Shesha("पितृ", Linga.PUMS)
}
