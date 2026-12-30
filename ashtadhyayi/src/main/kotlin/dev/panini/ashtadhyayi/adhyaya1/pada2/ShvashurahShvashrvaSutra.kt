package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.71 श्वशुरः श्वश्र्वा: and श्वशुर with श्वश्रू: श्वशुरौ, श्वश्रूश्वशुरौ. */
object ShvashurahShvashrvaSutra : PrashnaSutra<SahaVacana, Shesha>("1.2.71", "श्वशुरः श्वश्र्वा",
    "श्वश्रू के साथ श्वशुर विकल्प से शेष रहता है।", SutraType.VIBHASHA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: SahaVacana) = context.padas.map { it.stem }.toSet() == setOf("श्वश्रू", "श्वशुर")

    override fun apply(context: SahaVacana) = Shesha("श्वशुर", Linga.PUMS)
}
