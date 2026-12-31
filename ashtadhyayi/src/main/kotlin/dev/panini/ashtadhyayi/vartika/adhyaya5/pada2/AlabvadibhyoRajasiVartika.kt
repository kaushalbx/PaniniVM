package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.29: अलाबूकट, तिलकट, उमाकट, भङ्गाकट, the dust of these plants. */
object AlabvadibhyoRajasiVartika : TaddhitaAffixSutra(
    "vartika:5.2.29:alabvadibhyo-rajasi", "कटच्प्रकरणेऽलाबूतिलोमाभङ्गाभ्यो रजस्युपसंख्यानम्",
    "अलाबू, तिल, उमा और भङ्गा से पराग के अर्थ में कटच् होता है।",
    setOf(DerivationalMeaning.RAJAS), listOf("कटच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अलाबू", "तिल", "उमा", "भङ्गा")
}
