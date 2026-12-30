package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.137 पाघ्राध्माधेट्दृशः शः: उत्पिबः, उज्जिघ्रः, उद्धमः, उद्धयः, उत्पश्यः; some have it without an upasarga too: पश्यः. Not घ्रा in a name: व्याघ्रः. */
object PaghradhmadhetdrshahShahSutra : KrtAffixSutra(
    "3.1.137", "पाघ्राध्माधेट्दृशः शः",
    "पा, घ्रा, ध्मा, धेट्, दृश् से श होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("श"),
) {
    override fun applies(it: KrtAsk) = it.upapada == null && !it.nic && (it.id in setOf("01.1074", "01.1075", "01.1076", "01.1050", "01.1143")) && (it.pres.isNotEmpty() || it.root("दृश्")) && !(it.root("घ्रा") && it.says(DerivationalEnvironment.SAMJNA))
}
