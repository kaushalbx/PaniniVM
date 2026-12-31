package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.121 दिवः कित्: दिवस. */
object DivahKitSutra : UnadiShabdaSutra(
    number = "3.121", text = "दिवः कित्", pratyaya = "असच्", surface = "अस",
    itMarkers = setOf(ItMarker.KIT, ItMarker.CIT),
    words = listOf(
        UnadiWord("04.0001", "दिव्", "दिवस", "दिन", setOf(Linga.PUMS, Linga.NAPUMSAKA)),
    ),
)
