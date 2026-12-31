package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.21 ईषः किद्ध्रस्वश्च: इषीका. */
object IshahKiddhrasvashcaSutra : UnadiShabdaSutra(
    number = "4.21", text = "ईषः किद्ध्रस्वश्च", pratyaya = "ईकन्", surface = "ईक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "धातु के स्वर को ह्रस्व होता है।",
    words = listOf(
        UnadiWord("01.0695", "ईष्", "इषीका", "सींक", setOf(Linga.STRI), stem = "इष्"),
    ),
)
