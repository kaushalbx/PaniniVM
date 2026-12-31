package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.40 उदकं च: उदक. */
object UdakamCaSutra : UnadiShabdaSutra(
    number = "2.40", text = "उदकं च", pratyaya = "क्वुन्", surface = "अक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    nipatita = true,
    words = listOf(
        UnadiWord("07.0020", "उन्द्", "उदक", "जल", setOf(Linga.NAPUMSAKA), stem = "उद्"),
    ),
)
