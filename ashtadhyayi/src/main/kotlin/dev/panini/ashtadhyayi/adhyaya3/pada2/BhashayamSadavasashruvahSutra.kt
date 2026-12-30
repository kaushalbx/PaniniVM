package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.108 भाषायां सदवसश्रुवः: उपसेदिवान् कौत्सः पाणिनिम्, अनूषिवान्, उपशुश्रुवान्. */
object BhashayamSadavasashruvahSutra : KrtAffixSutra(
    "3.2.108", "भाषायां सदवसश्रुवः",
    "लौकिक भाषा में सद्, वस्, श्रु से लिट् के स्थान पर विकल्प से क्वसु होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("क्वसुँ"),
) {
    override fun applies(it: KrtAsk) = it.affix == "क्वसुँ" && it.root("सद्", "वस्", "श्रु")
}
