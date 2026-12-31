package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.10 परमे कित्: परमेष्ठिन्. */
object ParameKitSutra : UnadiShabdaSutra(
    number = "4.10", text = "परमे कित्", pratyaya = "इनि", surface = "इन्",
    itMarkers = setOf(ItMarker.KIT),
    note = "परम उपपद रहते; सप्तमी का लुक् नहीं होता और षत्व होता है।",
    words = listOf(
        UnadiWord("01.1077", "स्था", "परमेष्ठिन्", "ब्रह्मा", setOf(Linga.PUMS), stem = "ष्ठ्", before = "परमे"),
    ),
)
