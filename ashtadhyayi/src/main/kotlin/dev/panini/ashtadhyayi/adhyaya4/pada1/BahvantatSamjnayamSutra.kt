package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.67 बाह्वन्तात् संज्ञायाम्: भद्रबाहू as a name; otherwise वृत्तबाहु. */
object BahvantatSamjnayamSutra : StriAffixSutra(
    "4.1.67", "बाह्वन्तात् संज्ञायाम्",
    "संज्ञा में बाहु अन्त वाले से ऊङ् होता है।",
    "ऊङ्",
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.headIs("बाहु") && state.says(DerivationalEnvironment.SAMJNA_VISHAYA)
}
