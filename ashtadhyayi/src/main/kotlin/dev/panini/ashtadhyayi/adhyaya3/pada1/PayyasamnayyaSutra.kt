package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.129 पाय्यसांनाय्यनिकाय्यधाय्या मानहविर्निवाससामिधेनीषु: पाय्यं मानम्, सांनाय्यं हविः, निकाय्यो निवासः, धाय्या सामिधेनी; otherwise मेयम्, संनेयम्, निचेयम्, धेयम्. */
object PayyasamnayyaSutra : KrtAffixSutra(
    "3.1.129", "पाय्यसांनाय्यनिकाय्यधाय्या मानहविर्निवाससामिधेनीषु",
    "मान, हवि, निवास और सामिधेनी अर्थ में पाय्य, सांनाय्य, निकाय्य, धाय्या निपातित हैं।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("ण्यत्"),
) {
    override fun applies(it: KrtAsk) = word(it) != null
    private fun word(it: KrtAsk) = when {
        it.root("मा") && it.pres.isEmpty() && it.says(DerivationalEnvironment.MANA) -> "पाय्य"
        it.root("नी") && it.pre == "सम्" && it.says(DerivationalEnvironment.HAVIS) -> "सांनाय्य"
        it.root("चि") && it.pre == "नि" && it.says(DerivationalEnvironment.NIVASA_CITI_SHARIRA) -> "निकाय्य"
        it.root("धा") && it.pres.isEmpty() && it.says(DerivationalEnvironment.SAMIDHENI) -> "धाय्या"
        else -> null
    }

    override fun readyForms(ask: KrtAsk) = listOfNotNull(word(ask))
}
