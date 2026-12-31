package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.2 हनिकुषिनरिकाशिभ्यः कथन्: हथ, कुष्ठ, नीथ, रथ. */
object HanikushinarikashibhyahKathanSutra : UnadiShabdaSutra(
    number = "2.2", text = "हनिकुषिनरिकाशिभ्यः कथन्", pratyaya = "कथन्", surface = "थ",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("02.0002", "हन्", "हथ", "विषण्ण", setOf(Linga.PUMS), stem = "ह"),
        UnadiWord("09.0054", "कुष्", "कुष्ठ", "कोढ़", setOf(Linga.PUMS)),
        UnadiWord("01.1049", "नी", "नीथ", "नेता", setOf(Linga.PUMS)),
        UnadiWord("01.0953", "रम्", "रथ", "रथ", setOf(Linga.PUMS), stem = "र"),
        UnadiWord("01.0734", "काश्", "काष्ठ", "लकड़ी", setOf(Linga.NAPUMSAKA)),
    ),
)
