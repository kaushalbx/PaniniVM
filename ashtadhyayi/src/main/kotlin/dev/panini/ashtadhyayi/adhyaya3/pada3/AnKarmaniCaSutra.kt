package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.3.12 अण् कर्मणि च: काण्डलावो व्रजति, गोदायो व्रजति, अश्वदायो व्रजति. */
object AnKarmaniCaSutra : KrtAffixSutra(
    "3.3.12", "अण् कर्मणि च",
    "क्रियार्थ क्रिया और कर्म उपपद रहते अण् होता है।",
    senses = setOf(DerivationalMeaning.TUMARTHA),
    affixes = listOf("अण्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.says(DerivationalEnvironment.KRIYARTHA)
}
