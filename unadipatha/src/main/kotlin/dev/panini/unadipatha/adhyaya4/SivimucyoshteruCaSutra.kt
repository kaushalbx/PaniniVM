package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.162 सिविमुच्योष्टेरू च: सूत्र, मूत्र. */
object SivimucyoshteruCaSutra : UnadiShabdaSutra(
    number = "4.162", text = "सिविमुच्योष्टेरू च", pratyaya = "ष्ट्रन्", surface = "त्र",
    itMarkers = setOf(ItMarker.KIT, ItMarker.SH, ItMarker.N),
    note = "टि को ऊ आदेश होता है।",
    words = listOf(
        UnadiWord("04.0002", "सिव्", "सूत्र", "सूत", setOf(Linga.NAPUMSAKA), stem = "सू"),
        UnadiWord("06.0166", "मुच्", "मूत्र", "मूत्र", setOf(Linga.NAPUMSAKA), stem = "मू"),
    ),
)
