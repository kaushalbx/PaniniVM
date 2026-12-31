package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.95 पिशेः किच्च: पिशित. */
object PishehKiccaSutra : UnadiShabdaSutra(
    number = "3.95", text = "पिशेः किच्च", pratyaya = "इतन्", surface = "इत",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("06.0173", "पिश्", "पिशित", "मांस", setOf(Linga.NAPUMSAKA)),
    ),
)
