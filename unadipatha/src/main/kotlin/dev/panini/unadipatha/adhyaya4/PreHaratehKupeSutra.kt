package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.134 प्रे हरतेः कूपे: प्रहि. */
object PreHaratehKupeSutra : UnadiShabdaSutra(
    number = "4.134", text = "प्रे हरतेः कूपे", pratyaya = "इण्", surface = "इ",
    itMarkers = setOf(ItMarker.NIT, ItMarker.DIT),
    note = "प्र उपपद रहते, कुएँ के अर्थ में।",
    words = listOf(
        UnadiWord("01.1046", "हृ", "प्रहि", "कुआँ", setOf(Linga.PUMS), stem = "ह्", before = "प्र"),
    ),
)
