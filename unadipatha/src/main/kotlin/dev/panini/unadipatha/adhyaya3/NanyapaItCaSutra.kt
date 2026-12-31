package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.87 नञ्याप इट् च: नापित. */
object NanyapaItCaSutra : UnadiShabdaSutra(
    number = "3.87", text = "नञ्याप इट् च", pratyaya = "तन्", surface = "त",
    itMarkers = setOf(ItMarker.N),
    note = "नञ् उपपद रहते इट् होता है।",
    words = listOf(
        UnadiWord("05.0016", "आप्", "नापित", "नाई", setOf(Linga.PUMS), surface = "इत", before = "न"),
    ),
)
