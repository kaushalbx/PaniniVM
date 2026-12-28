package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.56 आढ्यसुभगस्थूलपलितनग्नान्धप्रियेषु च्व्यर्थेष्वच्वौ कृञः करणे ख्युन्: आढ्यङ्करण, सुभगङ्करण. */
object AdhyasubhagaKhyunSutra : KrtAffixSutra(
    "3.2.56", "आढ्यसुभगस्थूलपलितनग्नान्धप्रियेषु च्व्यर्थेष्वच्वौ कृञः करणे ख्युन्",
    "आढ्य आदि च्व्यर्थ उपपद रहते करण में कृ से ख्युन् होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA),
    affixes = listOf("ख्युन्"),
) {
    override fun applies(it: KrtAsk) = it.up("आढ्य", "सुभग", "स्थूल", "पलित", "नग्न", "अन्ध", "प्रिय") && it.root("कृ") && it.says(CVYARTHA)
}
