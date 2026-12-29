package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.84 ठक्छौ च: शार्करिक, शर्करीय, शार्कर. */
object ThakchauCaSutra : TaddhitaAffixSutra(
    "4.2.84", "ठक्छौ च",
    "शर्करा से चातुरर्थिक अर्थ में ठक् और छ विकल्प से होता है।",
    TaddhitaArtha.caturartha, listOf("ठक्", "छ"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शर्करा")
}
