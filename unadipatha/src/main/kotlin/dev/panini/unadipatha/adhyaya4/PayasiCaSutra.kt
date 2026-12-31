package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.229 पयसि च: पयोधस्. */
object PayasiCaSutra : UnadiShabdaSutra(
    number = "4.229", text = "पयसि च", pratyaya = "असि", surface = "अस्",
    itMarkers = setOf(ItMarker.DIT),
    note = "पयस् उपपद रहते।",
    words = listOf(
        UnadiWord("03.0011", "धा", "पयोधस्", "समुद्र, मेघ", setOf(Linga.PUMS), stem = "ध्", before = "पयस्", udatta = 0),
    ),
)
