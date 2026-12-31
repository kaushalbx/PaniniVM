package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.57 अशेर्लशश्च: लशुन. */
object AsherlashashcaSutra : UnadiShabdaSutra(
    number = "3.57", text = "अशेर्लशश्च", pratyaya = "उनन्", surface = "उन",
    itMarkers = setOf(ItMarker.N),
    note = "अश् को लश् आदेश होता है।",
    words = listOf(
        UnadiWord("09.0059", "अश्", "लशुन", "लहसुन", setOf(Linga.NAPUMSAKA), stem = "लश्"),
    ),
)
