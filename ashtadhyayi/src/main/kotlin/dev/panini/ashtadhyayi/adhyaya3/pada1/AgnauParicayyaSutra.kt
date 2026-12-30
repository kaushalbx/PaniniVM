package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.131 अग्नौ परिचाय्योपचाय्यसमूह्याः: otherwise परिचेयम्, उपचेयम्, संवाह्यम्. */
object AgnauParicayyaSutra : KrtAffixSutra(
    "3.1.131", "अग्नौ परिचाय्योपचाय्यसमूह्याः",
    "अग्नि अर्थ में परिचाय्य, उपचाय्य, समूह्य निपातित हैं।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("ण्यत्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.AGNI_AKHYA) && word(it) != null
    private fun word(it: KrtAsk) = when {
        it.root("चि") && it.pre == "परि" -> "परिचाय्य"
        it.root("चि") && it.pre == "उप" -> "उपचाय्य"
        it.root("वह्") && it.pre == "सम्" -> "समूह्य"
        else -> null
    }

    override fun readyForms(ask: KrtAsk) = listOfNotNull(word(ask))
}
