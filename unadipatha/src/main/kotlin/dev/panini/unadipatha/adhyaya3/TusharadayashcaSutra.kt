package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.139 तुषारादयश्च: तुषार, कासार, सहार. */
object TusharadayashcaSutra : UnadiShabdaSutra(
    number = "3.139", text = "तुषारादयश्च", pratyaya = "आरन्", surface = "आर",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    nipatita = true,
    words = listOf(
        UnadiWord("04.0081", "तुष्", "तुषार", "पाला", setOf(Linga.PUMS)),
        UnadiWord("01.0710", "कास्", "कासार", "तालाब", setOf(Linga.PUMS)),
        UnadiWord("01.0988", "सह्", "सहार", "आम", setOf(Linga.PUMS)),
    ),
)
