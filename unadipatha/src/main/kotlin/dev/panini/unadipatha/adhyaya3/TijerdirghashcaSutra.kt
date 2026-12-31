package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.18 तिजेर्दीर्घश्च: तीक्ष्ण. */
object TijerdirghashcaSutra : UnadiShabdaSutra(
    number = "3.18", text = "तिजेर्दीर्घश्च", pratyaya = "क्स्न", surface = "स्न",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के स्वर को दीर्घ होता है।",
    words = listOf(
        UnadiWord("01.1126", "तिज्", "तीक्ष्ण", "तेज", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "तीज्"),
    ),
)
