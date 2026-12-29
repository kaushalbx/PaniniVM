package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.31 वाय्वृतुपित्रुषसो यत्: वायव्य, ऋतव्य, पित्र्य, उषस्य. */
object VayvrtupitrushasoYatSutra : TaddhitaAffixSutra(
    "4.2.31", "वाय्वृतुपित्रुषसो यत्",
    "वायु, ऋतु, पितृ और उषस् से सास्य देवता अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.DEVATA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वायु", "ऋतु", "पितृ", "उषस्")
}
