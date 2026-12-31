package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.1 छित्वरछत्वरधीवरपीवरमीवरचीवरतीवरनीवरगह्वरकट्वरसंयद्वराः: छित्वर, छत्वर, धीवर, पीवर. */
object ChitvarachatvaradhivarapivaramivaracivarativaranivaragahvarakatvarasamSutra : UnadiShabdaSutra(
    number = "3.1", text = "छित्वरछत्वरधीवरपीवरमीवरचीवरतीवरनीवरगह्वरकट्वरसंयद्वराः", pratyaya = "ष्वरच्", surface = "वर",
    itMarkers = setOf(ItMarker.SH, ItMarker.CIT),
    nipatita = true,
    words = listOf(
        UnadiWord("07.0003", "छिद्", "छित्वर", "धूर्त", setOf(Linga.PUMS), stem = "छित्", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("10.0370", "छद्", "छत्वर", "घर, कुंज", setOf(Linga.PUMS), stem = "छत्"),
        UnadiWord("03.0011", "धा", "धीवर", "मछुआरा", setOf(Linga.PUMS), stem = "धी", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.1074", "पा", "पीवर", "मोटा", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "पी", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("09.0004", "मी", "मीवर", "हिंसक", setOf(Linga.PUMS), stem = "मी", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("05.0005", "चि", "चीवर", "भिक्षु का वस्त्र", setOf(Linga.NAPUMSAKA), stem = "ची", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.1124", "तॄ", "तीवर", "एक जाति", setOf(Linga.PUMS), stem = "ती", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.1049", "नी", "नीवर", "संन्यासी", setOf(Linga.PUMS), stem = "नी", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.0736", "गाह्", "गह्वर", "गुफा", setOf(Linga.NAPUMSAKA), stem = "गह्"),
        UnadiWord("01.0331", "कट्", "कट्वर", "चटनी", setOf(Linga.NAPUMSAKA), stem = "कट्"),
        UnadiWord("01.1139", "यम्", "संयद्वर", "राजा", setOf(Linga.PUMS), stem = "यद्", before = "सम्"),
    ),
)
