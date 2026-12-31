package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.24 जोरी च: जीर. */
object JoriCaSutra : UnadiShabdaSutra(
    number = "2.24", text = "जोरी च", pratyaya = "रक्", surface = "र",
    itMarkers = setOf(ItMarker.KIT),
    note = "जु धातु के उकार को ई आदेश होता है।",
    words = listOf(
        UnadiWord("01.9950", "जु", "जीर", "अणु", setOf(Linga.PUMS), stem = "जी"),
    ),
)
