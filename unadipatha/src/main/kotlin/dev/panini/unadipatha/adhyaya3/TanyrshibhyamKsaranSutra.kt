package dev.panini.unadipatha.adhyaya3

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 3.75 तन्यृषिभ्यां क्सरन्: तसर, ऋक्षर. */
object TanyrshibhyamKsaranSutra : UnadiShabdaSutra(
    number = "3.75", text = "तन्यृषिभ्यां क्सरन्", pratyaya = "क्सरन्", surface = "सर",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("08.0001", "तन्", "तसर", "ढरकी", setOf(Linga.PUMS), stem = "त"),
        UnadiWord("06.0007", "ऋष्", "ऋक्षर", "ऋत्विज्", setOf(Linga.PUMS)),
    ),
)
