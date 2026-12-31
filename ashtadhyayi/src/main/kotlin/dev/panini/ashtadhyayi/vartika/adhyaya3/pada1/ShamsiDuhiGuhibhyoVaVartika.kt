package dev.panini.ashtadhyayi.vartika.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.1.109: शस्य, दुह्य, गुह्य, beside शंस्य, दोह्य, गोह्य. */
object ShamsiDuhiGuhibhyoVaVartika : KrtAffixSutra(
    "vartika:3.1.109:shamsi-duhi-guhibhyo-va", "शंसिदुहिगुहिभ्यो वेति वक्तव्यम्",
    "शंस्, दुह् और गुह् से क्यप् विकल्प से होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("क्यप्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = !it.nic && it.root("शंस्", "शन्स्", "दुह्", "गुह्")
}
