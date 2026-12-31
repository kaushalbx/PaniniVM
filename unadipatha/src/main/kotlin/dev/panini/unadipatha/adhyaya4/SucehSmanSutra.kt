package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.176 सूचेः स्मन्: सूक्ष्म. */
object SucehSmanSutra : UnadiShabdaSutra(
    number = "4.176", text = "सूचेः स्मन्", pratyaya = "स्मन्", surface = "म",
    itMarkers = setOf(ItMarker.N),
    note = "णिच् का लोप होता है।",
    words = listOf(
        UnadiWord("10.0412", "सूच", "सूक्ष्म", "बारीक", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "सूच्", surface = "स्म"),
    ),
)
