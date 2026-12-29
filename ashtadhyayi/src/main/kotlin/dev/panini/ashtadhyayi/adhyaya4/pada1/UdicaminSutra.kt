package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.153 उदीचामिञ्. */
object UdicaminSutra : TaddhitaAffixSutra(
    "4.1.153", "उदीचामिञ्",
    "सूत्र में कहे शब्दों से प्रकृत अर्थ में इञ् विकल्प से होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("इञ्"), vibhasha = true, blocks = setOf("4.1.95", "4.1.152"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("सेन") || stem.endsWith("षेण") || stem.isIn("लक्षण", "तन्तुवाय", "कुम्भकार")
}
