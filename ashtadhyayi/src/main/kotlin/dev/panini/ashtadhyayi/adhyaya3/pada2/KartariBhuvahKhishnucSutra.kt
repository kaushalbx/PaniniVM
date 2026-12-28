package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.57 कर्तरि भुवः खिष्णुच्खुकञौ: आढ्यम्भावुक. */
object KartariBhuvahKhishnucSutra : KrtAffixSutra(
    "3.2.57", "कर्तरि भुवः खिष्णुच्खुकञौ",
    "आढ्य आदि च्व्यर्थ उपपद रहते कर्ता में भू से खिष्णुच् और खुकञ् होते हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खिष्णुच्", "खुकञ्"),
) {
    override fun applies(it: KrtAsk) = it.up("आढ्य", "सुभग", "स्थूल", "पलित", "नग्न", "अन्ध", "प्रिय") && it.root("भू") && it.says(CVYARTHA)
}
