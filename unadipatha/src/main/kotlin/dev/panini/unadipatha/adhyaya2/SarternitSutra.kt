package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.5 सर्तेर्णित्: सार्थ. */
object SarternitSutra : UnadiShabdaSutra(
    number = "2.5", text = "सर्तेर्णित्", pratyaya = "स्थन्", surface = "थ",
    itMarkers = setOf(ItMarker.N, ItMarker.NIT),
    note = "स्थन् णित् होता है।",
    words = listOf(
        UnadiWord("01.1085", "सृ", "सार्थ", "समूह", setOf(Linga.PUMS)),
    ),
)
