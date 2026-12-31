package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.49 अजेरज च: अजिन. */
object AjerajaCaSutra : UnadiShabdaSutra(
    number = "2.49", text = "अजेरज च", pratyaya = "इनच्", surface = "इन",
    itMarkers = setOf(ItMarker.CIT),
    note = "अज् के स्थान पर वी आदेश नहीं होता।",
    words = listOf(
        UnadiWord("01.0262", "अज्", "अजिन", "मृगचर्म", setOf(Linga.NAPUMSAKA)),
    ),
)
