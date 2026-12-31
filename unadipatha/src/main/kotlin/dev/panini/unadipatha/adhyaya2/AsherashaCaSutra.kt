package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.76 अशेरश च: रशना. */
object AsherashaCaSutra : UnadiShabdaSutra(
    number = "2.76", text = "अशेरश च", pratyaya = "युच्", surface = "अन",
    itMarkers = setOf(ItMarker.CIT),
    note = "अश् को रश् आदेश होता है।",
    words = listOf(
        UnadiWord("05.0020", "अश्", "रशना", "करधनी", setOf(Linga.STRI), stem = "रश्"),
    ),
)
