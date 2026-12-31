package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.30 समि कस उकन्: सङ्कसुक. */
object SamiKasaUkanSutra : UnadiShabdaSutra(
    number = "2.30", text = "समि कस उकन्", pratyaya = "उकन्", surface = "उक",
    itMarkers = setOf(ItMarker.N),
    note = "सम् उपपद रहते।",
    words = listOf(
        UnadiWord("01.0996", "कस्", "सङ्कसुक", "दुर्जन, अस्थिर", setOf(Linga.PUMS), before = "सम्"),
    ),
)
