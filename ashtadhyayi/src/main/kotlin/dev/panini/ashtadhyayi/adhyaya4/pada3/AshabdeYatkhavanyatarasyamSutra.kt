package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.64 अशब्दे यत्खावन्यतरस्याम्: वासुदेववर्ग्य, वासुदेववर्गीण, वासुदेववर्गीय. */
object AshabdeYatkhavanyatarasyamSutra : TaddhitaAffixSutra(
    "4.3.64", "अशब्दे यत्खावन्यतरस्याम्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में यत् और ख विकल्प से होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("यत्", "ख"), vibhasha = true, blocks = setOf("4.3.63", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("वर्ग") && state.says(DerivationalEnvironment.ASHABDA)
}
