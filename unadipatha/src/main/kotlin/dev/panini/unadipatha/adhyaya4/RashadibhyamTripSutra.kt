package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.67 राशदिभ्यां त्रिप्: रात्रि, शत्त्रि. */
object RashadibhyamTripSutra : UnadiShabdaSutra(
    number = "4.67", text = "राशदिभ्यां त्रिप्", pratyaya = "त्रिप्", surface = "त्रि",
    itMarkers = setOf(ItMarker.P),
    words = listOf(
        UnadiWord("02.0052", "रा", "रात्रि", "रात", setOf(Linga.STRI)),
        UnadiWord("01.0991", "शद्", "शत्त्रि", "हाथी", setOf(Linga.PUMS), stem = "शत्"),
    ),
)
