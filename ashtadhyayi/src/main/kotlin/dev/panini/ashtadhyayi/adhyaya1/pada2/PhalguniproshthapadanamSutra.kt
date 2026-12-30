package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.60 फल्गुनीप्रोष्ठपदानां च नक्षत्रे: so may the two stars फल्गुनी and प्रोष्ठपदा: कदा पूर्वे फल्गुन्यौ, पूर्वाः फल्गुन्यः. */
object PhalguniproshthapadanamSutra : PrashnaSutra<VacanaPrashna, Vacana>("1.2.60", "फल्गुनीप्रोष्ठपदानां च नक्षत्रे",
    "नक्षत्र अर्थ में दो फल्गुनी और प्रोष्ठपदा बहुवचन विकल्प से लेते हैं।", SutraType.VIBHASHA, SutraAction.VIDHI, SutraRole.Vidhi) {
    override fun matches(context: VacanaPrashna) = context.stem in setOf("फल्गुनी", "प्रोष्ठपदा") && context.count == 2 && context.says(VacanaSense.NAKSHATRA)

    override fun apply(context: VacanaPrashna) = Vacana.BAHUVACANA
}
