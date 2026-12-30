package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.130 क्रतौ कुण्डपाय्यसंचाय्यौ: कुण्डेन पीयतेऽस्मिन् सोम इति कुण्डपाय्यः; संचीयतेऽस्मिन् संचाय्यः; otherwise कुण्डपानम्, संचेयम्. */
object KratauKundapayyaSutra : KrtAffixSutra(
    "3.1.130", "क्रतौ कुण्डपाय्यसंचाय्यौ",
    "क्रतु अर्थ में कुण्डपाय्य और संचाय्य निपातित हैं।",
    senses = setOf(DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("यत्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.YAJNA_VISHAYA) && (it.root("पा") && it.up("कुण्ड") || it.root("चि") && it.pre == "सम्")
    override fun readyForm(ask: KrtAsk) = if (ask.root("पा")) "कुण्डपाय्य" else "संचाय्य"
}
