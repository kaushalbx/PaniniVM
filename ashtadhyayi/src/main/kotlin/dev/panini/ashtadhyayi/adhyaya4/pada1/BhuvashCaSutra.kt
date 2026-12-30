package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.47 भुवश्च: विभ्वी, प्रभ्वी, सम्भ्वी in the Veda; स्वयम्भू, with a long ऊ, has none. */
object BhuvashCaSutra : StriAffixSutra(
    "4.1.47", "भुवश्च",
    "छन्द में विभु, प्रभु, सम्भु से ङीष् होता है।",
    "ङीष्",
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.CHANDAS) && stem.isIn("विभु", "प्रभु", "सम्भु", "संभु")
}
