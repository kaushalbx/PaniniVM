package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.97 सप्तम्यां जनेर्डः: उपसरज, मन्दुरज. */
object SaptamyamJanerDahSutra : KrtAffixSutra(
    "3.2.97", "सप्तम्यां जनेर्डः",
    "भूत में सप्तम्यन्त उपपद रहते जन् से ड होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("ड"),
) {
    override fun applies(it: KrtAsk) = it.adhikarana && it.root("जन्")

    // 6.3.63 ङ्यापोः संज्ञाछन्दसोर्बहुलम्
    override fun upapadaForm(ask: KrtAsk): String? = if (ask.up("मन्दुरा")) "मन्दुर" else null
}
