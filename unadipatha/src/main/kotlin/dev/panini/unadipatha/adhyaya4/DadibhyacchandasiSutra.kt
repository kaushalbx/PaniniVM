package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.169 दादिभ्यच्छन्दसि: दात्र, पात्र. */
object DadibhyacchandasiSutra : UnadiShabdaSutra(
    number = "4.169", text = "दादिभ्यच्छन्दसि", pratyaya = "त्रन्", surface = "त्र",
    itMarkers = setOf(ItMarker.N),
    note = "वेद में।",
    words = listOf(
        UnadiWord("03.0010", "दा", "दात्र", "दराँती", setOf(Linga.NAPUMSAKA)),
        UnadiWord("01.1074", "पा", "पात्र", "पात्र", setOf(Linga.NAPUMSAKA)),
    ),
)
