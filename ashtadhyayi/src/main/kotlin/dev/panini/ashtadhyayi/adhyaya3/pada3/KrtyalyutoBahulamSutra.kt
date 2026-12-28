package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 3.3.113 कृत्यल्युटो बहुलम्: स्नानीय (powder to bathe with), दानीय (one to give to), राजभोजन (rice, the king’s food), प्रपतन; and by the same बहुलम् other
 * kṛt affixes, पादहारक, गलेचोपक. Usage says which words there are: the Kāśikā’s are known here, and for any other the speaker states the affix.
 */
object KrtyalyutoBahulamSutra : KrtAffixSutra(
    "3.3.113", "कृत्यल्युटो बहुलम्",
    "कृत्य और ल्युट् बहुल रूप से अन्य अर्थों में भी होते हैं।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA, DerivationalMeaning.KARMAN_ARTHA, DerivationalMeaning.SAMPRADANA_ARTHA, DerivationalMeaning.APADANA_ARTHA,
        DerivationalMeaning.ADHIKARANA_ARTHA, DerivationalMeaning.KARTR),
    affixes = listOf("तव्यत्", "अनीयर्", "यत्", "ण्यत्", "ल्युट्", "ण्वुल्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = given(it) != null

    override fun affixesFor(ask: KrtAsk): List<String> = listOf(requireNotNull(given(ask)))

    private fun given(it: KrtAsk): String? = when {
        it.affix != null -> it.affix.takeIf { affix -> when (affix) {
            "यत्" -> it.endsInVowelNotR // 3.1.97
            "ण्यत्" -> it.endsIn(dev.panini.shiksha.Svara.R) || it.endsIn(dev.panini.shiksha.Svara.RR) // 3.1.124
            else -> affix in affixes
        } }
        it.meaning == DerivationalMeaning.KARANA_ARTHA -> "अनीयर्".takeIf { _ -> it.root("स्ना") }
        it.meaning == DerivationalMeaning.SAMPRADANA_ARTHA -> "अनीयर्".takeIf { _ -> it.root("दा") }
        it.meaning == DerivationalMeaning.APADANA_ARTHA -> "ल्युट्".takeIf { _ -> it.pre == "प्र" && it.root("पत्", "स्कन्द्") }
        it.meaning != DerivationalMeaning.KARMAN_ARTHA -> null
        it.up("राजन्") && (it.root("भुज्") || it.root("छद्") && it.pre == "आङ्" && it.nic) -> "ल्युट्"
        it.up("पाद") && it.root("हृ") || it.up("गले") && it.root("चुप्") && it.nic -> "ण्वुल्"
        else -> null
    }
}
