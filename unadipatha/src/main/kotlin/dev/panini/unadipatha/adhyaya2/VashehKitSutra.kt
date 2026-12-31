package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.72 वशेः कित्: उशिज्. */
object VashehKitSutra : UnadiShabdaSutra(
    number = "2.72", text = "वशेः कित्", pratyaya = "इजि", surface = "इज्",
    itMarkers = setOf(ItMarker.KIT),
    words = listOf(
        UnadiWord("02.0075", "वश्", "उशिज्", "अग्नि, घी", setOf(Linga.PUMS), stem = "उश्"),
    ),
)
