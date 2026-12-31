package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.36 ध्मो धम च: धमक. */
object DhmoDhamaCaSutra : UnadiShabdaSutra(
    number = "2.36", text = "ध्मो धम च", pratyaya = "क्वुन्", surface = "अक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "ध्मा को धम आदेश होता है।",
    words = listOf(
        UnadiWord("01.1076", "ध्मा", "धमक", "लोहार", setOf(Linga.PUMS), stem = "धम्"),
    ),
)
