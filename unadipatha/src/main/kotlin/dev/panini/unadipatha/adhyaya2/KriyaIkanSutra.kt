package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.45 क्रिय इकन्: क्रयिक. */
object KriyaIkanSutra : UnadiShabdaSutra(
    number = "2.45", text = "क्रिय इकन्", pratyaya = "इकन्", surface = "इक",
    itMarkers = setOf(ItMarker.N),
    words = listOf(
        UnadiWord("09.0001", "क्री", "क्रयिक", "खरीदार", setOf(Linga.PUMS)),
    ),
)
