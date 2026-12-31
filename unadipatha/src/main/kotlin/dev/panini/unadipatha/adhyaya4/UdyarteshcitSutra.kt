package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.88 उद्यर्तेश्चित्: उदरथि. */
object UdyarteshcitSutra : UnadiShabdaSutra(
    number = "4.88", text = "उद्यर्तेश्चित्", pratyaya = "घथिन्", surface = "अथि",
    itMarkers = setOf(ItMarker.CIT),
    note = "उद् उपपद रहते।",
    words = listOf(
        UnadiWord("01.1086", "ऋ", "उदरथि", "समुद्र", setOf(Linga.PUMS), before = "उद्"),
    ),
)
