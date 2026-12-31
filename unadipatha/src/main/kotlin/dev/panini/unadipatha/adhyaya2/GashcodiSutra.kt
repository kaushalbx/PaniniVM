package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.10 गश्चोदि: उद्गीथ. */
object GashcodiSutra : UnadiShabdaSutra(
    number = "2.10", text = "गश्चोदि", pratyaya = "थक्", surface = "थ",
    itMarkers = setOf(ItMarker.KIT),
    note = "उद् उपपद रहते।",
    words = listOf(
        UnadiWord("01.1065", "गै", "उद्गीथ", "साम का एक भाग", setOf(Linga.PUMS), stem = "गी", before = "उद्"),
    ),
)
