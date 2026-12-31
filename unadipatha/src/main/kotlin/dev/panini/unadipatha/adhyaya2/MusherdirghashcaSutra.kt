package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.43 मुषेर्दीर्घश्च: मूषिक. */
object MusherdirghashcaSutra : UnadiShabdaSutra(
    number = "2.43", text = "मुषेर्दीर्घश्च", pratyaya = "किकन्", surface = "इक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "धातु के स्वर को दीर्घ होता है।",
    words = listOf(
        UnadiWord("09.0066", "मुष्", "मूषिक", "चूहा", setOf(Linga.PUMS), stem = "मूष्"),
    ),
)
