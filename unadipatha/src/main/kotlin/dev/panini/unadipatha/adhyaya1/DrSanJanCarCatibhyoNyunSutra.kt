package dev.panini.unadipatha.adhyaya1

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.dhatupatha.divadi.JanDhatu
import dev.panini.dhatupatha.kryadi.DrDhatu
import dev.panini.shiksha.Samjna
import dev.panini.unadipatha.UnadiSutra
import dev.panini.unadipatha.UnadiWord

// 1.3: दॄसनिजनिचरिचटिभ्यो ञुण्
object DrSanJanCarCatibhyoNyunSutra : UnadiSutra(
    number = "1.3",
    text = "दॄसनिजनिचरिचटिभ्यो ञुण्",
    roots = setOf(DrDhatu(), JanDhatu()),
    rootReferences = setOf("सन्", "चर्", "चट्"),
    pratyaya = "ञुण्",
    pratyayaSurface = "उ",
    itMarkers = setOf(ItMarker.NYIT, ItMarker.NIT),
    rootSamjnaMap = mapOf(
        "दॄ" to Samjna.Rudhi("दारु"),
        "सन्" to Samjna.Rudhi("सानु"),
        "जन्" to Samjna.Rudhi("जानु"),
        "चर्" to Samjna.Rudhi("चारु"),
        "चट्" to Samjna.Rudhi("चाटु"),
    ),
    hindiExplanation = "दॄ, सन्, जन्, चर् और चट् धातुओं के बाद ञुण् प्रत्यय होता है। ञ् और ण् इत्संज्ञक होकर लुप्त होते हैं तथा उ शेष रहता है। " +
        "इससे दारु, सानु, जानु, चारु और चाटु शब्द सिद्ध होते हैं।",
) {
    override val words: List<UnadiWord> = listOf(
        UnadiWord("09.0026", "दॄ", "दारु", "लकड़ी", setOf(Linga.NAPUMSAKA)),
        UnadiWord("08.0002", "सन्", "सानु", "पर्वत की चोटी", setOf(Linga.PUMS, Linga.NAPUMSAKA)),
        UnadiWord("04.0044", "जन्", "जानु", "घुटना", setOf(Linga.NAPUMSAKA), barred = setOf("7.3.35")),
        UnadiWord("01.0640", "चर्", "चारु", "सुन्दर", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("01.0330", "चट्", "चाटु", "प्रिय वचन", setOf(Linga.NAPUMSAKA)),
    )
}
