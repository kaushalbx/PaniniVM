package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.164 पुवो ह्रस्वश्च: पुत्र. */
object PuvoHrasvashcaSutra : UnadiShabdaSutra(
    number = "4.164", text = "पुवो ह्रस्वश्च", pratyaya = "क्त्र", surface = "त्र",
    itMarkers = setOf(ItMarker.KIT),
    note = "धातु के स्वर को ह्रस्व होता है।",
    words = listOf(
        UnadiWord("09.0014", "पू", "पुत्र", "पुत्र", setOf(Linga.PUMS), stem = "पु"),
    ),
)
