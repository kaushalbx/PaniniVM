package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.60 दिक्पूर्वपदान्ङीप्: प्राङ्मुखी, प्राङ्नासिकी, or with टाप्, wherever 4.1.54 and 4.1.55 would give ङीष्; so प्राग्जघना. */
object DikpurvapadanNipSutra : StriAffixSutra(
    "4.1.60", "दिक्पूर्वपदान्ङीप्",
    "दिशावाचक पूर्वपद हो तो ङीष् के विषय में ङीप् होता है।",
    "ङीप्", blocks = setOf("4.1.4", "4.1.54", "4.1.55"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.purvapadaUpadesha in setOf("प्राच्", "प्रत्यच्", "उदच्", "अवाच्") &&
            (NasikodaraushthaSutra.teaches(stem, state) || SvangacCopasarjanatSutra.teaches(stem, state) && !NaKrodadibahvacahSutra.teaches(stem, state))
}
