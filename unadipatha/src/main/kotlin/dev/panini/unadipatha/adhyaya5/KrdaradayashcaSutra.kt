package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.41 कृदरादयश्च: कृदर, मृदर, सृदर. */
object KrdaradayashcaSutra : UnadiShabdaSutra(
    number = "5.41", text = "कृदरादयश्च", pratyaya = "अल्", surface = "अर",
    itMarkers = setOf(ItMarker.LIT),
    nipatita = true,
    words = listOf(
        UnadiWord("08.0010", "कृ", "कृदर", "कोठार", setOf(Linga.PUMS), stem = "कृद्", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("06.0139", "मृ", "मृदर", "क्रीड़ा", setOf(Linga.NAPUMSAKA), stem = "मृद्", barred = setOf("7.3.84", "7.3.86")),
        UnadiWord("01.1085", "सृ", "सृदर", "साँप", setOf(Linga.PUMS), stem = "सृद्", barred = setOf("7.3.84", "7.3.86")),
    ),
)
