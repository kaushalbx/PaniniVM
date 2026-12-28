package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.59 शक्तियष्ट्योरीकक्: शाक्तीक, याष्टीक. */
object ShaktiyashtyorIkakSutra : TaddhitaAffixSutra(
    "4.4.59", "शक्तियष्ट्योरीकक्",
    "शक्ति और यष्टि से प्रहरण अर्थ में ईकक् होता है।",
    setOf(DerivationalMeaning.PRAHARANA), listOf("ईकक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शक्ति", "यष्टि")
}
