package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.94: माहानामिक, गौदानिक, आदित्यव्रतिक. */
object MahanamnyadibhyahShashthiVartika : TaddhitaAffixSutra(
    "vartika:5.1.94:mahanamnyadibhyah", "महानाम्न्यादिभ्यः षष्ठीसमर्थेभ्य उपसंख्यानम्",
    "महानाम्नी आदि से उसके ब्रह्मचर्य के अर्थ में ठञ् होता है; पुंवद्भाव से महानामन् रहता है।",
    setOf(DerivationalMeaning.BRAHMACARYA), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("महानाम्नी", "गोदान", "आदित्यव्रत")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when {
        stem.isIn("महानाम्नी") -> state.stemBecomes(stem, "महानामन्")
        else -> state
    }
}
