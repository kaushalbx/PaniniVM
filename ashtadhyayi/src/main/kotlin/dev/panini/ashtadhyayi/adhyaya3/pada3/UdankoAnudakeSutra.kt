package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.123 उदङ्कोऽनुदके: तैलोदङ्क. */
object UdankoAnudakeSutra : KrtAffixSutra(
    "3.3.123", "उदङ्कोऽनुदके",
    "जल-विषय न हो तो उदङ्क निपातन है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA, DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "उद्" && it.root("अञ्च्") && it.says(ANUDAKA)

    override fun rootForm(ask: KrtAsk): String? = "अङ्क्"
}
