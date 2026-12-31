package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.187 कुषेर्लश्च: कुल्मल. */
object KusherlashcaSutra : UnadiShabdaSutra(
    number = "4.187", text = "कुषेर्लश्च", pratyaya = "क्मलन्", surface = "मल",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "ष् को ल् होता है।",
    words = listOf(
        UnadiWord("09.0054", "कुष्", "कुल्मल", "पाप", setOf(Linga.NAPUMSAKA), stem = "कुल्"),
    ),
)
