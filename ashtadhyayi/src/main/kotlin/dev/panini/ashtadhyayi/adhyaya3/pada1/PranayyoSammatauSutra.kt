package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.128 प्रणाय्योऽसंमतौ: प्रणाय्यश्चोरः; otherwise प्रणेयः. */
object PranayyoSammatauSutra : KrtAffixSutra(
    "3.1.128", "प्रणाय्योऽसंमतौ",
    "असंमत अर्थ में प्र-नी से ण्यत् निपातित है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("ण्यत्"),
) {
    override fun applies(it: KrtAsk) = it.root("नी") && it.pre == "प्र" && it.says(DerivationalEnvironment.ASAMMATI)
    override fun readyForm(ask: KrtAsk) = "प्रणाय्य"
}
