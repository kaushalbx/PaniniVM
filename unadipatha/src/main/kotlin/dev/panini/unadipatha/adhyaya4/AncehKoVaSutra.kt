package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.61 अञ्चेः को वा: अङ्कति, अञ्चति. */
object AncehKoVaSutra : UnadiShabdaSutra(
    number = "4.61", text = "अञ्चेः को वा", pratyaya = "अति", surface = "अति",
    itMarkers = setOf(ItMarker.CIT),
    note = "च् को विकल्प से क् होता है।",
    words = listOf(
        UnadiWord("01.0215", "अञ्च्", "अङ्कति", "वायु", setOf(Linga.PUMS), stem = "अङ्क्"),
        UnadiWord("01.0215", "अञ्च्", "अञ्चति", "वायु", setOf(Linga.PUMS)),
    ),
)
