package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.130 अज्यतिभ्यां च: आजि, आति. */
object AjyatibhyamCaSutra : UnadiShabdaSutra(
    number = "4.130", text = "अज्यतिभ्यां च", pratyaya = "इण्", surface = "इ",
    itMarkers = setOf(ItMarker.NIT),
    words = listOf(
        UnadiWord("01.0262", "अज्", "आजि", "युद्ध", setOf(Linga.STRI)),
        UnadiWord("01.0038", "अत्", "आति", "एक पक्षी", setOf(Linga.PUMS)),
    ),
)
