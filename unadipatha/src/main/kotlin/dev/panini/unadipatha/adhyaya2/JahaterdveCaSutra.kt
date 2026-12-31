package dev.panini.unadipatha.adhyaya2

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 2.35 जहातेर्द्वे च: जहक. */
object JahaterdveCaSutra : UnadiShabdaSutra(
    number = "2.35", text = "जहातेर्द्वे च", pratyaya = "क्वुन्", surface = "अक",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    note = "धातु को द्वित्व होता है।",
    words = listOf(
        UnadiWord("03.0009", "हा", "जहक", "त्यागी, काल", setOf(Linga.PUMS), stem = "जह्"),
    ),
)
