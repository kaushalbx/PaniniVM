package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.26 संख्याव्ययादेर्ङीप्: द्व्यूध्नी, अत्यूध्नी; the word sounds as with ङीष् and differs in accent. */
object SankhyavyayaderNipSutra : StriAffixSutra(
    "4.1.26", "संख्याव्ययादेर्ङीप्",
    "संख्या या अव्यय से आरम्भ ऊधस् अन्त बहुव्रीहि से ङीप् होता है।",
    "ङीप्", blocks = setOf("4.1.25", "4.1.5", "4.1.12", "4.1.13", "4.1.28"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.headIs("ऊधस्") && stem.varnas.lastOrNull() == Vyanjana.NA && state.says(DerivationalEnvironment.BAHUVRIHI) &&
            (stem.purvapadaUpadesha in setOf("द्वि", "त्रि", "चतुर्", "पञ्चन्", "षष्", "सप्तन्", "अष्टन्", "नवन्", "दशन्", "द्विविध", "त्रिविध") || stem.purvapadaUpadesha in setOf("अति", "निस्", "निर्"))
}
