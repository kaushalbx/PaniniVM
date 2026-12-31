package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.33: चिक्क, flat-nosed. */
object KakaraPratyayashCikVartika : TaddhitaAffixSutra(
    "vartika:5.2.33:kakara-pratyayash-cik", "ककारः प्रत्ययो वक्तव्यश्चिक् च प्रकृत्यादेशः",
    "नि से नाक के झुके होने के अर्थ में क होता है और नि को चिक् आदेश होता है।",
    setOf(DerivationalMeaning.NASIKA_NATA), listOf("क"), vibhasha = true, blocks = setOf("5.2.32", "5.2.33"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नि")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "चिक्")
}
