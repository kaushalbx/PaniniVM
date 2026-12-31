package dev.panini.unadipatha.adhyaya5

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.33 क्लिशेरन् लो लोपश्च: केश. */
object KlisheranLoLopashcaSutra : UnadiShabdaSutra(
    number = "5.33", text = "क्लिशेरन् लो लोपश्च", pratyaya = "अन्", surface = "अ",
    itMarkers = setOf(ItMarker.N),
    note = "ल् का लोप होता है।",
    words = listOf(
        UnadiWord("09.0058", "क्लिश्", "केश", "बाल", setOf(Linga.PUMS), stem = "किश्"),
    ),
)
