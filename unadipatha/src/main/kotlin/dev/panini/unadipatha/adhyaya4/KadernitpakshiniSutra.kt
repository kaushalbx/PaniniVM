package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.83 कदेर्णित्पक्षिणि: कादम्ब. */
object KadernitpakshiniSutra : UnadiShabdaSutra(
    number = "4.83", text = "कदेर्णित्पक्षिणि", pratyaya = "अबच्", surface = "अम्ब",
    itMarkers = setOf(ItMarker.NIT, ItMarker.CIT),
    note = "पक्षी अर्थ में णित् होता है।",
    words = listOf(
        UnadiWord(null, "कद्", "कादम्ब", "कलहंस", setOf(Linga.PUMS)),
    ),
)
