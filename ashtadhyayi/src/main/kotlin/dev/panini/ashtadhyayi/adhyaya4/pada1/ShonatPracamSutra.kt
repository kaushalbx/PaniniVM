package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.43 शोणात् प्राचाम्: शोणी or शोणा. */
object ShonatPracamSutra : StriAffixSutra(
    "4.1.43", "शोणात् प्राचाम्",
    "पूर्वदेशीय आचार्यों के मत में शोण से ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.4", "4.1.40"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("शोण")
}
