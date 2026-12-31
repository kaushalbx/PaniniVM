package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.45 भुवः कित्: भूमि. */
object BhuvahKitSutra : UnadiShabdaSutra(
    number = "4.45", text = "भुवः कित्", pratyaya = "मि", surface = "मि",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("01.0001", "भू", "भूमि", "पृथ्वी", setOf(Linga.STRI)),
    ),
)
