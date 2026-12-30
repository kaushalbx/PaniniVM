package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.100 गदमदचरयमश्चानुपसर्गे: गद्यम्, मद्यम्, चर्यम्, यम्यम्; but प्रमाद्यम्. By the vārttika आचर्यो देशः, where no teacher is meant. */
object GadamadacaraSutra : KrtAffixSutra(
    "3.1.100", "गदमदचरयमश्चानुपसर्गे",
    "उपसर्गरहित गद्, मद्, चर्, यम् से यत् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("यत्"),
) {
    override fun applies(it: KrtAsk) = !it.nic && it.root("गद्", "मद्", "चर्", "यम्") && (it.pres.isEmpty() || it.pre == "आङ्" && it.root("चर्") && it.says(DerivationalEnvironment.DESHA))
    /** यम् is of 3.1.98 too; its being named here keeps यत् to यम् without an upasarga. */
    internal val ids = setOf("01.0930", "01.1031", "01.1139")
}
