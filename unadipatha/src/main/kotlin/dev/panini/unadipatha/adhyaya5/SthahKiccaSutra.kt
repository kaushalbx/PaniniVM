package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.4 स्थः किच्च: स्थूर. */
object SthahKiccaSutra : UnadiShabdaSutra(
    number = "5.4", text = "स्थः किच्च", pratyaya = "ऊरन्", surface = "ऊर",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("01.1077", "स्था", "स्थूर", "मनुष्य", setOf(Linga.PUMS), stem = "स्थ्"),
    ),
)
