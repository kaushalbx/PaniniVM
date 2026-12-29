package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.152 सेनान्तलक्षणकारिभ्यश्च: हारिषेण्य, लाक्षण्य, तान्तुवाय्य, कौम्भकार्य, नापित्य. */
object SenantalakshanakaribhyashcaSutra : TaddhitaAffixSutra(
    "4.1.152", "सेनान्तलक्षणकारिभ्यश्च",
    "सूत्र में कहे शब्दों से प्रकृत अर्थ में ण्य होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ण्य"), blocks = setOf("4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("सेन") || stem.endsWith("षेण") || stem.isIn("लक्षण", "तन्तुवाय", "कुम्भकार", "नापित")
}
