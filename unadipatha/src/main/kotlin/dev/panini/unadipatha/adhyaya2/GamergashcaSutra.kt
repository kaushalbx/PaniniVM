package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.78 गमेर्गश्च: गगन. */
object GamergashcaSutra : UnadiShabdaSutra(
    number = "2.78", text = "गमेर्गश्च", pratyaya = "युच्", surface = "अन",
    itMarkers = setOf(ItMarker.CIT),
    note = "म् को ग् आदेश होता है।",
    words = listOf(
        UnadiWord("01.1137", "गम्", "गगन", "आकाश", setOf(Linga.NAPUMSAKA), stem = "गग्"),
    ),
)
