package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.37 हनो वध च: वधक. */
object HanoVadhaCaSutra : UnadiShabdaSutra(
    number = "2.37", text = "हनो वध च", pratyaya = "क्वुन्", surface = "अक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "हन् को वध आदेश होता है।",
    words = listOf(
        UnadiWord("02.0002", "हन्", "वधक", "मारने वाला", setOf(Linga.PUMS), stem = "वध्"),
    ),
)
