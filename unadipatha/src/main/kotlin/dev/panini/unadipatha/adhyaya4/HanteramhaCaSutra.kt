package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.62 हन्तेरंह च: अंहति. */
object HanteramhaCaSutra : UnadiShabdaSutra(
    number = "4.62", text = "हन्तेरंह च", pratyaya = "अति", surface = "अति",
    itMarkers = setOf(ItMarker.CIT),
    note = "हन् को अंह् आदेश होता है।",
    words = listOf(
        UnadiWord("02.0002", "हन्", "अंहति", "दान", setOf(Linga.STRI), stem = "अंह्"),
    ),
)
