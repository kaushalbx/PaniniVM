package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.92 क्षेत्रियच् परक्षेत्रे चिकित्स्यः: क्षेत्रिय, a disease to be cured in another body. */
object KshetriyacSutra : TaddhitaAffixSutra(
    "5.2.92", "क्षेत्रियच् परक्षेत्रे चिकित्स्यः",
    "परक्षेत्र से, वहाँ चिकित्सा योग्य के अर्थ में, क्षेत्रिय निपातित है।",
    setOf(DerivationalMeaning.CIKITSYA), listOf("घच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("परक्षेत्र")
    /** परशब्दस्य लोपः: the first member is dropped. */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "क्षेत्र")
}
