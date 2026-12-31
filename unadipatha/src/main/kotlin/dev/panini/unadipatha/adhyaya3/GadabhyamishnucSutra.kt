package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.16 गादाभ्यामिष्णुच्: गेष्णु, देष्णु. */
object GadabhyamishnucSutra : UnadiShabdaSutra(
    number = "3.16", text = "गादाभ्यामिष्णुच्", pratyaya = "इष्णुच्", surface = "इष्णु",
    itMarkers = setOf(ItMarker.CIT),
    words = listOf(
        UnadiWord("01.1065", "गै", "गेष्णु", "गायक", setOf(Linga.PUMS), stem = "गा"),
        UnadiWord("03.0010", "दा", "देष्णु", "दाता", setOf(Linga.PUMS)),
    ),
)
