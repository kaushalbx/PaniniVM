package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.123 वर्णेर्बलिश्चाहिरण्ये: बलि, वर्णि. */
object VarnerbalishcahiranyeSutra : UnadiShabdaSutra(
    number = "4.123", text = "वर्णेर्बलिश्चाहिरण्ये", pratyaya = "इन्", surface = "इ",
    itMarkers = setOf(ItMarker.N),
    note = "सौत्र वर्ण् को बल् आदेश होता है, सोने के अर्थ में नहीं।",
    words = listOf(
        UnadiWord(null, "वर्ण्", "बलि", "कर, उपहार", setOf(Linga.PUMS), stem = "बल्"),
        UnadiWord(null, "वर्ण्", "वर्णि", "सोना", setOf(Linga.NAPUMSAKA)),
    ),
)
