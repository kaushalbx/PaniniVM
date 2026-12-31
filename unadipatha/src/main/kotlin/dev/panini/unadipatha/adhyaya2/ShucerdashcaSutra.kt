package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.19 शुचेर्दश्च: शूद्र. */
object ShucerdashcaSutra : UnadiShabdaSutra(
    number = "2.19", text = "शुचेर्दश्च", pratyaya = "रक्", surface = "र",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के च् को द् और उ को दीर्घ होता है।",
    words = listOf(
        UnadiWord("01.0210", "शुच्", "शूद्र", "चौथा वर्ण", setOf(Linga.PUMS), stem = "शूद्"),
    ),
)
