package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.110 गाण्ड्यजगात् संज्ञायाम्: गाण्डीव, गाण्डिव, अजगव, the names of bows. */
object GandyajagatSamjnayamSutra : TaddhitaAffixSutra(
    "5.2.110", "गाण्ड्यजगात् संज्ञायाम्",
    "गाण्डी और अजग से संज्ञा में व होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("व"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("गाण्डी", "गाण्डि", "अजग")
}
