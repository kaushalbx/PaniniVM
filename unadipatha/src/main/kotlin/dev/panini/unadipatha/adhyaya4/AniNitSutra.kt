package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.7 आङि णित्: आगामिन्. */
object AniNitSutra : UnadiShabdaSutra(
    number = "4.7", text = "आङि णित्", pratyaya = "इनि", surface = "इन्",
    itMarkers = setOf(ItMarker.NIT),
    note = "आङ् उपपद रहते।",
    words = listOf(
        UnadiWord("01.1137", "गम्", "आगामिन्", "आने वाला", setOf(Linga.PUMS), before = "आ"),
    ),
)
