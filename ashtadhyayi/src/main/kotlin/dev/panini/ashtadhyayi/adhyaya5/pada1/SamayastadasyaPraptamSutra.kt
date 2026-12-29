package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.104 समयस्तदस्य प्राप्तम्: सामयिक. */
object SamayastadasyaPraptamSutra : TaddhitaAffixSutra(
    "5.1.104", "समयस्तदस्य प्राप्तम्",
    "समय से इसका समय आ गया है के अर्थ में ठञ् होता है।",
    setOf(DerivationalMeaning.PRAPTAM), listOf("ठञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("समय")
}
