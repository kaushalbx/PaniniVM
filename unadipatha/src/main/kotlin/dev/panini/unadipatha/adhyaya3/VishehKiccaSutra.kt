package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.39 विषेः किच्च: विष्णु. */
object VishehKiccaSutra : UnadiShabdaSutra(
    number = "3.39", text = "विषेः किच्च", pratyaya = "णु", surface = "नु",
    itMarkers = setOf(ItMarker.KIT),
    note = "णु का ण् बना रहता है।",
    words = listOf(
        UnadiWord("03.0014", "विष्", "विष्णु", "विष्णु", setOf(Linga.PUMS), surface = "णु"),
    ),
)
