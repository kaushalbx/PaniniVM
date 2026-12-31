package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.8 तृहेः क्नो हलोपश्च: तृण. */
object TrhehKnoHalopashcaSutra : UnadiShabdaSutra(
    number = "5.8", text = "तृहेः क्नो हलोपश्च", pratyaya = "क्न", surface = "न",
    itMarkers = setOf(ItMarker.KIT),
    note = "ह् का लोप होता है।",
    words = listOf(
        UnadiWord("07.0018", "तृह्", "तृण", "घास", setOf(Linga.NAPUMSAKA), stem = "तृ"),
    ),
)
