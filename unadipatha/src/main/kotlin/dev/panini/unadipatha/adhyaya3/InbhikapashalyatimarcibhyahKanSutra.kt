package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.43 इण्भीकापाशल्यतिमर्चिभ्यः कन्: एक, भेक, काक, पाक. */
object InbhikapashalyatimarcibhyahKanSutra : UnadiShabdaSutra(
    number = "3.43", text = "इण्भीकापाशल्यतिमर्चिभ्यः कन्", pratyaya = "कन्", surface = "क",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("02.0040", "इ", "एक", "एक, मुख्य", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("03.0002", "भी", "भेक", "मेढक", setOf(Linga.PUMS)),
        UnadiWord("01.1064", "कै", "काक", "कौआ", setOf(Linga.PUMS), stem = "का"),
        UnadiWord("01.1074", "पा", "पाक", "बालक", setOf(Linga.PUMS)),
        UnadiWord("01.0563", "शल्", "शल्क", "टुकड़ा", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.0038", "अत्", "अत्क", "पथिक", setOf(Linga.PUMS)),
        UnadiWord("10.0151", "मर्च्", "मर्क", "शरीर की वायु", setOf(Linga.PUMS), stem = "मर्क्", surface = "अ"),
    ),
)
