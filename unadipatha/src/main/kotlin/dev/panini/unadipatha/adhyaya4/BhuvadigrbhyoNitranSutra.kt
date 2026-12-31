package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.170 भूवादिगॄभ्यो णित्रन्: भावित्र, वादित्र, गारित्र. */
object BhuvadigrbhyoNitranSutra : UnadiShabdaSutra(
    number = "4.170", text = "भूवादिगॄभ्यो णित्रन्", pratyaya = "णित्रन्", surface = "इत्र",
    itMarkers = setOf(ItMarker.NIT, ItMarker.N),
    words = listOf(
        UnadiWord("01.0001", "भू", "भावित्र", "त्रिलोक", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1164", "वद्", "वादित्र", "बाजा", setOf(Linga.NAPUMSAKA)),
        UnadiWord("06.0146", "गॄ", "गारित्र", "भात", setOf(Linga.NAPUMSAKA)),
    ),
)
