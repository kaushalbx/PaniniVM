package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.24 देवतान्तात्तादर्थ्ये यत्: अग्निदेवत्य, पितृदेवत्य. */
object DevatantatTadarthyeSutra : TaddhitaAffixSutra(
    "5.4.24", "देवतान्तात्तादर्थ्ये यत्",
    "देवता अन्त वाले से, उसके लिए इस अर्थ में, यत् होता है।",
    setOf(DerivationalMeaning.TADARTHYA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("देवता")
}
