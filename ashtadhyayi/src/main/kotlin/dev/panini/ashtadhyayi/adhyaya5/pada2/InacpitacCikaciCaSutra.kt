package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 5.2.33 इनच्पिटच्चिकचि च: चिकिन, चिपिट. The नि becomes चिक and चि before them.
 *
 * Vārttikas: `CulAdeshahVartika`, `KakaraPratyayashCikVartika`, `KlinnasyaCilPilVartika`.
 */
object InacpitacCikaciCaSutra : TaddhitaAffixSutra(
    "5.2.33", "इनच्पिटच्चिकचि च",
    "नि से नासिका के झुके होने के अर्थ में इनच् और पिटच् होते हैं और नि को चिक और चि आदेश होते हैं।",
    setOf(DerivationalMeaning.NASIKA_NATA), listOf("इनच्", "पिटच्"), vibhasha = true, blocks = setOf("5.2.32"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नि")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) =
        state.stemBecomes(stem, if (affix.upadesha == "इनच्") "चिक" else "चि")
}
