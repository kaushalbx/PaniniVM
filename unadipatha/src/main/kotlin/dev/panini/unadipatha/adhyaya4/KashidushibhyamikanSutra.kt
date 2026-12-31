package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.16 कषिदूषिभ्यामीकन्: कषीका, दूषीका. */
object KashidushibhyamikanSutra : UnadiShabdaSutra(
    number = "4.16", text = "कषिदूषिभ्यामीकन्", pratyaya = "ईकन्", surface = "ईक",
    itMarkers = setOf(ItMarker.N),
    note = "णिच् का लोप होता है।",
    words = listOf(
        UnadiWord("01.0781", "कष्", "कषीका", "एक पक्षी", setOf(Linga.STRI)),
        UnadiWord("04.0082", "दुष्", "दूषीका", "आँख का मैल", setOf(Linga.STRI), stem = "दूष्"),
    ),
)
