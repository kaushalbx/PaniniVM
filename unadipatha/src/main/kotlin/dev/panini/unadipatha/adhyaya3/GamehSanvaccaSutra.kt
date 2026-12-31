package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.31 गमेः सन्वच्च: जिगत्नु. */
object GamehSanvaccaSutra : UnadiShabdaSutra(
    number = "3.31", text = "गमेः सन्वच्च", pratyaya = "क्त्नु", surface = "त्नु",
    itMarkers = setOf(ItMarker.KIT),
    note = "सन् की तरह द्वित्व होता है।",
    words = listOf(
        UnadiWord("01.1137", "गम्", "जिगत्नु", "वायु", setOf(Linga.PUMS), stem = "जिग"),
    ),
)
