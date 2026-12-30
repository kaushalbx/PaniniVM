package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.69 ऊरूत्तरपदादौपम्ये: करभोरू, with thighs like the edge of a hand; but वृत्तोरु. */
object UruttarapadadAupamyeSutra : StriAffixSutra(
    "4.1.69", "ऊरूत्तरपदादौपम्ये",
    "उपमा गम्यमान हो तो ऊरु उत्तरपद वाले से ऊङ् होता है।",
    "ऊङ्",
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.headIs("ऊरु") && state.says(DerivationalEnvironment.UPAMA)
}
