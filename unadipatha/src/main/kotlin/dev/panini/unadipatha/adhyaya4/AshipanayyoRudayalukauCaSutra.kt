package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.132 अशिपणाय्यो रुडायलुकौ च: राशि, पाणि. */
object AshipanayyoRudayalukauCaSutra : UnadiShabdaSutra(
    number = "4.132", text = "अशिपणाय्यो रुडायलुकौ च", pratyaya = "इण्", surface = "इ",
    itMarkers = setOf(ItMarker.NIT),
    note = "अश् को रुट् आगम और पण् के आय का लुक् होता है।",
    words = listOf(
        UnadiWord("05.0020", "अश्", "राशि", "ढेर", setOf(Linga.PUMS), stem = "राश्"),
        UnadiWord("01.0507", "पण्", "पाणि", "हाथ", setOf(Linga.PUMS)),
    ),
)
