package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 5.1.58 संख्यायाः संज्ञासङ्घसूत्राध्ययनेषु: पञ्चक, अष्टक, त्रिक.
 *
 * Vārttikas: `ShanshatorDinishChandasiVartika`, `VimshateshCaVartika`.
 */
object SamkhyayahSamjnasanghasutradhyayanSutra : TaddhitaAffixSutra(
    "5.1.58", "संख्यायाः संज्ञासङ्घसूत्राध्ययनेषु",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.ASYA_PARIMANA), listOf("कन्"), blocks = setOf("5.1.22"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isSankhya() && (state.says(DerivationalEnvironment.SAMJNA_VISHAYA) || state.says(DerivationalEnvironment.SANGHA) || state.says(DerivationalEnvironment.SUTRA_GRANTHA)) && !stem.endsWith("ति") && !stem.endsWith("शत्")
}
