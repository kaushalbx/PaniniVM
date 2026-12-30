package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.48 पुंयोगादाख्यायाम्: गणकी, the wife of a गणक; शूद्री. The wife of one named with पालक is गोपालिका, those of ज्येष्ठ, कनिष्ठ, मध्यम are ज्येष्ठा …, and the goddess of सूर्य is सूर्या by चाप् (4.1.74 has that affix). */
object PumyogadAkhyayamSutra : StriAffixSutra(
    "4.1.48", "पुंयोगादाख्यायाम्",
    "पुरुष के योग से स्त्री में प्रयुक्त पुंवाचक शब्द से ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.4", "4.1.15", "4.1.73"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.PUMYOGA) && stem.endsInA() && !stem.headIs("पालक") && !stem.isIn("ज्येष्ठ", "कनिष्ठ", "मध्यम") && !(stem.isIn("सूर्य") && state.says(DerivationalEnvironment.STRI_VISHESHA))
}
