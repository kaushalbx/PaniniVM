package dev.panini.unadipatha.adhyaya1

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.dhatupatha.kryadi.ShrDhatu
import dev.panini.shiksha.Samjna
import dev.panini.unadipatha.UnadiSutra
import dev.panini.unadipatha.UnadiWord

// 1.4: किञ्जरयोः श्रिणः
object KimJarayohShrinahSutra : UnadiSutra(
    number = "1.4",
    text = "किञ्जरयोः श्रिणः",
    roots = setOf(ShrDhatu()),
    pratyaya = "ञुण्",
    pratyayaSurface = "उ",
    itMarkers = setOf(ItMarker.NYIT, ItMarker.NIT),
    rootSamjnaMap = mapOf(
        "शॄ" to Samjna.Rudhi("किंशारु"),
        "जॄ" to Samjna.Rudhi("जरायु"),
    ),
    rootReferences = setOf("जॄ"),
    hindiExplanation = "‘किम्’ उपपद के साथ शॄ धातु तथा जॄ धातु के बाद ञुण् प्रत्यय होता है। ञ् और ण् इत्संज्ञक होकर लुप्त होते हैं तथा उ शेष रहता है। " +
        "शॄ से किंशारु और जॄ से जरायु शब्द सिद्ध होते हैं; जरायु का अर्थ गर्भाशय को ढकने वाली झिल्ली है।",
) {
    override val words: List<UnadiWord> = listOf(
        UnadiWord("09.0015", "शॄ", "किंशारु", "धान का टूँड़, बाण", setOf(Linga.PUMS), before = "किम्"),
        UnadiWord("02.0040", "इ", "जरायु", "गर्भाशय", setOf(Linga.PUMS), before = "जरा"),
    )
}
