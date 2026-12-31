package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.125 नहो भश्च: नाभि. */
object NahoBhashcaSutra : UnadiShabdaSutra(
    number = "4.125", text = "नहो भश्च", pratyaya = "इञ्", surface = "इ",
    itMarkers = setOf(ItMarker.NYIT),
    note = "ह् को भ् होता है।",
    words = listOf(
        UnadiWord("04.0062", "नह्", "नाभि", "क्षत्रिय, नाभि", setOf(Linga.PUMS, Linga.STRI), stem = "नभ्"),
    ),
)
