package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.91 नौवयोधर्मविषमूलमूलसीतातुलाभ्यस्तार्यतुल्यप्राप्यवध्यानाम्यसमसमितसंमितेषु: नाव्य, वयस्य, धर्म्य, विष्य, मूल्य, सीत्य. */
object NauvayodharmavishamulamulasitatulaSutra : TaddhitaAffixSutra(
    "4.4.91", "नौवयोधर्मविषमूलमूलसीतातुलाभ्यस्तार्यतुल्यप्राप्यवध्यानाम्यसमसमितसंमितेषु",
    "नौ, वयस्, धर्म, विष आदि से तार्य, तुल्य, प्राप्य आदि के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.TARYADI), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("नौ", "वयस्", "धर्म", "विष", "मूल", "सीता", "तुला")
}
