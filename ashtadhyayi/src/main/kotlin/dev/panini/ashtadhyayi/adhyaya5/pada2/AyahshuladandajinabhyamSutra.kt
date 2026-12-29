package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.76 अयःशूलदण्डाजिनाभ्यां ठक्ठञौ: आयःशूलिक, दाण्डाजिनिक. */
object AyahshuladandajinabhyamSutra : TaddhitaAffixSutra(
    "5.2.76", "अयःशूलदण्डाजिनाभ्यां ठक्ठञौ",
    "अयःशूल से ठक् और दण्डाजिन से ठञ् होता है।",
    setOf(DerivationalMeaning.ANVICCHATI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अयःशूल", "दण्डाजिन")
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("अयःशूल")) "ठक्" else "ठञ्")
}
