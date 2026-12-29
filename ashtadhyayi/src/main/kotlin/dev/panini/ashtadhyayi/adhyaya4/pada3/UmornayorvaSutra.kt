package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.158 उमोर्णयोर्वा: औमक, औम, और्णक, और्ण. */
object UmornayorvaSutra : TaddhitaAffixSutra(
    "4.3.158", "उमोर्णयोर्वा",
    "उमा, ऊर्णा से प्रकृत अर्थ में वुञ् विकल्प से होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("वुञ्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("उमा", "ऊर्णा")
}
