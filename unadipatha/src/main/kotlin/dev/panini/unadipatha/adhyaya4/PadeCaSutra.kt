package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.131 पादे च: पदाजि, पदाति. */
object PadeCaSutra : UnadiShabdaSutra(
    number = "4.131", text = "पादे च", pratyaya = "इण्", surface = "इ",
    itMarkers = setOf(ItMarker.NIT),
    note = "पाद उपपद रहते; पाद को पद आदेश होता है।",
    words = listOf(
        UnadiWord("01.0262", "अज्", "पदाजि", "पैदल", setOf(Linga.PUMS), before = "पद"),
        UnadiWord("01.0038", "अत्", "पदाति", "पैदल", setOf(Linga.PUMS), before = "पद"),
    ),
)
