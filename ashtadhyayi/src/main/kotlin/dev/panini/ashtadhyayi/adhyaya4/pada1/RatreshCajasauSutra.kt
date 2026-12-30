package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.31 रात्रेश्चाजसौ: रात्री in a name or in the Veda, but रात्रयः before जस्. */
object RatreshCajasauSutra : StriAffixSutra(
    "4.1.31", "रात्रेश्चाजसौ",
    "संज्ञा और छन्द में रात्रि से ङीप् होता है, जस् परे न हो तो।",
    "ङीप्", blocks = setOf("4.1.45"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        (state.says(DerivationalEnvironment.SAMJNA_VISHAYA) || state.says(DerivationalEnvironment.CHANDAS)) && stem.isIn("रात्रि")
}
