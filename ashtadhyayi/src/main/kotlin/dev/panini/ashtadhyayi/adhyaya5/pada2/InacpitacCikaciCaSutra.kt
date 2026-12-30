package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 5.2.33 इनच्पिटच्चिकचि च: चिकिन, चिपिट; and by the vārttika चिक्क. The नि becomes चिक, चि and चिक् before them. */
object InacpitacCikaciCaSutra : TaddhitaAffixSutra(
    "5.2.33", "इनच्पिटच्चिकचि च",
    "नि से नासिका के झुके होने के अर्थ में इनच् और पिटच् होते हैं और नि को चिक और चि आदेश होते हैं।",
    setOf(DerivationalMeaning.NASIKA_NATA), listOf("इनच्", "पिटच्", "क"), vibhasha = true, blocks = setOf("5.2.32"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नि")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) =
        state.stemBecomes(stem, when (affix.upadesha) { "इनच्" -> "चिक"; "पिटच्" -> "चि"; else -> "चिक्" })
}
