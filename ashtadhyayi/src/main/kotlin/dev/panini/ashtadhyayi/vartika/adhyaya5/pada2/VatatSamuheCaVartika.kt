package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.122: वातूल, a mass of wind; one who cannot bear wind. */
object VatatSamuheCaVartika : TaddhitaAffixSutra(
    "vartika:5.2.122:vatat-samuhe-ca", "वातात् समूहे च",
    "वात से समूह और न सहने वाले के अर्थ में ऊल होता है।",
    setOf(DerivationalMeaning.ASAHA, DerivationalMeaning.SAMUHA), listOf("ऊल"), blocks = setOf("4.2.49"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वात")
}
