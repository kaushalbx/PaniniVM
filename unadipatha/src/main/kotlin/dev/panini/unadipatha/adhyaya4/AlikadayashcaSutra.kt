package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.25 अलीकादयश्च: अलीक, व्यलीक, वलीक. */
object AlikadayashcaSutra : UnadiShabdaSutra(
    number = "4.25", text = "अलीकादयश्च", pratyaya = "कीकच्", surface = "ईक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT),
    nipatita = true,
    words = listOf(
        UnadiWord("01.0593", "अल्", "अलीक", "मिथ्या", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI)),
        UnadiWord("01.0593", "अल्", "व्यलीक", "अप्रिय, खेद", setOf(Linga.NAPUMSAKA), before = "वि"),
        UnadiWord("01.0564", "वल्", "वलीक", "छप्पर का किनारा", setOf(Linga.PUMS, Linga.NAPUMSAKA)),
    ),
)
