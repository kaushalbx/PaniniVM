package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.24 प्राचां नगरान्ते: सौह्मनागरः, पौण्ड्रनागरः; of the north माद्रनगरः. */
object PracamNagaranteSutra : UttarapadaVrddhiSutra(
    "7.3.24", "प्राचां नगरान्ते",
    "पूर्व देश के नगरान्त शब्द में दोनों पदों के आदि अच् को वृद्धि होती है।",
) {
    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = later(stem, listOf("नगर"))?.takeIf { state.says(PRACYA_DESHA) }?.let { MemberVrddhi(it, *BOTH) }
}
