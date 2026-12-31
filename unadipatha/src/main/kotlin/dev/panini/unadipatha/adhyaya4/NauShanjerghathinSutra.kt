package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.87 नौ षञ्जेर्घथिन्: निषङ्गथि. */
object NauShanjerghathinSutra : UnadiShabdaSutra(
    number = "4.87", text = "नौ षञ्जेर्घथिन्", pratyaya = "घथिन्", surface = "अथि",
    itMarkers = setOf(ItMarker.GHIT, ItMarker.N),
    note = "नि उपपद रहते।",
    words = listOf(
        UnadiWord("01.1142", "सञ्ज्", "निषङ्गथि", "आलिंगन करने वाला", setOf(Linga.PUMS), stem = "षङ्ग्", before = "नि"),
    ),
)
