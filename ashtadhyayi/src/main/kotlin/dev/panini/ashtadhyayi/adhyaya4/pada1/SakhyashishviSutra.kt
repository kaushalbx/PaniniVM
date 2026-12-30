package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.62 सख्यशिश्वीति भाषायाम्: सखी and अशिश्वी in common speech. */
object SakhyashishviSutra : StriAffixSutra(
    "4.1.62", "सख्यशिश्वीति भाषायाम्",
    "भाषा में सखी और अशिश्वी निपातन हैं।",
    "ङीष्",
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("सखि", "अशिशु") && !state.says(DerivationalEnvironment.CHANDAS)
}
