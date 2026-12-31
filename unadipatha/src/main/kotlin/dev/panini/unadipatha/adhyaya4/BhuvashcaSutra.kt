package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.8 भुवश्च: भाविन्. */
object BhuvashcaSutra : UnadiShabdaSutra(
    number = "4.8", text = "भुवश्च", pratyaya = "इनि", surface = "इन्",
    itMarkers = setOf(ItMarker.NIT),
    words = listOf(
        UnadiWord("01.0001", "भू", "भाविन्", "होने वाला", setOf(Linga.PUMS)),
    ),
)
