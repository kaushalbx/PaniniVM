package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.72 शीतोष्णाभ्यां कारिणि: शीतक, slow at work, उष्णक, quick. */
object ShitoshnabhyamKariniSutra : TaddhitaAffixSutra(
    "5.2.72", "शीतोष्णाभ्यां कारिणि",
    "शीत और उष्ण से वैसे करने वाले के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.KARIN), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शीत", "उष्ण")
}
