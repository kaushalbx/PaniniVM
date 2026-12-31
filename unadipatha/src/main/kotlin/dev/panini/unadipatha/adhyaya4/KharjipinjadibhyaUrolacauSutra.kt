package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.90 खर्जिपिञ्जादिभ्य ऊरोलचौ: खर्जूर, कर्पूर, वल्लूर, पिञ्जूल. */
object KharjipinjadibhyaUrolacauSutra : UnadiShabdaSutra(
    number = "4.90", text = "खर्जिपिञ्जादिभ्य ऊरोलचौ", pratyaya = "ऊर्, उलच्", surface = "ऊर",
    note = "खर्ज् आदि से ऊर और पिञ्ज् आदि से उलच् होता है।",
    words = listOf(
        UnadiWord("01.0261", "खर्ज्", "खर्जूर", "खजूर", setOf(Linga.PUMS)),
        UnadiWord("01.0866", "कृप्", "कर्पूर", "कपूर", setOf(Linga.PUMS, Linga.NAPUMSAKA), stem = "कर्प्"),
        UnadiWord("01.0565", "वल्ल्", "वल्लूर", "सूखा मांस", setOf(Linga.NAPUMSAKA)),
        UnadiWord("02.0020", "पिञ्ज्", "पिञ्जूल", "कुश की बत्ती", setOf(Linga.NAPUMSAKA), affix = UnadiRootPratyaya("ऊलच्", "ऊल", setOf(ItMarker.CIT))),
        UnadiWord("01.0154", "लङ्ग्", "लाङ्गूल", "पूँछ", setOf(Linga.NAPUMSAKA), stem = "लाङ्ग्", affix = UnadiRootPratyaya("ऊलच्", "ऊल", setOf(ItMarker.CIT))),
        UnadiWord("04.0125", "कुस्", "कुसूल", "कोठार", setOf(Linga.PUMS), affix = UnadiRootPratyaya("ऊलच्", "ऊल", setOf(ItMarker.CIT)), barred = setOf("7.3.84", "7.3.86"), inferred = true),
        UnadiWord("04.0099", "तम्", "ताम्बूल", "पान", setOf(Linga.NAPUMSAKA), stem = "ताम्ब्", affix = UnadiRootPratyaya("ऊलच्", "ऊल", setOf(ItMarker.CIT))),
        UnadiWord("09.0015", "शॄ", "शार्दूल", "बाघ", setOf(Linga.PUMS), stem = "शार्द्", affix = UnadiRootPratyaya("ऊलच्", "ऊल", setOf(ItMarker.CIT))),
        UnadiWord("05.0011", "दु", "दुकूल", "रेशमी वस्त्र", setOf(Linga.NAPUMSAKA), stem = "दुक्", affix = UnadiRootPratyaya("ऊलच्", "ऊल", setOf(ItMarker.CIT)), barred = setOf("7.3.84", "7.3.86"), inferred = true),
        UnadiWord("02.0037", "कु", "कुकूल", "भूसी की आग", setOf(Linga.NAPUMSAKA), stem = "कुक्", affix = UnadiRootPratyaya("ऊलच्", "ऊल", setOf(ItMarker.CIT)), barred = setOf("7.3.84", "7.3.86"), inferred = true),
    ),
)
