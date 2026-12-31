package dev.panini.unadipatha.adhyaya1

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.dhatupatha.adadi.VaaDhatu
import dev.panini.dhatupatha.bhvadi.JiDhatu
import dev.panini.dhatupatha.bhvadi.PaaDhatu
import dev.panini.dhatupatha.bhvadi.SvadDhatu
import dev.panini.dhatupatha.svadi.AshDhatu
import dev.panini.dhatupatha.svadi.MiDhatu
import dev.panini.dhatupatha.svadi.SadhDhatu
import dev.panini.dhatupatha.tanadi.KruDhatu
import dev.panini.shiksha.Artha
import dev.panini.shiksha.Samjna
import dev.panini.unadipatha.UnadiSutra
import dev.panini.unadipatha.UnadiWord

// 1.1: कृवापाजिमिस्वदिसाध्यशूभ्य उण्
object KrvaPajiMiSvadisadhyashubhyoUnSutra : UnadiSutra(
    number = "1.1",
    text = "कृवापाजिमिस्वदिसाध्यशूभ्य उण्",
    roots = setOf(
        KruDhatu(), VaaDhatu(), PaaDhatu(), JiDhatu(),
        MiDhatu(), SvadDhatu(), SadhDhatu(), AshDhatu()
    ),
    pratyaya = "उण्",
    pratyayaSurface = "उ",
    itMarkers = setOf(ItMarker.NIT),
    rootSamjnaMap = mapOf(
        "कृ" to Samjna.Rudhi("कारु"),
        "वा" to Samjna.Rudhi("वायु"),
        "पा" to Samjna.Rudhi("पायु"),
        "स्वद्" to Samjna.Rudhi("स्वादु"),
        "साध्" to Samjna.Rudhi("साधु"),
        "अश्" to Samjna.Rudhi("आशु")
    ),
    meaning = Artha.Karaka.KARTA,
    hindiExplanation = "कृ, वा, पा, जि, मि, स्वद्, साध् और अश् धातुओं के बाद उण् प्रत्यय होता है। " +
        "ण् इत्संज्ञक होकर लुप्त होता है और उ शेष रहता है। इससे क्रमशः कारु, वायु, पायु, जायु, मायु, स्वादु, साधु और आशु जैसे शब्द सिद्ध होते हैं।"
) {
    override val words: List<UnadiWord> = listOf(
        UnadiWord("08.0010", "कृ", "कारु", "शिल्पी", setOf(Linga.PUMS)),
        UnadiWord("02.0045", "वा", "वायु", "वायु", setOf(Linga.PUMS)),
        UnadiWord("01.1074", "पा", "पायु", "गुदा", setOf(Linga.PUMS)),
        UnadiWord("01.0642", "जि", "जायु", "औषध", setOf(Linga.PUMS)),
        UnadiWord("05.0004", "मि", "मायु", "पित्त", setOf(Linga.PUMS), stem = "मा"),
        UnadiWord("01.0018", "स्वद्", "स्वादु", "स्वादिष्ठ", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("05.0019", "साध्", "साधु", "सज्जन", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("05.0020", "अश्", "आशु", "शीघ्र", setOf(Linga.NAPUMSAKA)),
        UnadiWord("05.0020", "अश्", "आशु", "एक धान", setOf(Linga.PUMS)),
    )
}
