package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.75 अन्येभ्योऽपि दृश्यन्ते: सुशर्मन्, प्रातरित्वन्, विजावन्, अग्रेगावन्, रेष्, धीवन्, पीवन्. दृश्यन्ते leaves the rest to usage: for another root not in आ the speaker states which of the four the word has. */
object AnyebhyoApiDrshyanteSutra : KrtAffixSutra(
    "3.2.75", "अन्येभ्योऽपि दृश्यन्ते",
    "अन्य धातुओं से भी प्रयोगानुसार मनिन्, क्वनिप्, वनिप् और विच् देखे जाते हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("मनिँन्", "क्वनिँप्", "वनिँप्", "विच्"),
) {
    override fun applies(it: KrtAsk) = given(it) != null

    override fun affixesFor(ask: KrtAsk): List<String> = listOf(requireNotNull(given(ask)))

    private fun given(it: KrtAsk): String? = when {
        it.affix != null && !it.endsInA -> it.affix.takeIf { affix -> affix in affixes }
        it.root("शॄ") && it.pre == "सु" -> "मनिँन्"
        it.root("इ") && it.up("प्रातर्") -> "क्वनिँप्"
        it.root("जन्") && it.pre == "वि" || it.root("गम्") && it.up("अग्रे") -> "वनिँप्"
        it.root("रिष्") && it.upapada == null && it.pres.isEmpty() -> "विच्"
        it.root("धा", "पा") && it.affix == "क्वनिँप्" && it.upapada == null && it.pres.isEmpty() -> "क्वनिँप्"
        else -> null
    }
}
