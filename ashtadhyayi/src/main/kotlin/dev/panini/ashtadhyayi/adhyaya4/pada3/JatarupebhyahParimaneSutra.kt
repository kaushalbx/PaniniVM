package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.153 जातरूपेभ्यः परिमाणे: हाटक, जातरूप, तापनीय. */
object JatarupebhyahParimaneSutra : TaddhitaAffixSutra(
    "4.3.153", "जातरूपेभ्यः परिमाणे",
    "हाटक, जातरूप, तपनीय, सुवर्ण से सूत्र के अर्थ में अण् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("अण्"), blocks = setOf("4.3.143", "4.3.144", "4.3.154"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हाटक", "जातरूप", "तपनीय", "सुवर्ण") && state.says(DerivationalEnvironment.PARIMANE)
}
