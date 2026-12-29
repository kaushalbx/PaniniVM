package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.91 नडादीनां कुक् च: प्लक्षकीय, वेणुकीय, बिल्वकीय. */
object NadadinamKukCaSutra : TaddhitaAffixSutra(
    "4.2.91", "नडादीनां कुक् च",
    "प्लक्ष, बिल्व, वेणु, वेत्र आदि से चातुरर्थिक अर्थ में छ होता है।",
    TaddhitaArtha.caturartha, listOf("छ"), blocks = setOf("4.2.71"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नड", "प्लक्ष", "बिल्व", "वेणु", "वेत्र", "वेतस", "तृण", "इक्षु", "काष्ठ", "कपोत")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when (stem.surface) {
        "नड" -> state.stemBecomes(stem, "नडक")
        "प्लक्ष" -> state.stemBecomes(stem, "प्लक्षक")
        "बिल्व" -> state.stemBecomes(stem, "बिल्वक")
        "वेणु" -> state.stemBecomes(stem, "वेणुक")
        "वेत्र" -> state.stemBecomes(stem, "वेत्रक")
        "वेतस" -> state.stemBecomes(stem, "वेतसक")
        "तृण" -> state.stemBecomes(stem, "तृणक")
        "इक्षु" -> state.stemBecomes(stem, "इक्षुक")
        "काष्ठ" -> state.stemBecomes(stem, "काष्ठक")
        "कपोत" -> state.stemBecomes(stem, "कपोतक")
        else -> state
    }
}
