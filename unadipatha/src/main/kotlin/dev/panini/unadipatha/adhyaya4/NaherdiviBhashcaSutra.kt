package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.210 नहेर्दिवि भश्च: नभस्. */
object NaherdiviBhashcaSutra : UnadiShabdaSutra(
    number = "4.210", text = "नहेर्दिवि भश्च", pratyaya = "असुन्", surface = "अस्",
    itMarkers = setOf(ItMarker.N),
    note = "आकाश अर्थ में ह् को भ् होता है।",
    words = listOf(
        UnadiWord("04.0062", "नह्", "नभस्", "आकाश", setOf(Linga.NAPUMSAKA), stem = "नभ्"),
    ),
)
