package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.57 सहनञ्विद्यमानपूर्वाच्च: सकेशा, अकेशा, विद्यमाननासिका. */
object SahananvidyamanaSutra : StriNishedhaSutra(
    "4.1.57", "सहनञ्विद्यमानपूर्वाच्च",
    "सह, नञ् और विद्यमान पूर्वपद हों तो स्वाङ्गान्त से ङीष् नहीं होता।",
    forbids = setOf("4.1.54", "4.1.55"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.SVANGA) && stem.purvapadaUpadesha in setOf("सह", "नञ्", "विद्यमान")
}
