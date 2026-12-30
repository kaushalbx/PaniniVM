package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.117 विपूयविनीयजित्या मुञ्जकल्कहलिषु: विपूयो मुञ्जः, विनीयः कल्कः, जित्यो हलिः; otherwise विपव्यम्, विनेयम्, जेयम्. */
object VipuyaviniyajityaSutra : KrtAffixSutra(
    "3.1.117", "विपूयविनीयजित्या मुञ्जकल्कहलिषु",
    "मुञ्ज, कल्क, हलि अर्थ में वि-पू, वि-नी, जि से क्यप् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("क्यप्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.MUNJADI) && (it.pre == "वि" && it.root("पू", "नी") || it.pres.isEmpty() && it.root("जि"))
}
