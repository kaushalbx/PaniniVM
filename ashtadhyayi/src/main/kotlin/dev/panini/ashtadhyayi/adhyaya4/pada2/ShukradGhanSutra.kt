package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.26 शुक्राद् घन्: शुक्रिय. */
object ShukradGhanSutra : TaddhitaAffixSutra(
    "4.2.26", "शुक्राद् घन्",
    "शुक्र से देवता अर्थ में घन् होता है।",
    setOf(DerivationalMeaning.DEVATA), listOf("घन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शुक्र")
}
