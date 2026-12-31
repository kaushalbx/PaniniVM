package dev.panini.unadipatha.adhyaya4

import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 4.54 जॄशॄस्तॄजागृभ्यः क्विन्: जीर्वि, शीर्वि, स्तीर्वि, जागृवि. */
object JrshrstrjagrbhyahKvinSutra : UnadiShabdaSutra(
    number = "4.54", text = "जॄशॄस्तॄजागृभ्यः क्विन्", pratyaya = "क्विन्", surface = "वि",
    itMarkers = setOf(ItMarker.KIT, ItMarker.N),
    words = listOf(
        UnadiWord("04.0025", "जॄ", "जीर्वि", "कुल्हाड़ी", setOf(Linga.PUMS)),
        UnadiWord("09.0015", "शॄ", "शीर्वि", "हिंसक", setOf(Linga.PUMS)),
        UnadiWord("09.0017", "स्तॄ", "स्तीर्वि", "अध्वर्यु", setOf(Linga.PUMS)),
        UnadiWord("02.0067", "जागृ", "जागृवि", "राजा", setOf(Linga.PUMS)),
    ),
)
