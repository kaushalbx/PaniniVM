package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.97 मतजनहलात् करणजल्पकर्षेषु: मत्य, जन्य, हल्य. */
object MatajanahalatKaranajalpakarsheshuSutra : TaddhitaAffixSutra(
    "4.4.97", "मतजनहलात् करणजल्पकर्षेषु",
    "मत, जन, हल से उसके करण, जल्प और कर्ष के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.KARANA_JALPA_KARSHA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मत", "जन", "हल")
}
