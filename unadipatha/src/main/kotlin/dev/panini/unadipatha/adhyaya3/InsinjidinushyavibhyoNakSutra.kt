package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.2 इण्सिञ्जिदीङुष्यविभ्यो नक्: इन, सिन, जिन, दीन. */
object InsinjidinushyavibhyoNakSutra : UnadiShabdaSutra(
    number = "3.2", text = "इण्सिञ्जिदीङुष्यविभ्यो नक्", pratyaya = "नक्", surface = "न",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("02.0040", "इ", "इन", "सूर्य, राजा, स्वामी", setOf(Linga.PUMS)),
        UnadiWord("05.0002", "सि", "सिन", "काना", setOf(Linga.PUMS)),
        UnadiWord("01.0642", "जि", "जिन", "अर्हत्", setOf(Linga.PUMS)),
        UnadiWord("04.0029", "दी", "दीन", "दीन", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("01.0792", "उष्", "उष्ण", "गरम", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("01.0684", "अव्", "ऊन", "कम", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "ऊ"),
    ),
)
