package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.13 ईश्वरे तोसुन्कसुनौ: ईश्वरोऽभिचरितोः, ईश्वरो विलिखः, ईश्वरो वितृदः. */
object IshvareTosunkasunauSutra : KrtAffixSutra(
    "3.4.13", "ईश्वरे तोसुन्कसुनौ",
    "वेद में ईश्वर शब्द के योग में तुमर्थ में तोसुन् और कसुन् होते हैं।",
    senses = setOf(DerivationalMeaning.TUMARTHA),
    affixes = listOf("तोसुन्", "कसुन्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.CHANDAS) && it.says(DerivationalEnvironment.ISHVARA_YOGA)
}
