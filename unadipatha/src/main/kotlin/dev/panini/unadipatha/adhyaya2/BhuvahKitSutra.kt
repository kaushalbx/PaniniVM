package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.112 भुवः कित्: भुविस्. */
object BhuvahKitSutra : UnadiShabdaSutra(
    number = "2.112", text = "भुवः कित्", pratyaya = "इसिन्", surface = "इस्",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("01.0001", "भू", "भुविस्", "समुद्र", setOf(Linga.PUMS), stem = "भुव्"),
    ),
)
