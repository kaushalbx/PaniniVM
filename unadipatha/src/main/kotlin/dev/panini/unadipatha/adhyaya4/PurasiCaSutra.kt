package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.230 पुरसि च: पुरोधस्. */
object PurasiCaSutra : UnadiShabdaSutra(
    number = "4.230", text = "पुरसि च", pratyaya = "असि", surface = "अस्",
    itMarkers = setOf(ItMarker.DIT),
    note = "पुरस् उपपद रहते।",
    words = listOf(
        UnadiWord("03.0011", "धा", "पुरोधस्", "पुरोहित", setOf(Linga.PUMS), stem = "ध्", before = "पुरस्"),
    ),
)
