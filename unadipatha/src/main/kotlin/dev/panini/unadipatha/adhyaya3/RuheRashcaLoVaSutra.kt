package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.94 रुहे रश्च लो वा: रोहित, लोहित. */
object RuheRashcaLoVaSutra : UnadiShabdaSutra(
    number = "3.94", text = "रुहे रश्च लो वा", pratyaya = "इतन्", surface = "इत",
    itMarkers = setOf(ItMarker.N),
    note = "र् को विकल्प से ल् होता है।",
    words = listOf(
        UnadiWord("01.0995", "रुह्", "रोहित", "मृग, मछली", setOf(Linga.PUMS)),
        UnadiWord("01.0995", "रुह्", "लोहित", "लाल, रक्त", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "लुह्"),
    ),
)
