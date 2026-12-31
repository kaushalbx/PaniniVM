package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.73 भृञ ऊच्च: भूरिज्. */
object BhrnaUccaSutra : UnadiShabdaSutra(
    number = "2.73", text = "भृञ ऊच्च", pratyaya = "इजि", surface = "इज्",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के ऋ को ऊ होता है।",
    words = listOf(
        UnadiWord("01.1045", "भृ", "भूरिज्", "भूमि", setOf(Linga.STRI), stem = "भूर्"),
    ),
)
