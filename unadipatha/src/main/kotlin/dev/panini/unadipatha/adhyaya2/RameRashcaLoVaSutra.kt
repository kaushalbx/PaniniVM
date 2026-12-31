package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.34 रमे रश्च लो वा: रमक, लमक. */
object RameRashcaLoVaSutra : UnadiShabdaSutra(
    number = "2.34", text = "रमे रश्च लो वा", pratyaya = "क्वुन्", surface = "अक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "र् को विकल्प से ल् होता है।",
    words = listOf(
        UnadiWord("01.0953", "रम्", "रमक", "विलासी", setOf(Linga.PUMS)),
        UnadiWord("01.0953", "रम्", "लमक", "विलासी", setOf(Linga.PUMS), stem = "लम्"),
    ),
)
